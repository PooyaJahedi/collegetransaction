package org.pooya.transactionsvc.app.service;

import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.pooya.common.configs.exceptions.BusinessException;
import org.pooya.common.configs.exceptions.InvalidCreditAmountException;
import org.pooya.common.model.model.entity.Credit;
import org.pooya.common.model.model.entity.CreditDetail;
import org.pooya.couponsvc.model.dto.CreditCompositeDTO;
import org.pooya.couponsvc.model.dto.CreditDTO;
import org.pooya.couponsvc.model.dto.CreditDetailDTO;
import org.pooya.couponsvc.repository.CreditDetailsRepository;
import org.pooya.couponsvc.repository.CreditRepository;
import org.pooya.couponsvc.service.api.CreditManagementService;
import org.pooya.couponsvc.service.api.CreditService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
public class CreditServiceImpl implements CreditService {
    private final CreditRepository creditRepository;
    private final CreditDetailsRepository creditDetailsRepository;
    private final ModelMapper modelMapper;
    private final CreditManagementService creditManagementService;

    public CreditCompositeDTO findCreditByNationalCode(String nationalCode) {
        List<Credit> credits = this.creditRepository.findAllByParentNationalCodeAdnIsActive(nationalCode);
        Date now = new Date();

        for(Credit credit : credits) {
            long delta = 0L;
            if (credit.getCreditType().isHasDetail()) {
                List<CreditDetailDTO> details = this.findCreditDetailByCreditId(credit.getId());
                boolean isType5 = Long.valueOf(5L).equals(credit.getCreditType().getId());
                if (isType5) {
                    long used = details.stream().mapToLong(CreditDetailDTO::getLatestSubCredit).sum() + credit.getLatestTotalCredit();
                    long released = this.creditManagementService.findSumOfReleasedByCreditAndReleaseDate(credit.getId(), now);
                    delta = released - used;
                    if (delta >= 1000L) {
                        return new CreditCompositeDTO(this.mappedCredit(credit), this.mappedDetails(details));
                    }
                } else {
                    long sumSub = details.stream().mapToLong(CreditDetailDTO::getSubCredit).sum();
                    if (sumSub >= 1000L || credit.getTotalCredit() >= 1000L) {
                        return new CreditCompositeDTO(this.mappedCredit(credit), this.mappedDetails(details));
                    }
                }
            }

            if (this.checkCredit(credit, delta)) {
                return new CreditCompositeDTO(this.mappedCredit(credit), (List)null);
            }
        }

        return null;
    }

    private boolean checkCredit(Credit credit, long canUsed) {
        if (credit.getCreditType().getId().equals(5L)) {
            return canUsed >= 1000L;
        } else {
            return credit.getTotalCredit() >= 1000L;
        }
    }

    public Long getBalanceInquiry(String nationalCode) {
        Long totalCredit = this.creditRepository.getTotalBalanceByNationalCode(nationalCode);
        Long totalCreditDetails = this.creditDetailsRepository.getTotalBalanceByNationalCode(nationalCode);
        long sum = 0L;
        if (totalCredit != null) {
            sum += totalCredit;
        }

        if (totalCreditDetails != null) {
            sum += totalCreditDetails;
        }

        return sum;
    }

    public Credit findEntityById(Long id) {
        return (Credit)this.creditRepository.findById(id).orElseThrow(() -> new BusinessException("credit not found"));
    }

    public List<CreditDetail> findDetailsEntityByHeaderId(Long headerId) {
        return this.creditDetailsRepository.findAllByCredit(headerId);
    }

    @Transactional
    public void updateCredit(Credit credit) {
        if (credit.getTotalCredit() < 0L) {
            throw new InvalidCreditAmountException();
        } else {
            this.creditRepository.save(credit);
        }
    }

    @Transactional
    public void updateCreditDetailsEntity(List<CreditDetail> creditDetailsEntity) {
        for(CreditDetail creditDetail : creditDetailsEntity) {
            if (creditDetail.getSubCredit() < 0L) {
                throw new InvalidCreditAmountException();
            }

            this.creditDetailsRepository.save(creditDetail);
        }

    }

    private List<CreditDetailDTO> mappedDetails(List<CreditDetailDTO> details) {
        return (List<CreditDetailDTO>)(details.isEmpty() ? new ArrayList() : details.stream().map((item) -> (CreditDetailDTO)this.modelMapper.map(item, CreditDetailDTO.class)).toList());
    }

    private CreditDTO mappedCredit(Credit credit) {
        return (CreditDTO)this.modelMapper.map(credit, CreditDTO.class);
    }

    private List<CreditDetailDTO> findCreditDetailByCreditId(Long credit) {
        return this.creditDetailsRepository.findAllByCredit(credit).stream().map((item) -> (CreditDetailDTO)this.modelMapper.map(item, CreditDetailDTO.class)).toList();
    }

    public CreditServiceImpl(final CreditRepository creditRepository, final CreditDetailsRepository creditDetailsRepository, final ModelMapper modelMapper, final CreditManagementService creditManagementService) {
        this.creditRepository = creditRepository;
        this.creditDetailsRepository = creditDetailsRepository;
        this.modelMapper = modelMapper;
        this.creditManagementService = creditManagementService;
    }
}
