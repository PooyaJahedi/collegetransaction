package org.pooya.transactionsvc.infra.repository;

import org.pooya.common.dao.repository.BaseRepository;
import org.pooya.couponsvc.model.entity.Merchant;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MerchantRepository extends BaseRepository<Merchant> {
    @Query("select m from Merchant m inner join Terminal t on t.merchantId = m.id where m.provider = :provider and t.code = :terminalNumber")
    Optional<Merchant> findByProviderIdAndTerminalCode(long provider, String terminalNumber);
}

