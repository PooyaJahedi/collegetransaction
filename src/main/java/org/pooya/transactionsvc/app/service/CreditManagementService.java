package org.pooya.transactionsvc.app.service;

import org.pooya.couponsvc.model.dto.CreditManagementDTO;

import java.util.Date;

public interface CreditManagementService {
    CreditManagementDTO findByCreditId(long creditId);

    Long findSumOfReleasedByCreditAndReleaseDate(long creditId, Date releaseDate);
}
