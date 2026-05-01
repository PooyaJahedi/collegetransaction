package org.pooya.transactionsvc.app.service;

import com.github.eloyzone.jalalicalendar.DateConverter;
import jakarta.transaction.Transactional;
import org.pooya.common.configs.exceptions.*;
import org.pooya.common.configs.messages.LocaleMessageSourceService;
import org.pooya.common.configs.model.ClientPrinciple;
import org.pooya.common.model.model.dto.*;
import org.pooya.common.model.model.entity.*;
import org.pooya.common.model.model.entity.redis.OtpRequestRedisDTO;
import org.pooya.common.model.model.enums.ConfigurationKeyEnum;
import org.pooya.common.model.model.enums.TransactionGroupEnum;
import org.pooya.common.model.model.enums.TransactionTypeEnum;
import org.pooya.common.service.api.ConfigurationService;
import org.pooya.common.service.api.GoodInfoService;
import org.pooya.common.service.api.OrderService;
import org.pooya.common.service.api.OtpService;
import org.pooya.common.utils.NationalCodeDecoder;
import org.pooya.couponsvc.model.dto.*;
import org.pooya.couponsvc.model.enumuration.ChannelType;
import org.pooya.couponsvc.service.api.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;

@Service
public class MainTransactionServiceImpl implements MainTransactionService {
    private static final Logger log = LoggerFactory.getLogger(MainTransactionServiceImpl.class);
    private final LocaleMessageSourceService localeMessageSourceService;
    private final ItemRateService itemRateService;
    private final TerminalService terminalService;
    private final MerchantService merchantService;
    private final GoodInfoService goodInfoService;
    private final CreditService creditService;
    private final OrderService orderService;
    private final HandleActiveRequestService handleActiveRequestService;
    private final OtpService otpService;
    private final ConfigurationService configurationService;
    private final NationalCodeDecoder nationalCodeDecoder;
    private final CreditManagementService creditManagementService;
    private final RedisTemplate redisTemplate;
    private List<Long> ignoreCategoory = List.of(16L);

    @Transactional
    public ResultDTO inquiry(ClientPrinciple clientPrinciple, InquiryRequestDTO dto, boolean byOtp) {
        MerchantDTO merchantDTO = this.merchantService.findByProviderAndTerminalCode(clientPrinciple.getProvider().getId(), dto.getTerminalNumber());
        if (merchantDTO == null) {
            throw new InvalidTerminalException();
        } else {
            dto.setNationalCode(this.getNationalCode(dto.getNationalCode(), clientPrinciple.getIsPlain()));
            dto.setIin(clientPrinciple.getIin());
            this.checkInputValidationsOnInquiry(dto, byOtp);
            dto.setOrderTrace(this.getItemOrderTrace());
            this.handleActiveRequest(dto.getNationalCode(), dto.getOrderTrace(), TransactionTypeEnum.ITEM_ORDER);
            CreditCompositeDTO creditByNationalCode = this.selectCredit(dto.getNationalCode());
            if (Objects.nonNull(creditByNationalCode)) {
                Long sumOfUsed = 0L;
                Long releasedCredit = 0L;
                if (this.is5CreditType(creditByNationalCode)) {
                    sumOfUsed = creditByNationalCode.getCreditDetails().stream().mapToLong(CreditDetailDTO::getLatestSubCredit).sum();
                    sumOfUsed = sumOfUsed + creditByNationalCode.getCredit().getLatestTotalCredit();
                    releasedCredit = this.creditManagementService.findSumOfReleasedByCreditAndReleaseDate(creditByNationalCode.getCredit().getId(), new Date());
                }

                List<GoodInfoView> goodInfoViews = this.goodInfoService.getFilledGoodsInfo(dto.getOrderItems(), creditByNationalCode.getCredit().getCreditType().getId());
                this.processItemOrder(dto, clientPrinciple, goodInfoViews, creditByNationalCode, byOtp, releasedCredit - sumOfUsed, merchantDTO);
                this.otpWorksOnInquiry(byOtp, dto.getOtp());
                return new ResultDTO(true, 0, byOtp ? this.getDataForOtp(dto, goodInfoViews) : this.getData(dto, goodInfoViews));
            } else {
                return new ResultDTO(true, 0, this.getData(dto, new ArrayList()));
            }
        }
    }

    private String getNationalCode(String nationalCode, Boolean isPlain) {
        return isPlain ? nationalCode : this.nationalCodeDecoder.getNationalId(nationalCode);
    }

    private void otpWorksOnInquiry(boolean byOtp, String otp) {
        if (byOtp) {
            this.otpService.updateOtp(otp, TransactionTypeEnum.PURCHASE);
        }
    }

    private void otpWorks(boolean byOtp, String otp) {
        if (byOtp) {
            this.otpService.deleteByOtp(otp);
        }
    }

