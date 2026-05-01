package org.pooya.commonsvc.mapper;

import org.pooya.couponsvc.model.dto.*;
import org.springframework.stereotype.Component;

@Component
public class ModelConverter {
    public ModelConverter() {
    }

    public static InquiryRequestDTO convertOtpModelToInquiryModel(OtpInquiryRequestDTO otpModel) {
        return InquiryRequestDTO.builder().orderTrace(otpModel.getOrderTrace()).rrn(otpModel.getUniqueCode()).stan(otpModel.getCounter()).nationalCode(otpModel.getNationalCode()).cardNumber(otpModel.getOtp()).otp(otpModel.getOtp()).terminalNumber(otpModel.getTerminalNumber()).channelType(otpModel.getChannelType()).requestDate(otpModel.getRequestDate()).orderItems(otpModel.getOrderItems()).mobileNumber(otpModel.getMobileNumber()).build();
    }

    public static PurchaseRequestDTO convertOtpModelToConfirmModel(OtpPurchaseRequestDTO otpModel) {
        return PurchaseRequestDTO.builder().orderTrace(otpModel.getOrderTrace()).rrn(otpModel.getUniqueCode()).stan(otpModel.getCounter()).nationalCode(otpModel.getNationalCode()).otp(otpModel.getOtp()).terminalNumber(otpModel.getTerminalNumber()).channelType(otpModel.getChannelType()).mobileNumber(otpModel.getMobileNumber()).amount(otpModel.getAmount()).creditAmount(otpModel.getCreditAmount()).build();
    }

    public static ConfirmRequestDTO convertOtpModelToConfirmModel(OtpConfirmRequestDTO otpModel) {
        return ConfirmRequestDTO.builder().orderTrace(otpModel.getOrderTrace()).rrn(otpModel.getUniqueCode()).stan(otpModel.getCounter()).nationalCode(otpModel.getNationalCode()).otp(otpModel.getOtp()).terminalNumber(otpModel.getTerminalNumber()).channelType(otpModel.getChannelType()).amount(otpModel.getAmount()).creditAmount(otpModel.getCreditAmount()).build();
    }

    public static ReverseRequestDTO convertOtpModelToReverseModel(OtpReverseRequestDTO otpModel) {
        return ReverseRequestDTO.builder().orderTrace(otpModel.getOrderTrace()).rrn(otpModel.getUniqueCode()).stan(otpModel.getCounter()).nationalCode(otpModel.getNationalCode()).otp(otpModel.getOtp()).terminalNumber(otpModel.getTerminalNumber()).channelType(otpModel.getChannelType()).amount(otpModel.getAmount()).creditAmount(otpModel.getCreditAmount()).build();
    }

    public static CancelRequestDTO convertOtpModelToCancelModel(OtpCancelRequestDTO otpModel) {
        return CancelRequestDTO.builder().orderTrace(otpModel.getOrderTrace()).rrn(otpModel.getUniqueCode()).stan(otpModel.getCounter()).nationalCode(otpModel.getNationalCode()).otp(otpModel.getOtp()).terminalNumber(otpModel.getTerminalNumber()).amount(otpModel.getAmount()).creditAmount(otpModel.getCreditAmount()).build();
    }
}
