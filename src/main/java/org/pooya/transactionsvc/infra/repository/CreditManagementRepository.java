package org.pooya.transactionsvc.infra.repository;

import org.pooya.common.dao.repository.BaseRepository;
import org.pooya.couponsvc.model.entity.CreditManagement;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.Optional;

@Repository
public interface CreditManagementRepository extends BaseRepository<CreditManagement> {
    Optional<CreditManagement> findByCredit(long creditId);

    @Query("select coalesce(sum(t.releasedAmount), 0) from CreditManagement t where t.credit = :creditId and t.releaseDate <= :releaseDate")
    Long findSumOfReleasedByCreditAndReleaseDate(long creditId, Date releaseDate);
}
