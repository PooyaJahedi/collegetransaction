package org.pooya.transactionsvc.app.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import org.pooya.common.configs.model.ClientPrinciple;
import org.pooya.common.model.model.dto.ResultDTO;
import org.pooya.couponsvc.model.dto.BalanceInquiryDTO;
import org.pooya.couponsvc.model.dto.InquiryRequestDTO;
import org.pooya.couponsvc.model.dto.PurchaseRequestDTO;

public interface MainTransactionService {
    ResultDTO inquiry(ClientPrinciple clientPrinciple, InquiryRequestDTO dto, boolean byOtp) throws JsonProcessingException;

    ResultDTO purchase(ClientPrinciple clientPrinciple, PurchaseRequestDTO dto, boolean byOtp);

    ResultDTO balanceInquiry(ClientPrinciple clientPrinciple, BalanceInquiryDTO dto);
}