    @Transactional
    public ResultDTO purchase(ClientPrinciple clientPrinciple, PurchaseRequestDTO dto, boolean byOtp) {
        dto.setNationalCode(this.getNationalCode(dto.getNationalCode(), clientPrinciple.getIsPlain()));
        this.checkOtpAndSetInfoOnPurchase(dto, byOtp);
        this.handleActiveRequest(dto.getNationalCode(), dto.getOrderTrace(), TransactionTypeEnum.PURCHASE);
        OrderDTO orderDTO = this.orderService.findTopByOrderTrace(dto.getOrderTrace());
        this.checkGenericValidations(orderDTO, clientPrinciple.getIin(), dto, byOtp);
        this.checkValidationsOnPurchase(orderDTO, byOtp);
        CreditCompositeDTO creditByNationalCode = this.selectCredit(dto.getNationalCode());
        if (Objects.nonNull(creditByNationalCode)) {
            Credit creditEntity = this.creditService.findEntityById(creditByNationalCode.getCredit().getId());
            List<CreditDetail> creditDetailsEntity = new ArrayList();
            if (creditEntity.getCreditType().isHasDetail()) {
                creditDetailsEntity = this.creditService.findDetailsEntityByHeaderId(creditEntity.getId());
            }

            List<OrderDetailDTO> details = this.orderService.findOrderDetailsByOrderHeadIdAndTransactionType(dto.getOrderTrace(), dto.getRrn(), TransactionTypeEnum.ITEM_ORDER.getCode());
            OrderDTO order200 = this.makeAndSaveOrder(orderDTO);
            this.updateCredits(details, creditEntity, creditDetailsEntity, order200.getId());
            this.otpWorks(byOtp, dto.getOtp());
            this.handleActiveRequestService.deleteActiveSession(creditByNationalCode.getCredit().getParentNationalCode());
            return new ResultDTO(true, 0, true);
        } else {
            this.handleActiveRequestService.deleteActiveSession(creditByNationalCode.getCredit().getParentNationalCode());
            return new ResultDTO(true, 0, true);
        }
    }

    public ResultDTO balanceInquiry(ClientPrinciple clientPrinciple, BalanceInquiryDTO dto) {
        if (!clientPrinciple.getChannelType().equals(10L)) {
            throw new ConflictIINException();
        } else {
            return new ResultDTO(true, 0, new InquiryBalanceResponseDTO(this.creditService.getBalanceInquiry(dto.getNationalCode())));
        }
    }

    private void checkOtpAndSetInfoOnPurchase(PurchaseRequestDTO dto, boolean byOtp) {
        if (byOtp) {
            if (!Objects.isNull(dto.getOtp()) && !dto.getOtp().isEmpty()) {
                OtpRequestRedisDTO otpDto = this.otpService.findByOtpAndTransactionType(dto.getOtp(), TransactionTypeEnum.PURCHASE);
                dto.setNationalCode(otpDto.getNationalCode());
            } else {
                throw new InvalidOTPException("TOPT code is not valid");
            }
        }
    }

    private OrderDTO makeAndSaveOrder(OrderDTO orderDTO) {
        orderDTO.setTransactionType(TransactionTypeEnum.PURCHASE.getCode());
        orderDTO.setTransactionGroup(TransactionGroupEnum.TWO.getCode());
        return this.orderService.saveNewOrder(orderDTO);
    }

    private void checkValidationsOnPurchase(OrderDTO orderDTO, boolean byOtp) {
        if (!orderDTO.getTransactionType().equals(TransactionTypeEnum.ITEM_ORDER.getCode())) {
            throw new InvalidTransactionStatusException();
        } else {
            Calendar calendar = Calendar.getInstance();
            if (byOtp) {
                calendar.add(13, -Integer.parseInt(this.configurationService.findValueByKey(ConfigurationKeyEnum.OTP_TIME_BETWEEN_INQUIRY_PURCHASE.getKey())));
            } else {
                calendar.add(13, -Integer.parseInt(this.configurationService.findValueByKey(ConfigurationKeyEnum.CARD_TIME_BETWEEN_INQUIRY_PURCHASE.getKey())));
            }

            if (orderDTO.getCreateDate().before(calendar.getTime())) {
                throw new InvalidTransactionStatusException();
            }
        }
    }

    private void checkGenericValidations(OrderDTO orderDTO, String iin, PurchaseRequestDTO dto, boolean byOtp) {
        if (!orderDTO.getProvider().equals(iin)) {
            throw new InvalidIINException();
        } else if (!orderDTO.getTerminalCode().equals(dto.getTerminalNumber())) {
            throw new InvalidTerminalException("Terminalnumber is not valid.");
        } else if (!orderDTO.getStan().equals(dto.getStan())) {
            throw new InvalidParameterException("Stan نامعتبر می باشد");
        } else if (!orderDTO.getAssignedCredit().equals(dto.getCreditAmount())) {
            throw new InvalidCreditAmountException("Transaction is not valid - credit amount is not valid.");
        } else if (!orderDTO.getCashAmount().equals(dto.getAmount())) {
            throw new InvalidTransactionAmountException("Invalid amount");
        } else if (!orderDTO.getRrn().equals(dto.getRrn())) {
            throw new InvalidParameterException("شماره مرجع تراکنش نامعتبر می باشد");
        } else if (byOtp && !dto.getOtp().equals(orderDTO.getCardNumber())) {
            throw new InvalidOTPException("TOPT code is not valid");
        } else {
            if (!byOtp) {
                String nationalCode = this.orderService.findNationalCodeByOrderTrace(orderDTO.getOrderTrace());
                if (!dto.getNationalCode().equals(nationalCode)) {
                    throw new InvalidNationalCodeException();
                }
            }

        }
    }

