package org.pooya.transactionsvc.app.service;

import org.pooya.common.configs.model.ClientPrinciple;
import org.pooya.common.model.model.dto.ResultDTO;
import org.pooya.couponsvc.model.dto.CancelRequestDTO;
import org.pooya.couponsvc.model.dto.ConfirmRequestDTO;
import org.pooya.couponsvc.model.dto.RefundRequestDTO;
import org.pooya.couponsvc.model.dto.ReverseRequestDTO;

public interface PaymentTransactionService {
    ResultDTO confirm(ClientPrinciple clientPrinciple, ConfirmRequestDTO dto, boolean byOtp);

    ResultDTO reverse(ClientPrinciple clientPrinciple, ReverseRequestDTO dto, boolean byOtp);

    ResultDTO cancel(ClientPrinciple clientPrinciple, CancelRequestDTO dto, boolean byOtp);

    ResultDTO refund(ClientPrinciple clientPrinciple, RefundRequestDTO dto);
}

