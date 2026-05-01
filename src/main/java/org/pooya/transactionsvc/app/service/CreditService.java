package org.pooya.transactionsvc.app.service;

import org.pooya.common.model.model.entity.Credit;
import org.pooya.common.model.model.entity.CreditDetail;
import org.pooya.couponsvc.model.dto.CreditCompositeDTO;

import java.util.List;

public interface CreditService {
    CreditCompositeDTO findCreditByNationalCode(String nationalCode);

    Long getBalanceInquiry(String nationalCode);

    Credit findEntityById(Long id);

    List<CreditDetail> findDetailsEntityByHeaderId(Long headerId);

    void updateCredit(Credit credit);

    void updateCreditDetailsEntity(List<CreditDetail> creditDetailsEntity);
}
