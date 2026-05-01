package org.pooya.commonsvc.model.enums;

public enum ConfigurationKeyEnum {
    OTP_TIME_BETWEEN_INQUIRY_PURCHASE("OTP_TIME_BETWEEN_INQUIRY_PURCHASE"),
    CARD_TIME_BETWEEN_INQUIRY_PURCHASE("CARD_TIME_BETWEEN_INQUIRY_PURCHASE"),
    OTP_MIN_AMOUNT("OTP_MIN_AMOUNT"),
    MANA_INIT_VECTOR("MANA_INIT_VECTOR"),
    MANA_KEY("MANA_KEY"),
    CHECK_USER_ACTIVE_REQUEST("CHECK_USER_ACTIVE_REQUEST"),
    RECONCILIATION_TIME("RECONCILIATION_TIME");

    private final String key;

    private ConfigurationKeyEnum(String key) {
        this.key = key;
    }

    public String getKey() {
        return this.key;
    }
}
