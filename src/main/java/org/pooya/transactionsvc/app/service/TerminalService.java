package org.pooya.transactionsvc.app.service;

import org.pooya.common.configs.model.ClientPrinciple;
import org.pooya.couponsvc.model.dto.AddTerminalsDTO;
import org.pooya.couponsvc.model.dto.TerminalDTO;

public interface TerminalService {
    TerminalDTO findByCodeAndIin(String code, String iin);

    String save(AddTerminalsDTO terminalDTO, ClientPrinciple clientPrinciple);
}
