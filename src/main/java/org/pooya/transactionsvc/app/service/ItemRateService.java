package org.pooya.transactionsvc.app.service;

import org.pooya.common.model.model.dto.OrderItemDTO;

public interface ItemRateService {
    void checkItemRate(OrderItemDTO orderItemDTO);
}
