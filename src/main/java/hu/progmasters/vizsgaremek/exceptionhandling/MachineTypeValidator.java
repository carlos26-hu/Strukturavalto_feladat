package hu.progmasters.vizsgaremek.exceptionhandling;

import org.springframework.beans.factory.annotation.Value;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;
import java.util.List;

public class MachineTypeValidator implements ConstraintValidator<MachineType, String> {

    @Value("#{${listtypes}}")
    List<String> types;

    @Override
    public void initialize(MachineType constraintAnnotation) {
        ConstraintValidator.super.initialize(constraintAnnotation);
    }

    @Override
    public boolean isValid(String string, ConstraintValidatorContext constraintValidatorContext) {
        return (types.contains(string));
    }
}
