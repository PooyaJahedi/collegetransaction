package org.pooya.commonsvc.mapper;

import org.modelmapper.ModelMapper;
import org.pooya.common.model.model.entity.Credit;
import org.pooya.couponsvc.model.dto.CreditDTO;
import org.pooya.couponsvc.model.dto.SaleTypeDTO;

public class CreditConverter {
    private static final ModelMapper modelMapper = new ModelMapper();

    public CreditConverter() {
    }

    public static CreditDTO convertCreditToCreditDTO(Credit credit) {
        return CreditDTO.builder().id(credit.getId()).parentNationalCode(credit.getParentNationalCode()).familySize(credit.getFamilySize()).totalCredit(credit.getTotalCredit()).latestTotalCredit(credit.getLatestTotalCredit()).creditType((SaleTypeDTO)modelMapper.map(credit.getCreditType(), SaleTypeDTO.class)).build();
    }
}
