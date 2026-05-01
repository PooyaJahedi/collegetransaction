package org.pooya.transactionsvc.app.service;

import jakarta.transaction.Transactional;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Objects;
import java.util.Random;
import org.incn.common.configs.exceptions.InvalidOTPException;
import org.incn.common.dao.repository.auth.redis.OtpRequestRedisDao;
import org.incn.common.model.model.dto.OtpRequestDTO;
import org.incn.common.model.model.entity.redis.OtpRequestRedisDTO;
import org.incn.common.model.model.enums.TransactionTypeEnum;
import org.incn.common.service.api.OtpService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class OtpServiceImpl implements OtpService {
    private static final Logger log = LoggerFactory.getLogger(OtpServiceImpl.class);
    private final OtpRequestRedisDao otpRequestRedisDao;

    @Transactional
    public OtpRequestRedisDTO getOtp(OtpRequestDTO otpRequestDTO) {
        this.checkValidations(otpRequestDTO);
        OtpRequestRedisDTO otpRequestRedisDTO = new OtpRequestRedisDTO(this.generateOtp(), otpRequestDTO.getNationalCode(), TransactionTypeEnum.ITEM_ORDER.getCode(), this.generatePassword(), "", "", "");
        return (OtpRequestRedisDTO)this.otpRequestRedisDao.save(otpRequestRedisDTO);
    }

    public OtpRequestRedisDTO findByOtpAndTransactionType(String otp, TransactionTypeEnum transactionType) {
        OtpRequestRedisDTO otpRequestRedisDTO = (OtpRequestRedisDTO)this.otpRequestRedisDao.findById(otp).orElse((Object)null);
        if (Objects.isNull(otpRequestRedisDTO)) {
            throw new InvalidOTPException("TOPT code is not valid");
        } else if (!otpRequestRedisDTO.getOtpType().equals(transactionType.getCode())) {
            throw new InvalidOTPException("TOPT code is not valid");
        } else {
            return otpRequestRedisDTO;
        }
    }

    @Transactional
    public void updateOtp(String otp, TransactionTypeEnum transactionTypeEnum) {
        OtpRequestRedisDTO otpRequestRedisDTO = (OtpRequestRedisDTO)this.otpRequestRedisDao.findById(otp).orElse((Object)null);
        if (Objects.isNull(otpRequestRedisDTO)) {
            throw new InvalidOTPException("TOPT code is not valid");
        } else {
            otpRequestRedisDTO.setOtpType(transactionTypeEnum.getCode());
            this.otpRequestRedisDao.save(otpRequestRedisDTO);
        }
    }

    @Transactional
    public void deleteByOtp(String otp) {
        OtpRequestRedisDTO otpRequestRedisDTO = (OtpRequestRedisDTO)this.otpRequestRedisDao.findById(otp).orElse((Object)null);
        if (Objects.nonNull(otpRequestRedisDTO)) {
            this.otpRequestRedisDao.delete(otpRequestRedisDTO);
        }

    }

    private String generatePassword() {
        Random random = null;

        try {
            random = SecureRandom.getInstanceStrong();
        } catch (NoSuchAlgorithmException e) {
            log.error("error on create otp: ", e);
            throw new RuntimeException(e);
        }

        int password = random.nextInt(9999);
        return String.format("%04d", password);
    }

    private String generateOtp() {
        Random random = null;

        try {
            random = SecureRandom.getInstanceStrong();
        } catch (NoSuchAlgorithmException e) {
            log.error("error on create otp: ", e);
            throw new RuntimeException(e);
        }

        int otp = random.nextInt(99999999);
        return String.format("%08d", otp);
    }

    private void checkValidations(OtpRequestDTO otpRequestDTO) {
        OtpRequestRedisDTO otpRequestRedisDTO = (OtpRequestRedisDTO)this.otpRequestRedisDao.findByNationalCode(otpRequestDTO.getNationalCode()).orElse((Object)null);
        if (Objects.nonNull(otpRequestRedisDTO)) {
            this.otpRequestRedisDao.delete(otpRequestRedisDTO);
        }

    }

    public OtpServiceImpl(final OtpRequestRedisDao otpRequestRedisDao) {
        this.otpRequestRedisDao = otpRequestRedisDao;
    }
}
