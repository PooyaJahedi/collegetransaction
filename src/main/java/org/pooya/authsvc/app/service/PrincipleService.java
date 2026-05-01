package org.pooya.authsvc.app.service;

import org.pooya.common.configs.model.ClientPrinciple;
import org.pooya.common.model.model.dto.UserDTO;

public interface PrincipleService {
    ClientPrinciple getClientPrinciple(UserDTO userDTO);
}
