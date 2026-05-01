package org.pooya.commonsvc.model.enums;

public enum TransactionTypeEnum {
    ITEM_ORDER(100L),
    PURCHASE(200L),
    CONFIRM(220L),
    CANCEL(120L),
    REVERSE(420L),
    REFUND(440L),
    BALANCE(140L),
    CARD_PIN_VALIDATION(150L),
    SALE_TYPE_INQUIRY(130L),
    TRANSACTION_INQUIRY(320L),
    RECONCILIATION_INQUIRY(522L),
    SET_RECONCILIATION_CONFIRM(522L),
    SET_RECONCILIATION_REVERSE(523L),
    TRANSACTION_REPORT(140L);

    private final Long code;

    private TransactionTypeEnum(Long code) {
        this.code = code;
    }

    public static TransactionTypeEnum getByCode(Long code) {
        for(TransactionTypeEnum item : values()) {
            if (item.getCode().equals(code)) {
                return item;
            }
        }

        return null;
    }

    public Long getCode() {
        return this.code;
    }
}
