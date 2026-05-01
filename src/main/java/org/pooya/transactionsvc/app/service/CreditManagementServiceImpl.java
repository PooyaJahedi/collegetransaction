package org.pooya.transactionsvc.app.service;

import org.modelmapper.ModelMapper;
import org.pooya.couponsvc.model.dto.CreditManagementDTO;
import org.pooya.couponsvc.model.entity.CreditManagement;
import org.pooya.couponsvc.repository.CreditManagementRepository;
import org.pooya.couponsvc.service.api.CreditManagementService;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.Objects;

@Service
public class CreditManagementServiceImpl implements CreditManagementService {
    private final CreditManagementRepository creditManagementRepository;
    private final ModelMapper modelMapper;

    public CreditManagementDTO findByCreditId(long creditId) {
        CreditManagement creditManagement = (CreditManagement)this.creditManagementRepository.findByCredit(creditId).orElse((Object)null);
        return Objects.isNull(creditManagement) ? null : (CreditManagementDTO)this.modelMapper.map(creditManagement, CreditManagementDTO.class);
    }

    public Long findSumOfReleasedByCreditAndReleaseDate(long creditId, Date releaseDate) {
        return this.creditManagementRepository.findSumOfReleasedByCreditAndReleaseDate(creditId, releaseDate);
    }

    public CreditManagementServiceImpl(final CreditManagementRepository creditManagementRepository, final ModelMapper modelMapper) {
        this.creditManagementRepository = creditManagementRepository;
        this.modelMapper = modelMapper;
    }
}
