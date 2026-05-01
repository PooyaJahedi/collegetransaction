package org.pooya.commonsvc.model.enums;

public enum OtpTypeEnum {
    GENERAL(1);

    private final Integer code;

    private OtpTypeEnum(int code) {
        this.code = code;
    }

    public static OtpTypeEnum getByCode(Integer code) {
        for(OtpTypeEnum item : values()) {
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
