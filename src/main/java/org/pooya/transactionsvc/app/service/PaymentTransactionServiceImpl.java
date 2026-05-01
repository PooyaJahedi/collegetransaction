package org.pooya.transactionsvc.app.service;

import jakarta.transaction.Transactional;
import org.pooya.common.configs.exceptions.*;
import org.pooya.common.configs.model.ClientPrinciple;
import org.pooya.common.configs.model.ProviderDTO;
import org.pooya.common.model.model.dto.OrderDTO;
import org.pooya.common.model.model.dto.OrderDetailDTO;
import org.pooya.common.model.model.dto.ResultDTO;
import org.pooya.common.model.model.entity.Credit;
import org.pooya.common.model.model.entity.CreditDetail;
import org.pooya.common.model.model.enums.TransactionGroupEnum;
import org.pooya.common.model.model.enums.TransactionTypeEnum;
import org.pooya.common.service.api.OrderService;
import org.pooya.common.utils.NationalCodeDecoder;
import org.pooya.couponsvc.model.dto.CancelRequestDTO;
import org.pooya.couponsvc.model.dto.ConfirmRequestDTO;
import org.pooya.couponsvc.model.dto.RefundRequestDTO;
import org.pooya.couponsvc.model.dto.ReverseRequestDTO;
import org.pooya.couponsvc.service.api.CreditService;
import org.pooya.couponsvc.service.api.HandleActiveRequestService;
import org.pooya.couponsvc.service.api.PaymentTransactionService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.*;

@Service
public class PaymentTransactionServiceImpl implements PaymentTransactionService {
    private final OrderService orderService;
    private final CreditService creditService;
    private final NationalCodeDecoder nationalCodeDecoder;
    private final HandleActiveRequestService handleActiveRequestService;

    @Transactional
    public ResultDTO confirm(ClientPrinciple clientPrinciple, ConfirmRequestDTO dto, boolean byOtp) {
        dto.setNationalCode(this.getNationalCode(dto.getNationalCode(), clientPrinciple.getIsPlain()));
        OrderDTO orderDTO = this.orderService.findTopByOrderTrace(dto.getOrderTrace());
        this.checkGenericValidations(orderDTO, clientPrinciple.getIin(), dto, byOtp);
        this.checkValidationsOnConfirm(orderDTO, clientPrinciple.getProvider());
        this.makeAndSaveOrder(orderDTO, TransactionTypeEnum.CONFIRM, TransactionGroupEnum.THREE);
        String nationalCode = this.orderService.findNationalCodeByOrderTrace(orderDTO.getOrderTrace());
        this.handleActiveRequestService.deleteActiveSession(nationalCode);
        return new ResultDTO(true, 0, true);
    }

    @Transactional
    public ResultDTO reverse(ClientPrinciple clientPrinciple, ReverseRequestDTO dto, boolean byOtp) {
        dto.setNationalCode(this.getNationalCode(dto.getNationalCode(), clientPrinciple.getIsPlain()));
        OrderDTO orderDTO = this.orderService.findTopByOrderTrace(dto.getOrderTrace());
        this.checkGenericValidations(orderDTO, clientPrinciple.getIin(), dto, byOtp);
        this.checkValidationsOnReverse(orderDTO, clientPrinciple.getProvider());
        List<OrderDetailDTO> details = this.orderService.findOrderDetailsByOrderHeadIdAndTransactionType(dto.getOrderTrace(), dto.getRrn(), TransactionTypeEnum.ITEM_ORDER.getCode());
        Credit creditEntity = this.creditService.findEntityById(orderDTO.getCredit());
        List<CreditDetail> creditDetailsEntity = new ArrayList();
        if (creditEntity.getCreditType().isHasDetail()) {
            creditDetailsEntity = this.creditService.findDetailsEntityByHeaderId(creditEntity.getId());
        }

        this.updateCreditsOnReverse(details, creditEntity, creditDetailsEntity);
        this.makeAndSaveOrder(orderDTO, TransactionTypeEnum.REVERSE, TransactionGroupEnum.THREE);
        this.handleActiveRequestService.deleteActiveSession(creditEntity.getParentNationalCode());
        return new ResultDTO(true, 0, true);
    }

