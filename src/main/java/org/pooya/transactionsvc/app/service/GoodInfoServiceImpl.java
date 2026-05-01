package org.pooya.transactionsvc.app.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.List;
import org.incn.common.dao.repository.basic.GoodInfoViewRepository;
import org.incn.common.model.model.dto.OrderItemDTO;
import org.incn.common.model.model.entity.GoodInfoView;
import org.incn.common.service.api.GoodInfoService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class GoodInfoServiceImpl implements GoodInfoService {
    private static final Logger log = LoggerFactory.getLogger(GoodInfoServiceImpl.class);
    private final RedisTemplate redisTemplate;
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final GoodInfoViewRepository goodInfoViewRepository;

    public List<GoodInfoView> getFilledGoodsInfo(List<OrderItemDTO> orderItemDTOS, Long creditType) {
        return this.goodInfoViewRepository.findAllBySaleTypeAndBarcodeInAndIsActive(creditType, orderItemDTOS.stream().map(OrderItemDTO::getCommodityCode).toList(), true);
    }

    public GoodInfoServiceImpl(final RedisTemplate redisTemplate, final GoodInfoViewRepository goodInfoViewRepository) {
        this.redisTemplate = redisTemplate;
        this.goodInfoViewRepository = goodInfoViewRepository;
    }
}

