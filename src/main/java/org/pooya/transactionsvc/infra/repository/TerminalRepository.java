package org.pooya.transactionsvc.infra.repository;

import org.pooya.common.dao.repository.BaseRepository;
import org.pooya.couponsvc.model.entity.Terminal;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TerminalRepository extends BaseRepository<Terminal> {
    Optional<Terminal> findByCodeAndIin(String code, String iin);

    Boolean existsByCodeAndIin(String code, String iin);
}
