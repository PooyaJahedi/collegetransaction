package org.pooya.transactionsvc.app.service;

import org.pooya.common.model.model.enums.TransactionTypeEnum;

public interface HandleActiveRequestService {
    void handleActiveRequest(String nationalCode, String orderTrace, TransactionTypeEnum transactionTypeEnum);

    void deleteActiveSession(String nationalCode);
}
