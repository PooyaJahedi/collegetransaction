package org.pooya.commonsvc.job;

import org.pooya.basicsvc.model.security.LogContextHolder;
import org.pooya.common.model.model.dto.OrderDTO;
import org.pooya.common.model.model.enums.TransactionGroupEnum;
import org.pooya.common.model.model.enums.TransactionTypeEnum;
import org.pooya.common.service.api.OrderService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.Calendar;
import java.util.UUID;

@Component
public class CancelOrderSchedule {
    private static final Logger log = LoggerFactory.getLogger(CancelOrderSchedule.class);
    private final OrderService orderService;
    @Value("${jobs.config.cancelNotCompletedOrder.thresholdTime}")
    private int thresholdTime;

    @Scheduled(
            cron = "${jobs.startTimerConfig.cancelNotCompletedOrder}",
            zone = "Asia/Tehran"
    )
    public void runTaskOnScheduleForAppealRequest() {
        try {
            String logUniqueIdentifier = UUID.randomUUID().toString();
            LogContextHolder.save(logUniqueIdentifier);
            log.info("job for cancel not completed order start at time :  {} with log identifier :  {} ", System.currentTimeMillis(), logUniqueIdentifier);
            Calendar calendar = Calendar.getInstance();
            calendar.add(12, -this.thresholdTime);

            for(OrderDTO orderDTO : this.orderService.getNotCompletedOrder(calendar.getTime())) {
                try {
                    this.makeAndSaveOrder(orderDTO, TransactionTypeEnum.PURCHASE, TransactionGroupEnum.TWO);
                    this.makeAndSaveOrder(orderDTO, TransactionTypeEnum.CANCEL, TransactionGroupEnum.THREE);
                } catch (Exception e) {
                    log.error("Error on insert records on not completed order by id: {}", orderDTO.getId(), e.getMessage());
                }
            }

            log.info("job for cancel not completed order end at time :  {} with log identifier :  {} ", System.currentTimeMillis(), logUniqueIdentifier);
        } finally {
            LogContextHolder.remove();
        }

    }

    private void makeAndSaveOrder(OrderDTO orderDTO, TransactionTypeEnum transactionType, TransactionGroupEnum transactionGroup) {
        orderDTO.setTransactionType(transactionType.getCode());
        orderDTO.setTransactionGroup(transactionGroup.getCode());
        this.orderService.saveNewOrder(orderDTO);
    }

    public CancelOrderSchedule(final OrderService orderService) {
        this.orderService = orderService;
    }
}