    private void processItemOrder(InquiryRequestDTO inquiryRequestDTO, ClientPrinciple clientPrinciple, List<GoodInfoView> goodInfoViews, CreditCompositeDTO creditByNationalCode, boolean byOtp, Long releasedCredit, MerchantDTO merchantDTO) {
        this.todoProcessItemOrder(inquiryRequestDTO, creditByNationalCode, clientPrinciple, goodInfoViews, byOtp, releasedCredit, merchantDTO);
    }

    private void todoProcessItemOrder(InquiryRequestDTO inquiryRequestDTO, CreditCompositeDTO credit, ClientPrinciple clientPrinciple, List<GoodInfoView> goodInfoViews, boolean byOtp, Long releasedCredit, MerchantDTO merchantDTO) {
        GuildCategory guildCategory = this.getFilteredGuildCategory(merchantDTO.getBusinessCode().substring(0, 4));
        List<GuildSales> guildSales = this.getGuildSales();
        Long totalAssignedCredit = 0L;

        for(OrderItemDTO orderItem : inquiryRequestDTO.getOrderItems()) {
            orderItem.setAssignedCredit(0L);
            orderItem.setIsCreditDetail(false);
            if ((!this.is5CreditType(credit) || releasedCredit > 0L) && (!this.is5CreditType(credit) || releasedCredit - totalAssignedCredit > 0L) && !Objects.isNull(orderItem.getAmount()) && !orderItem.getAmount().equals(0L) && !goodInfoViews.isEmpty()) {
                Optional<GoodInfoView> goodInfo = goodInfoViews.stream().filter((good) -> good.getBarcode().equals(orderItem.getCommodityCode())).findFirst();
                if (!goodInfo.isEmpty() && !guildSales.stream().filter((guild) -> guild.getGuild().equals(guildCategory.getId())).noneMatch((guild) -> guild.getGoodCategory().equals(((GoodInfoView)goodInfo.get()).getCategory())) && !this.ignoreCategoory.contains(((GoodInfoView)goodInfo.get()).getCategory()) && (byOtp || orderItem.getAmount() >= Long.parseLong(this.configurationService.findValueByKey(ConfigurationKeyEnum.OTP_MIN_AMOUNT.getKey())))) {
                    this.checkOrderValidations(orderItem, (GoodInfoView)goodInfo.get());
                    this.assignCreditToOrder((GoodInfoView)goodInfo.get(), orderItem, credit, this.is5CreditType(credit) ? releasedCredit - totalAssignedCredit : totalAssignedCredit, clientPrinciple.getChannelType());
                    totalAssignedCredit = totalAssignedCredit + orderItem.getAssignedCredit();
                }
            }
        }

        this.createOrder(inquiryRequestDTO, credit, clientPrinciple, goodInfoViews);
    }

    private List<GuildSales> getGuildSales() {
        ValueOperations<String, List<GuildSales>> guildValueOperations = this.redisTemplate.opsForValue();
        return (List)guildValueOperations.get("BASE_INFO_GUILD_SALES");
    }

    private GuildCategory getFilteredGuildCategory(String merchantBusinessCode) {
        ValueOperations<String, List<GuildCategory>> guildCAtegoryvalueOperations = this.redisTemplate.opsForValue();
        List<GuildCategory> guildCategories = (List)guildCAtegoryvalueOperations.get("BASE_INFO_GUILD_CATEGORY");
        Optional<GuildCategory> guildCategoryOptional = guildCategories.stream().filter((item) -> item.getCode().equals(merchantBusinessCode)).findFirst();
        if (guildCategoryOptional.isEmpty()) {
            throw new InvalidTerminalException();
        } else {
            return (GuildCategory)guildCategoryOptional.get();
        }
    }

