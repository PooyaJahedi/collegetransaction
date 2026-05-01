package org.pooya.commonsvc.util;

import org.springframework.util.StringUtils;

public class TextUtils {
    public TextUtils() {
    }

    public static boolean isEmpty(String value) {
        return StringUtils.isEmpty(value);
    }

    public static Long parseLong(String value) {
        return isEmpty(value) ? null : Long.parseLong(value);
    }

    public static Integer parseInt(String value) {
        return isEmpty(value) ? null : Integer.parseInt(value);
    }

    public static boolean hasText(String string) {
        return string != null && string.trim().length() != 0;
    }
}

