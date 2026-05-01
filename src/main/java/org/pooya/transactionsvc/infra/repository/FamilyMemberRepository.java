package org.pooya.transactionsvc.infra.repository;

import org.pooya.common.dao.repository.BaseRepository;
import org.pooya.couponsvc.model.entity.FamilyMember;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FamilyMemberRepository extends BaseRepository<FamilyMember> {
    Optional<FamilyMember> findByNationalCode(String nationalCode);
}
