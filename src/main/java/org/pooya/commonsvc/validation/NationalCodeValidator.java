package org.pooya.commonsvc.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class NationalCodeValidator implements ConstraintValidator<NationalCode, String> {
    public NationalCodeValidator() {
    }

    public void initialize(NationalCode constraintAnnotation) {
    }

    public boolean isValid(String nationalCode, ConstraintValidatorContext context) {
        if (nationalCode != null && !nationalCode.equals("")) {
            nationalCode = nationalCode.trim();
            if (nationalCode.length() != 10) {
                return false;
            } else if (!nationalCode.equals("0000000000") && !nationalCode.equals("1111111111") && !nationalCode.equals("2222222222") && !nationalCode.equals("3333333333") && !nationalCode.equals("4444444444") && !nationalCode.equals("5555555555") && !nationalCode.equals("6666666666") && !nationalCode.equals("7777777777") && !nationalCode.equals("8888888888") && !nationalCode.equals("9999999999")) {
                int c = Integer.parseInt(nationalCode.substring(9, 10));
                int n = Integer.parseInt(nationalCode.substring(0, 1)) * 10 + Integer.parseInt(nationalCode.substring(1, 2)) * 9 + Integer.parseInt(nationalCode.substring(2, 3)) * 8 + Integer.parseInt(nationalCode.substring(3, 4)) * 7 + Integer.parseInt(nationalCode.substring(4, 5)) * 6 + Integer.parseInt(nationalCode.substring(5, 6)) * 5 + Integer.parseInt(nationalCode.substring(6, 7)) * 4 + Integer.parseInt(nationalCode.substring(7, 8)) * 3 + Integer.parseInt(nationalCode.substring(8, 9)) * 2;
                int r = n % 11;
                return r == 0 && r == c || r == 1 && c == 1 || r > 1 && c == 11 - r;
            } else {
                return false;
            }
        } else {
            return true;
        }
    }
}
