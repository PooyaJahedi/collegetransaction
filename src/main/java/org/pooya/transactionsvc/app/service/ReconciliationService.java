package org.pooya.transactionsvc.app.service;

import org.pooya.common.configs.model.ProviderDTO;
import org.pooya.common.model.model.dto.OrderDTO;
import org.pooya.common.model.model.dto.ResultDTO;
import org.pooya.couponsvc.model.dto.ReconciliationInquiryDTO;

public interface ReconciliationService {
    OrderDTO transactionStatusInquiry(ReconciliationInquiryDTO dto, ProviderDTO providerDTO, String iin);

    ResultDTO reverseTransaction(ReconciliationInquiryDTO dto, ProviderDTO providerDTO, String iin);

    ResultDTO confirmTransaction(ReconciliationInquiryDTO dto, ProviderDTO providerDTO, String iin);
}
