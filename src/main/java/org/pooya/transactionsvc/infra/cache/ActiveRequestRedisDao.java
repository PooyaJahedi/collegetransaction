package org.pooya.transactionsvc.infra.cache;

import org.pooya.couponsvc.model.entity.redis.ActiveRequestRedisDTO;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ActiveRequestRedisDao extends CrudRepository<ActiveRequestRedisDTO, String> {
}
