package org.pooya.authsvc.app.service;


import org.pooya.authsvc.model.dto.RequestLoginDTO;
import org.pooya.common.model.model.dto.OtpRequestDTO;
import org.pooya.common.model.model.dto.OtpResponseDTO;
import org.pooya.common.model.model.dto.ResultDTO;
import org.pooya.common.model.model.dto.UserDTO;

public interface LoginService {
    void register(UserDTO userDTO);

    ResultDTO loginUser(RequestLoginDTO loginDTO);

    OtpResponseDTO getOtp(OtpRequestDTO otpRequestDTO, Long channelType);
}