    private void checkGenericValidations(OrderDTO orderDTO, String iin, ReverseRequestDTO dto, boolean byOtp) {
        if (!orderDTO.getProvider().equals(iin)) {
            throw new InvalidIINException();
        } else if (!orderDTO.getTerminalCode().equals(dto.getTerminalNumber())) {
            throw new InvalidTerminalException("Terminalnumber is not valid.");
        } else if (!orderDTO.getStan().equals(dto.getStan())) {
            throw new InvalidParameterException("Stan نامعتبر می باشد");
        } else if (!orderDTO.getAssignedCredit().equals(dto.getCreditAmount())) {
            throw new InvalidCreditAmountException("Transaction is not valid - credit amount is not valid.");
        } else if (!orderDTO.getRrn().equals(dto.getRrn())) {
            throw new InvalidParameterException("شماره مرجع تراکنش نامعتبر می باشد");
        } else if (byOtp && !dto.getOtp().equals(orderDTO.getCardNumber())) {
            throw new InvalidOTPException("TOPT code is not valid");
        } else {
            if (!byOtp) {
                if (Objects.isNull(dto.getNationalCode()) || dto.getNationalCode().isEmpty()) {
                    throw new InvalidNationalCodeException();
                }

                String nationalCode = this.orderService.findNationalCodeByOrderTrace(orderDTO.getOrderTrace());
                if (!dto.getNationalCode().equals(nationalCode)) {
                    throw new InvalidNationalCodeException();
                }
            }

        }
    }

    private void checkGenericValidations(OrderDTO orderDTO, String iin, ConfirmRequestDTO dto, boolean byOtp) {
        if (!orderDTO.getProvider().equals(iin)) {
            throw new InvalidIINException();
        } else if (!orderDTO.getTerminalCode().equals(dto.getTerminalNumber())) {
            throw new InvalidTerminalException("Terminalnumber is not valid.");
        } else if (!orderDTO.getStan().equals(dto.getStan())) {
            throw new InvalidParameterException("Stan نامعتبر می باشد");
        } else if (!orderDTO.getAssignedCredit().equals(dto.getCreditAmount())) {
            throw new InvalidCreditAmountException("Transaction is not valid - credit amount is not valid.");
        } else if (!orderDTO.getRrn().equals(dto.getRrn())) {
            throw new InvalidParameterException("شماره مرجع تراکنش نامعتبر می باشد");
        } else if (byOtp && !dto.getOtp().equals(orderDTO.getCardNumber())) {
            throw new InvalidOTPException("TOPT code is not valid");
        } else {
            if (!byOtp) {
                if (Objects.isNull(dto.getNationalCode()) || dto.getNationalCode().isEmpty()) {
                    throw new InvalidNationalCodeException();
                }

                String nationalCode = this.orderService.findNationalCodeByOrderTrace(orderDTO.getOrderTrace());
                if (!dto.getNationalCode().equals(nationalCode)) {
                    throw new InvalidNationalCodeException();
                }
            }

        }
    }

    private void updateCreditsOnReverse(List<OrderDetailDTO> details, Credit creditEntity, List<CreditDetail> creditDetailsEntity) {
        for(OrderDetailDTO detail : details) {
            if (detail.getIsCreditDetail()) {
                Optional<CreditDetail> creditDetailOptional = creditDetailsEntity.stream().filter((creditDetailDTO) -> creditDetailDTO.getId().equals(detail.getCredit())).findFirst();
                creditDetailOptional.ifPresent((creditDetail) -> {
                    creditDetail.setSubCredit(creditDetail.getSubCredit() + detail.getAssignedCredit());
                    creditDetail.setLatestSubCredit(creditDetail.getLatestSubCredit() - detail.getAssignedCredit());
                    creditDetail.setModifiedDate(new Date());
                });
            } else {
                creditEntity.setTotalCredit(creditEntity.getTotalCredit() + detail.getAssignedCredit());
                creditEntity.setLatestTotalCredit(creditEntity.getLatestTotalCredit() - detail.getAssignedCredit());
                creditEntity.setModifiedDate(new Date());
            }
        }

        this.creditService.updateCredit(creditEntity);
        if (creditEntity.getCreditType().isHasDetail()) {
            this.creditService.updateCreditDetailsEntity(creditDetailsEntity);
        }

    }

    @Transactional
    public ResultDTO cancel(ClientPrinciple clientPrinciple, CancelRequestDTO dto, boolean byOtp) {
        dto.setNationalCode(this.getNationalCode(dto.getNationalCode(), clientPrinciple.getIsPlain()));
        OrderDTO orderDTO = this.orderService.findTopByOrderTrace(dto.getOrderTrace());
        this.checkGenericValidations(orderDTO, clientPrinciple.getIin(), dto, byOtp);
        this.checkValidationsOnCancel(orderDTO, clientPrinciple.getProvider());
        this.makeAndSaveOnCancel(orderDTO);
        String nationalCode = this.orderService.findNationalCodeByOrderTrace(orderDTO.getOrderTrace());
        this.handleActiveRequestService.deleteActiveSession(nationalCode);
        return new ResultDTO(true, 0, true);
    }