    private void updateCredits(List<OrderDetailDTO> details, Credit creditEntity, List<CreditDetail> creditDetailsEntity, Long order200Id) {
        Date date = new Date();

        for(OrderDetailDTO detail : details) {
            if (detail.getIsCreditDetail()) {
                Optional<CreditDetail> creditDetailOptional = creditDetailsEntity.stream().filter((creditDetailDTO) -> creditDetailDTO.getId().equals(detail.getCredit())).findFirst();
                creditDetailOptional.ifPresent((creditDetail) -> {
                    creditDetail.setSubCredit(creditDetail.getSubCredit() - detail.getAssignedCredit());
                    creditDetail.setLatestSubCredit(creditDetail.getLatestSubCredit() + detail.getAssignedCredit());
                    creditDetail.setLastAssignedAmount(detail.getAssignedCredit());
                    creditDetail.setLastOrderId(order200Id);
                    creditDetail.setModifiedDate(date);
                });
            } else {
                creditEntity.setTotalCredit(creditEntity.getTotalCredit() - detail.getAssignedCredit());
                creditEntity.setLatestTotalCredit(creditEntity.getLatestTotalCredit() + detail.getAssignedCredit());
            }
        }

        creditEntity.setLastAssignedAmount(details.stream().mapToLong(OrderDetailDTO::getAssignedCredit).sum());
        creditEntity.setLastOrderId(order200Id);
        creditEntity.setModifiedDate(date);
        this.creditService.updateCredit(creditEntity);
        if (creditEntity.getCreditType().isHasDetail()) {
            this.creditService.updateCreditDetailsEntity(creditDetailsEntity);
        }

    }

    private void assignCreditToOrder(GoodInfoView goodInfo, OrderItemDTO orderItem, CreditCompositeDTO credits, Long canUseAmount, Long channelType) {
        if (!this.is5CreditType(credits) || canUseAmount >= 1000L) {
            if (credits.getCredit().getCreditType().isHasDetail()) {
                this.assignBaseOnDetails(goodInfo, credits, orderItem, canUseAmount, channelType);
            }

            this.assignBaseOnHead(credits, orderItem, goodInfo, canUseAmount, channelType);
        }
    }

    private void assignBaseOnHead(CreditCompositeDTO credit, OrderItemDTO orderItem, GoodInfoView goodInfo, Long canUseAmount, Long channelType) {
        if (!orderItem.isAssigned()) {
            if (!this.is5CreditType(credit) || canUseAmount >= 1000L) {
                if (Objects.nonNull(goodInfo.getBarcodeMaxAmount()) && orderItem.getAmount() > goodInfo.getBarcodeMaxAmount() && channelType.equals(4L)) {
                    throw new InvalidAmountOfItemException();
                } else {
                    Long totalCredit = credit.getCredit().getTotalCredit();
                    if (totalCredit > 1000L) {
                        long limit = this.is5CreditType(credit) ? Math.min(canUseAmount, this.getMustBeSupport(orderItem, goodInfo)) : this.getMustBeSupport(orderItem, goodInfo);
                        if (this.is5CreditType(credit) && Objects.nonNull(goodInfo.getBarcodeMaxAmount())) {
                            limit = Math.min(limit, goodInfo.getBarcodeMaxAmount());
                        }

                        orderItem.setAssignedCredit(Math.min(totalCredit, limit));
                        orderItem.setCredit(credit.getCredit().getId());
                        orderItem.setAssigned(true);
                        orderItem.setIsCreditDetail(false);
                    }

                    credit.getCredit().setTotalCredit(credit.getCredit().getTotalCredit() - (Objects.isNull(orderItem.getAssignedCredit()) ? 0L : orderItem.getAssignedCredit()));
                    credit.getCredit().setLatestTotalCredit(credit.getCredit().getLatestTotalCredit() + (Objects.isNull(orderItem.getAssignedCredit()) ? 0L : orderItem.getAssignedCredit()));
                }
            }
        }
    }

    private Long getMustBeSupport(OrderItemDTO orderItem, GoodInfoView goodInfo) {
        return orderItem.getAmount() > 0L ? orderItem.getAmount() : goodInfo.getWeight() * orderItem.getQuantity() * goodInfo.getCreditUnitAmount();
    }

    private void assignBaseOnDetails(GoodInfoView goodInfo, CreditCompositeDTO credit, OrderItemDTO orderItem, Long canUseAmount, Long channelType) {
        if (!this.is5CreditType(credit) || canUseAmount >= 1000L) {
            long detailCredit = 0L;
            Optional<CreditDetailDTO> creditDetailDTO = credit.getCreditDetails().stream().filter((creditDetail) -> creditDetail.getGoodCategory().equals(goodInfo.getCategory())).findFirst();
            if (creditDetailDTO.isPresent()) {
                detailCredit = ((CreditDetailDTO)creditDetailDTO.get()).getSubCredit();
            }

            Long mustBeSupport;
            if (this.is5CreditType(credit)) {
                mustBeSupport = orderItem.getAmount();
            } else {
                mustBeSupport = goodInfo.getWeight() * orderItem.getQuantity() * goodInfo.getCreditUnitAmount();
            }

            if (Objects.nonNull(goodInfo.getBarcodeMaxAmount()) && orderItem.getAmount() > goodInfo.getBarcodeMaxAmount() && channelType.equals(4L)) {
                throw new InvalidAmountOfItemException();
            } else {
                if (detailCredit >= 1000L) {
                    long limit = this.is5CreditType(credit) ? Math.min(canUseAmount, mustBeSupport) : mustBeSupport;
                    if (Objects.nonNull(goodInfo.getBarcodeMaxAmount())) {
                        limit = Math.min(limit, goodInfo.getBarcodeMaxAmount());
                    }

                    orderItem.setAssignedCredit(Math.min(detailCredit, limit));
                    orderItem.setAssigned(true);
                    orderItem.setIsCreditDetail(true);
                    orderItem.setCredit(((CreditDetailDTO)creditDetailDTO.get()).getId());
                    orderItem.setCashAmount(mustBeSupport);
                    ((CreditDetailDTO)creditDetailDTO.get()).setLatestSubCredit(((CreditDetailDTO)creditDetailDTO.get()).getLatestSubCredit() + orderItem.getAssignedCredit());
                }

            }
        }
    }

