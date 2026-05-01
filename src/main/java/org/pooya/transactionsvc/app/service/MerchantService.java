package org.pooya.transactionsvc.app.service;

import org.pooya.common.configs.model.ClientPrinciple;
import org.pooya.couponsvc.model.dto.AddTerminalsDTO;
import org.pooya.couponsvc.model.dto.MerchantDTO;

public interface MerchantService {
    MerchantDTO findById(Long merchantId);

    MerchantDTO findByProviderAndTerminalCode(Long provider, String terminalNumber);

    MerchantDTO create(AddTerminalsDTO dto, ClientPrinciple clientPrinciple);
}
