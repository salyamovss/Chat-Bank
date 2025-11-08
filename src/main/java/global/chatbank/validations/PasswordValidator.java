package global.chatbank.validations;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PasswordValidator implements ConstraintValidator<PasswordValid, String> {
    @Override
    public boolean isValid(String s, ConstraintValidatorContext context) {
        if (s == null || s.isBlank()) return false;
        return s.matches(".{8,}"); // просто 8 и более символов
    }
}