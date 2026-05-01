package org.pooya.transactionsvc.infra.repository;

import org.pooya.common.dao.repository.BaseRepository;
import org.pooya.common.model.model.entity.CreditDetail;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CreditDetailsRepository extends BaseRepository<CreditDetail> {
    List<CreditDetail> findAllByCredit(Long creditId);

    @Query("SELECT SUM(c.subCredit) FROM CreditDetail c WHERE c.parentNationalCode = :nationalCode and c.isActive = true")
    Long getTotalBalanceByNationalCode(String nationalCode);
}
