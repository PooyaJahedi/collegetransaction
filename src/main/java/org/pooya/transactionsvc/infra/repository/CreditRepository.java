package org.pooya.transactionsvc.infra.repository;

import org.pooya.common.dao.repository.BaseRepository;
import org.pooya.common.model.model.entity.Credit;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CreditRepository extends BaseRepository<Credit> {
    @Query("select t from Credit t where t.parentNationalCode = :parentNationalCode and t.isActive = true order by t.creditType.priority")
    List<Credit> findAllByParentNationalCodeAdnIsActive(String parentNationalCode);

    @Query("SELECT SUM(c.totalCredit) FROM Credit c WHERE c.parentNationalCode = :nationalCode")
    Long getTotalBalanceByNationalCode(String nationalCode);
}