    private boolean is5CreditType(CreditCompositeDTO credit) {
        return credit.getCredit().getCreditType().getId().equals(5L);
    }

    private void createOrder(InquiryRequestDTO inquiryRequestDTO, CreditCompositeDTO credit, ClientPrinciple clientPrinciple, List<GoodInfoView> goodInfoViews) {
        long assignedCredit = inquiryRequestDTO.getOrderItems().stream().filter((item) -> item.getAssignedCredit() != null).mapToLong(OrderItemDTO::getAssignedCredit).sum();
        long cashAmount = inquiryRequestDTO.getOrderItems().stream().filter((item) -> item.getAmount() != null).mapToLong(OrderItemDTO::getAmount).sum();
        this.checkChanelType(inquiryRequestDTO, assignedCredit, goodInfoViews);
        assignedCredit = inquiryRequestDTO.getOrderItems().stream().filter((item) -> item.getAssignedCredit() != null).mapToLong(OrderItemDTO::getAssignedCredit).sum();
        OrderCompositeDTO orderCompositeDTO = new OrderCompositeDTO(this.createOrderHead(inquiryRequestDTO, credit, clientPrinciple), this.createOrderDetails(inquiryRequestDTO.getOrderItems(), credit, goodInfoViews));
        orderCompositeDTO.getOrderDTO().setAssignedCredit(assignedCredit);
        orderCompositeDTO.getOrderDTO().setCashAmount(cashAmount);
        this.orderService.save(orderCompositeDTO);
    }

    private void checkChanelType(InquiryRequestDTO inquiryRequestDTO, long assignedCredit, List<GoodInfoView> goodInfoViews) {
        if (ChannelType.CARD.getCode().equals(inquiryRequestDTO.getChannelType())) {
            if (inquiryRequestDTO.getOrderItems().stream().noneMatch(OrderItemDTO::isAssigned)) {
                return;
            }

            Optional<OrderItemDTO> first = inquiryRequestDTO.getOrderItems().stream().filter(OrderItemDTO::isAssigned).filter((item) -> item.getAssignedCredit() >= 50000L).findFirst();
            if (first.isEmpty()) {
                return;
            }

            List<OrderItemDTO> containsItemOrders = inquiryRequestDTO.getOrderItems().stream().filter((itemOrder) -> goodInfoViews.stream().map(GoodInfoView::getBarcode).toList().contains(itemOrder.getCommodityCode())).toList();
            long containsItemOrderTotal = containsItemOrders.stream().filter((item) -> item.getAmount() != null).mapToLong(OrderItemDTO::getAmount).sum();
            if (containsItemOrderTotal <= assignedCredit) {
                ((OrderItemDTO)first.get()).setAssignedCredit(((OrderItemDTO)first.get()).getAssignedCredit() - 50000L);
            }
        }

    }

    private List<OrderDetailDTO> createOrderDetails(List<OrderItemDTO> orderItems, CreditCompositeDTO credit, List<GoodInfoView> goodInfoViews) {
        List<OrderDetailDTO> orderDetailList = new ArrayList();

        for(OrderItemDTO orderItem : orderItems) {
            OrderDetailDTO orderDetailDTO = new OrderDetailDTO();
            Optional<GoodInfoView> goodInfoView = goodInfoViews.stream().filter((itemInfo) -> itemInfo.getBarcode().equals(orderItem.getCommodityCode())).findFirst();
            if (goodInfoView.isPresent()) {
                goodInfoView.ifPresent((infoView) -> orderDetailDTO.setGoodCategory(infoView.getCategory()));
                goodInfoView.ifPresent((infoView) -> orderDetailDTO.setGoodSale(infoView.getGoodSaleId()));
                orderDetailDTO.setQuantity(orderItem.getQuantity());
                orderDetailDTO.setCashAmount(orderItem.getCashAmount());
                orderDetailDTO.setAssignedCredit(orderItem.getAssignedCredit());
                orderDetailDTO.setIsCreditDetail(orderItem.getIsCreditDetail());
                orderDetailDTO.setCredit(orderItem.getCredit());
                orderDetailDTO.setVat(orderItem.getVat());
                orderDetailDTO.setDiscount(orderItem.getDiscount());
                orderDetailDTO.setCashAmount(Math.abs(orderItem.getAssignedCredit() - orderItem.getAmount()));
                orderDetailList.add(orderDetailDTO);
            }
        }

        return orderDetailList;
    }

