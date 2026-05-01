package org.pooya.transactionsvc.app.service;

import org.pooya.couponsvc.model.dto.FamilyMemberDTO;

public interface FamilyMemberService {
    FamilyMemberDTO findByNationalCode(String nationalCode);
}
