package org.pooya.transactionsvc.app.service;

import jakarta.transaction.Transactional;
import org.pooya.common.configs.exceptions.*;
import org.pooya.common.configs.model.ProviderDTO;
import org.pooya.common.model.model.dto.OrderDTO;
import org.pooya.common.model.model.dto.OrderDetailDTO;
import org.pooya.common.model.model.dto.ResultDTO;
import org.pooya.common.model.model.entity.Credit;
import org.pooya.common.model.model.entity.CreditDetail;
import org.pooya.common.model.model.enums.ConfigurationKeyEnum;
import org.pooya.common.model.model.enums.TransactionGroupEnum;
import org.pooya.common.model.model.enums.TransactionTypeEnum;
import org.pooya.common.service.api.ConfigurationService;
import org.pooya.common.service.api.OrderService;
import org.pooya.couponsvc.model.dto.ReconciliationInquiryDTO;
import org.pooya.couponsvc.service.api.CreditService;
import org.pooya.couponsvc.service.api.ReconciliationService;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class ReconciliationServiceImpl implements ReconciliationService {
    private final OrderService orderService;
    private final CreditService creditService;
    private final ConfigurationService configurationService;

    public OrderDTO transactionStatusInquiry(ReconciliationInquiryDTO dto, ProviderDTO providerDTO, String iin) {
        OrderDTO orderDTO = this.orderService.findLastTransactionByOrderTraceAndRrnAndProvider(dto.getOrderTrace(), dto.getRrn(), providerDTO.getCode());
        this.checkValidations(orderDTO, dto, iin, false, false);
        return orderDTO;
    }

    @Transactional
    public ResultDTO reverseTransaction(ReconciliationInquiryDTO dto, ProviderDTO providerDTO, String iin) {
        OrderDTO orderDTO = this.orderService.findLastTransactionByOrderTraceAndRrnAndProvider(dto.getOrderTrace(), dto.getRrn(), providerDTO.getCode());
        this.checkValidations(orderDTO, dto, iin, true, true);
        List<OrderDetailDTO> details = this.orderService.findOrderDetailsByOrderHeadIdAndTransactionType(dto.getOrderTrace(), dto.getRrn(), TransactionTypeEnum.ITEM_ORDER.getCode());
        Credit creditEntity = this.creditService.findEntityById(orderDTO.getCredit());
        List<CreditDetail> creditDetailsEntity = new ArrayList();
        if (creditEntity.getCreditType().isHasDetail()) {
            creditDetailsEntity = this.creditService.findDetailsEntityByHeaderId(creditEntity.getId());
        }

        this.updateCreditsOnReverse(details, creditEntity, creditDetailsEntity);
        this.makeAndSaveOrder(orderDTO, TransactionTypeEnum.SET_RECONCILIATION_REVERSE, TransactionGroupEnum.THREE);
        return new ResultDTO(true, 0, true);
    }

    @Transactional
    public ResultDTO confirmTransaction(ReconciliationInquiryDTO dto, ProviderDTO providerDTO, String iin) {
        OrderDTO orderDTO = this.orderService.findLastTransactionByOrderTraceAndRrnAndProvider(dto.getOrderTrace(), dto.getRrn(), providerDTO.getCode());
        this.checkValidations(orderDTO, dto, iin, true, true);
        this.makeAndSaveOrder(orderDTO, TransactionTypeEnum.SET_RECONCILIATION_CONFIRM, TransactionGroupEnum.THREE);
        return new ResultDTO(true, 0, true);
    }

    private void checkValidations(OrderDTO orderDTO, ReconciliationInquiryDTO dto, String iin, boolean checkStan, boolean checkTransactionType) {
        if (dto == null) {
            throw new InvalidRequestException();
        } else if (checkTransactionType && !orderDTO.getTransactionType().equals(TransactionTypeEnum.PURCHASE.getCode())) {
            throw new InvalidTransactionStatusException();
        } else {
            this.fieldCheckerForTransactionInquiry(dto, checkStan);
            if (!iin.equalsIgnoreCase(dto.getIin())) {
                throw new InvalidIINException();
            } else {
                if (checkTransactionType) {
                    this.check48Hours(orderDTO);
                }

            }
        }
    }

    private void makeAndSaveOrder(OrderDTO orderDTO, TransactionTypeEnum transactionType, TransactionGroupEnum transactionGroup) {
        orderDTO.setTransactionType(transactionType.getCode());
        orderDTO.setTransactionGroup(transactionGroup.getCode());
        this.orderService.saveNewOrder(orderDTO);
    }

    private void updateCreditsOnReverse(List<OrderDetailDTO> details, Credit creditEntity, List<CreditDetail> creditDetailsEntity) {
        Date date = new Date();

        for(OrderDetailDTO detail : details) {
            if (detail.getIsCreditDetail()) {
                Optional<CreditDetail> creditDetailOptional = creditDetailsEntity.stream().filter((creditDetailDTO) -> creditDetailDTO.getId().equals(detail.getCredit())).findFirst();
                creditDetailOptional.ifPresent((creditDetail) -> {
                    creditDetail.setSubCredit(creditDetail.getSubCredit() + detail.getAssignedCredit());
                    creditDetail.setLatestSubCredit(creditDetail.getLatestSubCredit() - detail.getAssignedCredit());
                    creditDetail.setModifiedDate(date);
                });
            } else {
                creditEntity.setTotalCredit(creditEntity.getTotalCredit() + detail.getAssignedCredit());
                creditEntity.setLatestTotalCredit(creditEntity.getLatestTotalCredit() - detail.getAssignedCredit());
                creditEntity.setModifiedDate(date);
            }
        }

        this.creditService.updateCredit(creditEntity);
        if (creditEntity.getCreditType().isHasDetail()) {
            this.creditService.updateCreditDetailsEntity(creditDetailsEntity);
        }

    }

    private void check48Hours(OrderDTO orderDTO) {
        Calendar calendar = Calendar.getInstance();
        int days = Integer.parseInt(this.configurationService.findValueByKey(ConfigurationKeyEnum.RECONCILIATION_TIME.getKey()));
        calendar.add(6, -days);
        if (calendar.getTime().after(orderDTO.getCreateDate())) {
            throw new InvalidRequestDateException();
        }
    }

    public static Boolean checkNullOrEmpty(String s) {
        return s != null && !s.isBlank() ? false : true;
    }

    private static boolean checkRRN(String rrn) {
        return !checkNullOrEmpty(rrn) && checkLen(rrn, 12);
    }

    private static boolean checkOrderTrace(String orderTrace) {
        return !checkNullOrEmpty(orderTrace) && checkLen(orderTrace, 13);
    }

    public static boolean checkLen(String in, int len) {
        return in.length() == len;
    }

    private static boolean checkIIN(String iin) {
        return !checkNullOrEmpty(iin) && checkLen(iin, 9);
    }

    private static boolean checkStan(String stan) {
        return !checkNullOrEmpty(stan) && checkLen(stan, 6);
    }

    public void fieldCheckerForTransactionInquiry(ReconciliationInquiryDTO request, boolean checkStan) throws InvalidRRNException, InvalidOrderTraceException, InvalidStanException {
        if (!checkRRN(request.getRrn())) {
            throw new InvalidRRNException();
        } else if (!checkOrderTrace(request.getOrderTrace())) {
            throw new InvalidOrderTraceException();
        } else if (!checkIIN(request.getIin())) {
            throw new InvalidRRNException();
        } else if (checkStan && !checkStan(request.getStan())) {
            throw new InvalidStanException();
        }
    }

    public ReconciliationServiceImpl(final OrderService orderService, final CreditService creditService, final ConfigurationService configurationService) {
        this.orderService = orderService;
        this.creditService = creditService;
        this.configurationService = configurationService;
    }
}