    private OrderDTO createOrderHead(InquiryRequestDTO inquiryRequestDTO, CreditCompositeDTO credit, ClientPrinciple clientPrinciple) {
        TerminalDTO terminalDTO = this.fetchTerminal(inquiryRequestDTO, clientPrinciple.getIin());
        OrderDTO orderDTO = new OrderDTO();
        orderDTO.setOrderTrace(inquiryRequestDTO.getOrderTrace());
        orderDTO.setTransactionType(TransactionTypeEnum.ITEM_ORDER.getCode());
        orderDTO.setTerminal(terminalDTO.getId());
        orderDTO.setTerminalCode(terminalDTO.getCode());
        orderDTO.setCredit(credit.getCredit().getId());
        orderDTO.setCardNumber(inquiryRequestDTO.getCardNumber());
        orderDTO.setRrn(inquiryRequestDTO.getRrn());
        orderDTO.setStan(inquiryRequestDTO.getStan());
        orderDTO.setRequestDate(inquiryRequestDTO.getRequestDate());
        orderDTO.setProvider(inquiryRequestDTO.getIin());
        orderDTO.setTransactionGroup(TransactionGroupEnum.ONE.getCode());
        orderDTO.setResponseCode("0");
        return orderDTO;
    }

    private void checkOrderValidations(OrderItemDTO orderItem, GoodInfoView goodInfo) {
        this.checkPriceValidations(orderItem, goodInfo);
    }

    private void checkPriceValidations(OrderItemDTO orderItem, GoodInfoView goodInfo) {
        long x = goodInfo.getWeight() * orderItem.getQuantity();
        long maxAmount = x * goodInfo.getMaxAmount();
        long minAmount = x * goodInfo.getMinAmount();
        if (orderItem.getAmount() < minAmount || orderItem.getAmount() > maxAmount) {
            throw new InvalidTransactionAmountException("Invalid amount");
        }
    }

    private CreditCompositeDTO selectCredit(String nationalCode) {
        CreditCompositeDTO creditByNationalCode = this.creditService.findCreditByNationalCode(nationalCode);
        return Objects.isNull(creditByNationalCode) ? null : creditByNationalCode;
    }

    private TerminalDTO fetchTerminal(InquiryRequestDTO dto, String iin) {
        TerminalDTO terminalDTO = this.terminalService.findByCodeAndIin(dto.getTerminalNumber(), iin);
        if (!Objects.isNull(terminalDTO) && terminalDTO.getIsActive()) {
            return terminalDTO;
        } else {
            throw new InvalidTerminalException("terminal not found or is not active");
        }
    }

    private String getItemOrderTrace() {
        return String.valueOf(this.orderService.getItemOrderSeq());
    }

    private void checkInputValidationsOnInquiry(InquiryRequestDTO dto, boolean byOtp) {
        this.checkItemOrderValidations(dto.getOrderItems());
        this.checkCommodityCoeds(dto.getOrderItems());
        this.checkOtpValidationsAndSetOrderTrace(dto, byOtp);
        this.checkCardValidations(dto, byOtp);
        this.checkRrnValidations(dto.getRrn());
        this.checkStanValidations(dto.getStan());
        this.checkRequestDate(dto.getRequestDate());
    }

    private void checkCommodityCoeds(List<OrderItemDTO> orderItems) {
        if (orderItems.isEmpty()) {
            throw new InvalidBarcodeException();
        } else if (orderItems.stream().anyMatch((item) -> null == item.getCommodityCode() || item.getCommodityCode().isEmpty() || item.getCommodityCode().isBlank())) {
            throw new InvalidBarcodeException();
        }
    }

    private void checkOtpValidationsAndSetOrderTrace(InquiryRequestDTO dto, boolean byOtp) {
        if (byOtp) {
            if (!Objects.isNull(dto.getOtp()) && !dto.getOtp().isEmpty()) {
                if (!"4".equals(dto.getChannelType())) {
                    throw new BusinessException("channelType is not 4");
                } else {
                    OtpRequestRedisDTO otpDto = this.otpService.findByOtpAndTransactionType(dto.getOtp(), TransactionTypeEnum.ITEM_ORDER);
                    dto.setNationalCode(otpDto.getNationalCode());
                    otpDto.setRrn(dto.getRrn());
                    otpDto.setStan(dto.getStan());
                    otpDto.setOrderTrace(dto.getOrderTrace());
                }
            } else {
                throw new InvalidOTPException("TOPT code is not valid");
            }
        }
    }

    private void checkCardValidations(InquiryRequestDTO dto, boolean byOtp) {
        if (!byOtp) {
            ;
        }
    }

