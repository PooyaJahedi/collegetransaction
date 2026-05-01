package org.pooya.authsvc.app.service;


import org.pooya.authsvc.model.dto.RequestLoginDTO;
import org.pooya.common.model.model.dto.UserDTO;

public interface UserService {
    UserDTO register(UserDTO userDTO);

    UserDTO findByUsernameAndPassword(RequestLoginDTO requestLoginDTO);

    UserDTO findByUsername(String username);
}