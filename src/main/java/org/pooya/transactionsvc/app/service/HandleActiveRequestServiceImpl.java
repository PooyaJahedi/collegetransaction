package org.pooya.transactionsvc.app.service;

import org.pooya.common.configs.exceptions.InvalidTransactionStatusException;
import org.pooya.common.configs.exceptions.NationalCodeLockedException;
import org.pooya.common.model.model.dto.ConfigurationDTO;
import org.pooya.common.model.model.enums.ConfigurationKeyEnum;
import org.pooya.common.model.model.enums.TransactionTypeEnum;
import org.pooya.common.service.api.ConfigurationService;
import org.pooya.couponsvc.model.entity.redis.ActiveRequestRedisDTO;
import org.pooya.couponsvc.repository.redis.ActiveRequestRedisDao;
import org.pooya.couponsvc.service.api.HandleActiveRequestService;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
public class HandleActiveRequestServiceImpl implements HandleActiveRequestService {
    private final ActiveRequestRedisDao activeRequestRedisDao;
    private final ConfigurationService configurationService;

    public void handleActiveRequest(String nationalCode, String orderTrace, TransactionTypeEnum transactionTypeEnum) {
        ConfigurationDTO configuration = this.configurationService.getConfigurationByKey(ConfigurationKeyEnum.CHECK_USER_ACTIVE_REQUEST.getKey());
        if (!Objects.isNull(configuration) && configuration.isActive()) {
            ActiveRequestRedisDTO activeRequestRedisDTO = (ActiveRequestRedisDTO)this.activeRequestRedisDao.findById("active_request_" + nationalCode).orElse((Object)null);
            if (Objects.nonNull(activeRequestRedisDTO)) {
                switch (transactionTypeEnum) {
                    case ITEM_ORDER:
                        throw new NationalCodeLockedException("user have a active request");
                    case PURCHASE:
                        if (!activeRequestRedisDTO.getStatusCode().equals(TransactionTypeEnum.ITEM_ORDER.getCode())) {
                            throw new InvalidTransactionStatusException("please call item order inquiry first");
                        }

                        if (!activeRequestRedisDTO.getOrderTraceId().equals(orderTrace)) {
                            throw new InvalidTransactionStatusException("invalid order trace");
                        }

                        activeRequestRedisDTO.setStatusCode(TransactionTypeEnum.PURCHASE.getCode());
                }
            } else {
                if (!transactionTypeEnum.equals(TransactionTypeEnum.ITEM_ORDER)) {
                    throw new InvalidTransactionStatusException("please call item order inquiry first");
                }

                this.handleRequest(nationalCode, orderTrace, transactionTypeEnum);
            }

        }
    }

    public void deleteActiveSession(String nationalCode) {
        if (!Objects.isNull(nationalCode) && !nationalCode.isEmpty()) {
            this.activeRequestRedisDao.deleteById("active_request_" + nationalCode);
        }
    }

    private void handleRequest(String nationalCode, String orderTrace, TransactionTypeEnum transactionTypeEnum) {
        String ttl = this.configurationService.findValueByKey(ConfigurationKeyEnum.CHECK_USER_ACTIVE_REQUEST.getKey());
        this.activeRequestRedisDao.save(new ActiveRequestRedisDTO("active_request_" + nationalCode, orderTrace, transactionTypeEnum.getCode(), Long.parseLong(ttl)));
    }

    public HandleActiveRequestServiceImpl(final ActiveRequestRedisDao activeRequestRedisDao, final ConfigurationService configurationService) {
        this.activeRequestRedisDao = activeRequestRedisDao;
        this.configurationService = configurationService;
    }
}