    private void checkItemOrderValidations(List<OrderItemDTO> itemDTOS) {
        if (!Objects.isNull(itemDTOS) && !itemDTOS.isEmpty()) {
            for(OrderItemDTO item : itemDTOS) {
                if (Objects.isNull(item.getUnitCode()) || item.getUnitCode().equalsIgnoreCase("")) {
                    throw new InvalidUnitCodeException("invalid order details.");
                }
            }

            for(OrderItemDTO item : itemDTOS) {
                if (!Objects.isNull(item.getCommodityCode()) && !item.getCommodityCode().isEmpty() && !item.getCommodityCode().isBlank()) {
                    if (!Objects.isNull(item.getQuantity()) && item.getQuantity() > 0L) {
                        if (item.getAmount() < 0L) {
                            throw new InvalidAmountOfItemException();
                        }
                        continue;
                    }

                    throw new InvalidQuantityException();
                }

                throw new InvalidBarcodeException();
            }

            for(OrderItemDTO item : itemDTOS) {
                this.itemRateService.checkItemRate(item);
            }

        } else {
            throw new InvalidOrderDetailsException("invalid order details.");
        }
    }

    private void checkRequestDate(String requestDate) {
        if (!Objects.isNull(requestDate) && requestDate.length() >= 8) {
            DateConverter dateConverter = new DateConverter();
            int year = Integer.parseInt(requestDate.substring(0, 4));
            int month = Integer.parseInt(requestDate.substring(4, 6));
            int day = Integer.parseInt(requestDate.substring(6, 8));
            LocalDate reqDate;
            if (requestDate.startsWith("14")) {
                reqDate = dateConverter.jalaliToGregorian(year, month, day);
            } else {
                reqDate = LocalDate.of(year, month, day);
            }

            if (LocalDate.now().isBefore(reqDate)) {
                throw new InvalidTransactionDateException();
            }
        } else {
            throw new InvalidTransactionDateException();
        }
    }

    private void handleActiveRequest(String nationalCode, String orderTrace, TransactionTypeEnum transactionTypeEnum) {
        this.handleActiveRequestService.handleActiveRequest(nationalCode, orderTrace, transactionTypeEnum);
    }

    private void checkStanValidations(String stan) {
        if (Objects.isNull(stan) || stan.length() != 6) {
            throw new InvalidParameterException(this.localeMessageSourceService.getMessage("STAN_IS_NOT_VALID"));
        }
    }

    private void checkRrnValidations(String rrn) {
        if (Objects.isNull(rrn) || rrn.length() != 12) {
            throw new InvalidParameterException(this.localeMessageSourceService.getMessage("RRN_IS_NOT_VALID"));
        }
    }

    private ResData getData(InquiryRequestDTO inquiryRequestDTO, List<GoodInfoView> goodInfoViews) {
        ResData data = new ResData();
        Iterable<AssignedCredits> assignedCreditsIterable = this.assignedCreditMapper(inquiryRequestDTO, goodInfoViews);
        data.setAssignedCredits(assignedCreditsIterable);
        data.setTerminalNumber(inquiryRequestDTO.getTerminalNumber());
        long assignedCredit = inquiryRequestDTO.getOrderItems().stream().filter((itemx) -> itemx.getAssignedCredit() != null).mapToLong(OrderItemDTO::getAssignedCredit).sum();
        long totalAmount = inquiryRequestDTO.getOrderItems().stream().filter((itemx) -> itemx.getAmount() != null).mapToLong(OrderItemDTO::getAmount).sum();
        data.setCreditAmount(assignedCredit);
        data.setAmount(totalAmount);
        data.setOrderTrace(inquiryRequestDTO.getOrderTrace());
        data.setStan(inquiryRequestDTO.getStan());
        data.setRrn(inquiryRequestDTO.getRrn());
        data.setBalanceMarketType(0L);
        int size = 0;
        String buff = "";

        for(GoodInfoView item : goodInfoViews) {
            OrderItemDTO orderItemDTO = (OrderItemDTO)inquiryRequestDTO.getOrderItems().stream().filter((order) -> item.getBarcode().equals(order.getCommodityCode())).findFirst().orElse((Object)null);
            String unitName = "UnitName = ";
            String quantity = "Quantity = ";
            String commodityName = "CommodityName = ";
            unitName = unitName.concat(item.getUn_name());
            quantity = quantity.concat(String.valueOf(Objects.nonNull(orderItemDTO) ? orderItemDTO.getQuantity() : null));
            commodityName = commodityName.concat(item.getName());
            buff = buff.concat(unitName).concat(",").concat(quantity).concat(",").concat(commodityName);
            buff = buff.concat(" | ");
            ++size;
        }

        String resBuff = size + " | " + buff;
        data.setOrderItems(resBuff);
        return data;
    }