    private void checkGenericValidations(OrderDTO orderDTO, String iin, CancelRequestDTO dto, boolean byOtp) {
        if (!orderDTO.getProvider().equals(iin)) {
            throw new InvalidIINException();
        } else if (byOtp && !dto.getOtp().equals(orderDTO.getCardNumber())) {
            throw new InvalidOTPException("TOPT code is not valid");
        } else {
            if (!byOtp) {
                if (Objects.isNull(dto.getNationalCode()) || dto.getNationalCode().isEmpty()) {
                    throw new InvalidNationalCodeException();
                }

                String nationalCode = this.orderService.findNationalCodeByOrderTrace(orderDTO.getOrderTrace());
                if (!dto.getNationalCode().equals(nationalCode)) {
                    throw new InvalidNationalCodeException();
                }
            }

        }
    }

    @Transactional
    public ResultDTO refund(ClientPrinciple clientPrinciple, RefundRequestDTO dto) {
        OrderDTO orderDTO = this.orderService.findTopByOrderTrace(dto.getOrderTrace());
        this.checkGenericValidations(orderDTO, clientPrinciple.getIin(), dto, false);
        this.checkValidationsOnRefund(orderDTO);
        this.makeAndSaveOrder(orderDTO, TransactionTypeEnum.REFUND, TransactionGroupEnum.THREE);
        return new ResultDTO(true, 0, true);
    }

    private void checkGenericValidations(OrderDTO orderDTO, String iin, RefundRequestDTO dto, boolean byOtp) {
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
        }
    }

    private void checkValidationsOnConfirm(OrderDTO orderDTO, ProviderDTO provider) {
        if (!orderDTO.getTransactionType().equals(TransactionTypeEnum.PURCHASE.getCode())) {
            throw new InvalidTransactionStatusException();
        } else {
            LocalDate recordLocalDate = orderDTO.getCreateDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
            if (Objects.isNull(provider.getFinalizeTimeLimit())) {
                LocalDate today = LocalDate.now();
                if (!recordLocalDate.isEqual(today)) {
                    throw new InvalidRequestDateException();
                }
            } else if (LocalDate.now().plusDays((long)(-provider.getFinalizeTimeLimit())).isAfter(recordLocalDate)) {
                throw new InvalidRequestDateException();
            }

        }
    }

    private void checkValidationsOnRefund(OrderDTO orderDTO) {
        if (!orderDTO.getTransactionType().equals(TransactionTypeEnum.PURCHASE.getCode())) {
            throw new InvalidTransactionStatusException();
        }
    }

    private void checkValidationsOnReverse(OrderDTO orderDTO, ProviderDTO provider) {
        if (!orderDTO.getTransactionType().equals(TransactionTypeEnum.PURCHASE.getCode())) {
            throw new InvalidTransactionStatusException();
        } else {
            LocalDate recordLocalDate = orderDTO.getCreateDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
            if (Objects.isNull(provider.getFinalizeTimeLimit())) {
                LocalDate today = LocalDate.now();
                if (!recordLocalDate.isEqual(today)) {
                    throw new InvalidRequestDateException();
                }
            } else if (LocalDate.now().plusDays((long)(-provider.getFinalizeTimeLimit())).isAfter(recordLocalDate)) {
                throw new InvalidRequestDateException();
            }

        }
    }

    private String getNationalCode(String nationalCode, Boolean isPlain) {
        return isPlain ? nationalCode : this.nationalCodeDecoder.getNationalId(nationalCode);
    }

    private void makeAndSaveOrder(OrderDTO orderDTO, TransactionTypeEnum transactionType, TransactionGroupEnum transactionGroup) {
        orderDTO.setTransactionType(transactionType.getCode());
        orderDTO.setTransactionGroup(transactionGroup.getCode());
        this.orderService.saveNewOrder(orderDTO);
    }

    private void checkValidationsOnCancel(OrderDTO orderDTO, ProviderDTO provider) {
        if (!orderDTO.getTransactionType().equals(TransactionTypeEnum.ITEM_ORDER.getCode())) {
            throw new InvalidTransactionStatusException();
        }
    }

    private void makeAndSaveOnCancel(OrderDTO orderDTO) {
        this.makeAndSaveOrder(orderDTO, TransactionTypeEnum.PURCHASE, TransactionGroupEnum.TWO);
        this.makeAndSaveOrder(orderDTO, TransactionTypeEnum.CANCEL, TransactionGroupEnum.THREE);
    }

    public PaymentTransactionServiceImpl(final OrderService orderService, final CreditService creditService, final NationalCodeDecoder nationalCodeDecoder, final HandleActiveRequestService handleActiveRequestService) {
        this.orderService = orderService;
        this.creditService = creditService;
        this.nationalCodeDecoder = nationalCodeDecoder;
        this.handleActiveRequestService = handleActiveRequestService;
    }
}
