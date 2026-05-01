package org.pooya.commonsvc.model.enums;

public enum TransactionGroupEnum {
    ONE(1),
    TWO(2),
    THREE(3);

    private final Integer code;

    private TransactionGroupEnum(Integer code) {
        this.code = code;
    }

    public static TransactionGroupEnum getByCode(Integer code) {
        for(TransactionGroupEnum item : values()) {
            if (item.getCode().equals(code)) {
                return item;
            }
        }

        return null;
    }

    public Integer getCode() {
        return this.code;
    }
}