    private OtpResData getDataForOtp(InquiryRequestDTO inquiryRequestDTO, List<GoodInfoView> goodInfoViews) {
        OtpResData data = new OtpResData();
        Iterable<AssignedCredits> assignedCreditsIterable = this.assignedCreditMapper(inquiryRequestDTO, goodInfoViews);
        data.setAssignedCredits(assignedCreditsIterable);
        data.setTerminalNumber(inquiryRequestDTO.getTerminalNumber());
        long assignedCredit = inquiryRequestDTO.getOrderItems().stream().filter((itemx) -> itemx.getAssignedCredit() != null).mapToLong(OrderItemDTO::getAssignedCredit).sum();
        long totalAmount = inquiryRequestDTO.getOrderItems().stream().filter((itemx) -> itemx.getAmount() != null).mapToLong(OrderItemDTO::getAmount).sum();
        data.setCreditAmount(assignedCredit);
        data.setAmount(totalAmount);
        data.setOrderTrace(inquiryRequestDTO.getOrderTrace());
        data.setCounter(inquiryRequestDTO.getStan());
        data.setUniqueCode(inquiryRequestDTO.getRrn());
        data.setBalanceMarketType(0L);
        int size = 0;
        String buff = "";

        for(GoodInfoView item : goodInfoViews) {
            OrderItemDTO orderItemDTO = (OrderItemDTO)inquiryRequestDTO.getOrderItems().stream().filter((order) -> item.getBarcode().equals(order.getCommodityCode())).findFirst().orElse((Object)null);
            String unitName = "UnitName = ";
            String quantity = "Quantity = ";
            String commodityName = "CommodityName = ";
            unitName = unitName.concat(item.getUn_name());
            quantity = quantity.concat(String.valueOf(Objects.nonNull(orderItemDTO) ? orderItemDTO.getQuantity() : null));
            commodityName = commodityName.concat(item.getName());
            buff = buff.concat(unitName).concat(",").concat(quantity).concat(",").concat(commodityName);
            buff = buff.concat(" | ");
            ++size;
        }

        String resBuff = size + " | " + buff;
        data.setOrderItems(resBuff);
        return data;
    }

    private Iterable<AssignedCredits> assignedCreditMapper(InquiryRequestDTO dto, List<GoodInfoView> goodInfoViews) {
        List<AssignedCredits> assignedCreditsList = new ArrayList();
        AssignedCredits assign = null;

        for(OrderItemDTO item : dto.getOrderItems()) {
            Optional<GoodInfoView> goodInfoView = goodInfoViews.stream().filter((good) -> good.getBarcode().equals(item.getCommodityCode())).findFirst();
            if (goodInfoView.isPresent()) {
                assign = new AssignedCredits();
                assign.setCommodityCode((String)goodInfoView.map(GoodInfoView::getBarcode).orElse((Object)null));
                assign.setQuantity(item.getQuantity());
                assign.setCommodityName((String)goodInfoView.map(GoodInfoView::getName).orElse((Object)null));
                assign.setAssignedCredit(item.getAssignedCredit());
                assign.setAmount(item.getAmount());
                assign.setCurrentCredit(0L);
                assign.setIsBalanceMarket(0L);
                assign.setUnitName((String)goodInfoView.map(GoodInfoView::getUn_name).orElse((Object)null));
                assign.setUnitCode((String)goodInfoView.map(GoodInfoView::getUn_code).orElse((Object)null));
                assignedCreditsList.add(assign);
            } else {
                assign = new AssignedCredits();
                assign.setCommodityCode(item.getCommodityCode());
                assign.setQuantity(item.getQuantity());
                assign.setCommodityName("سایر");
                assign.setAssignedCredit(0L);
                assign.setAmount(item.getAmount());
                assign.setIsBalanceMarket(0L);
                assign.setUnitName("واحد");
                assign.setUnitCode(item.getUnitCode());
                assignedCreditsList.add(assign);
            }
        }

        return assignedCreditsList;
    }

    public MainTransactionServiceImpl(final LocaleMessageSourceService localeMessageSourceService, final ItemRateService itemRateService, final TerminalService terminalService, final MerchantService merchantService, final GoodInfoService goodInfoService, final CreditService creditService, final OrderService orderService, final HandleActiveRequestService handleActiveRequestService, final OtpService otpService, final ConfigurationService configurationService, final NationalCodeDecoder nationalCodeDecoder, final CreditManagementService creditManagementService, final RedisTemplate redisTemplate) {
        this.localeMessageSourceService = localeMessageSourceService;
        this.itemRateService = itemRateService;
        this.terminalService = terminalService;
        this.merchantService = merchantService;
        this.goodInfoService = goodInfoService;
        this.creditService = creditService;
        this.orderService = orderService;
        this.handleActiveRequestService = handleActiveRequestService;
        this.otpService = otpService;
        this.configurationService = configurationService;
        this.nationalCodeDecoder = nationalCodeDecoder;
        this.creditManagementService = creditManagementService;
        this.redisTemplate = redisTemplate;
    }
}
