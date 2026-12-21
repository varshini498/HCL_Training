package com.hcl.books.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class IsbnValidator
        implements ConstraintValidator<ValidIsbn, String> {

    @Override
    public boolean isValid(
            String value,
            ConstraintValidatorContext context) {

        if (value == null) {
            return true;
        }

        String isbn = value.replace("-", "")
                           .replace(" ", "");

        if (isbn.matches("[0-9]{9}[0-9X]")) {

            int sum = 0;

            for (int i = 0; i < 10; i++) {
                int digit = isbn.charAt(i) == 'X'
                        ? 10
                        : isbn.charAt(i) - '0';

                sum += digit * (10 - i);
            }

            return sum % 11 == 0;
        }

        if (isbn.matches("[0-9]{13}")) {

            int sum = 0;

            for (int i = 0; i < 13; i++) {
                int digit = isbn.charAt(i) - '0';

                sum += digit * (i % 2 == 0 ? 1 : 3);
            }

            return sum % 10 == 0;
        }

        return false;
    }
}