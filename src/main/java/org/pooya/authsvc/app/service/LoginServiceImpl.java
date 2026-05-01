package org.pooya.authsvc.app.service;

import org.apache.commons.codec.digest.DigestUtils;
import org.pooya.authsvc.model.dto.RequestLoginDTO;
import org.pooya.authsvc.model.dto.ResponseLoginDTO;
import org.pooya.authsvc.service.api.LoginService;
import org.pooya.authsvc.service.api.PrincipleService;
import org.pooya.authsvc.service.api.UserService;
import org.pooya.common.configs.exceptions.UnAuthorizeException;
import org.pooya.common.configs.model.ClientPrinciple;
import org.pooya.common.model.model.dto.OtpRequestDTO;
import org.pooya.common.model.model.dto.OtpResponseDTO;
import org.pooya.common.model.model.dto.ResultDTO;
import org.pooya.common.model.model.dto.UserDTO;
import org.pooya.common.model.model.entity.redis.OtpRequestRedisDTO;
import org.pooya.common.service.api.OtpService;
import org.pooya.common.util.token.JwtUtil;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;
import java.util.concurrent.TimeUnit;

@Service
public class LoginServiceImpl implements LoginService {
    private final UserService userService;
    private final JwtUtil jwtUtil;
    private final PrincipleService principleService;
    private final RedisTemplate redisTemplate;
    private final OtpService otpService;
    @Value("${spark.system.md5.key}")
    private String md5Key;
    @Value("${config.user.token.expireTime:#{24}}")
    private Long expireTime;

    public ResultDTO loginUser(RequestLoginDTO loginDTO) {
        ValueOperations<String, ClientPrinciple> clientPrincipleValueOperations = this.redisTemplate.opsForValue();
        String var10001 = loginDTO.getPassword();
        loginDTO.setPassword(DigestUtils.md5Hex(var10001 + this.md5Key));
        UserDTO userDTO = this.userService.findByUsernameAndPassword(loginDTO);
        ClientPrinciple clientPrinciple = (ClientPrinciple)clientPrincipleValueOperations.get(loginDTO.getUsername());
        if (Objects.nonNull(clientPrinciple)) {
            return new ResultDTO(true, 0, new ResponseLoginDTO(1L, clientPrinciple.getProvider().getFirstname(), clientPrinciple.getProvider().getLastname(), userDTO.getUsername(), clientPrinciple.getToken(), userDTO.getIsActive()));
        } else {
            ClientPrinciple principle = this.principleService.getClientPrinciple(userDTO);
            principle.setToken(this.jwtUtil.generateTokenForUsers(principle, loginDTO.getUsername()));
            clientPrincipleValueOperations.set(loginDTO.getUsername(), principle, this.expireTime, TimeUnit.HOURS);
            return new ResultDTO(true, 0, new ResponseLoginDTO(1L, principle.getProvider().getFirstname(), principle.getProvider().getLastname(), userDTO.getUsername(), principle.getToken(), userDTO.getIsActive()));
        }
    }

    public OtpResponseDTO getOtp(OtpRequestDTO otpRequestDTO, Long channelType) {
        if (channelType != null && channelType == 10L) {
            OtpRequestRedisDTO otp = this.otpService.getOtp(otpRequestDTO);
            OtpResponseDTO result = new OtpResponseDTO();
            result.setOtp_main(String.valueOf(otp.getCode()));
            result.setOtp_second(otp.getPassword());
            result.setCurrentChannelTypeID(2);
            String var10001 = otp.getNationalCode();
            result.setDescription("کاربر گرامی سامانه فارا به کد ملی " + var10001 + " \r\n  کدپیامکی : " + otp.getCode() + " \r\n  رمز : " + otp.getPassword());
            return result;
        } else {
            throw new UnAuthorizeException();
        }
    }

    @Transactional
    public void register(UserDTO userDTO) {
        String var10001 = userDTO.getPassword();
        userDTO.setPassword(DigestUtils.md5Hex(var10001 + this.md5Key));
        this.userService.register(userDTO);
    }

    public LoginServiceImpl(final UserService userService, final JwtUtil jwtUtil, final PrincipleService principleService, final RedisTemplate redisTemplate, final OtpService otpService) {
        this.userService = userService;
        this.jwtUtil = jwtUtil;
        this.principleService = principleService;
        this.redisTemplate = redisTemplate;
        this.otpService = otpService;
    }
}

