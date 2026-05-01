package org.pooya.authsvc.api.controller;


import io.swagger.v3.oas.annotations.Parameter;
import org.pooya.authsvc.model.dto.RequestLoginDTO;
import org.pooya.authsvc.service.api.LoginService;
import org.pooya.common.configs.model.ClientPrinciple;
import org.pooya.common.model.model.dto.OtpRequestDTO;
import org.pooya.common.model.model.dto.RestResponseDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping({"/api"})
public class LoginController {
    private static final Logger log = LoggerFactory.getLogger(LoginController.class);
    private final LoginService loginService;

    @PostMapping({"/Authentication/authenticate"})
    public ResponseEntity<RestResponseDTO> login(@RequestBody RequestLoginDTO requestLoginDTO) {
        return ResponseEntity.ok(RestResponseDTO.generate(false, 200, this.loginService.loginUser(requestLoginDTO)));
    }

    @PostMapping({"/StrongAuthentication/User/get-otp"})
    public ResponseEntity<RestResponseDTO> getOtp(@Parameter(hidden = true) @SessionAttribute("clientPrinciple") ClientPrinciple clientPrinciple, @RequestBody OtpRequestDTO otpRequestDTO) {
        return ResponseEntity.ok(RestResponseDTO.generate(false, 200, this.loginService.getOtp(otpRequestDTO, clientPrinciple.getChannelType())));
    }

    public LoginController(final LoginService loginService) {
        this.loginService = loginService;
    }
}
