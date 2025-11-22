package hu.progmasters.vizsgaremek.exceptionhandling;

import hu.progmasters.vizsgaremek.domain.enums.StatusType;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StatusValidator implements ConstraintValidator<Status, StatusType> {

    Set<String> values;

    @Override
    public void initialize(Status constraintAnnotation) {

        values = Stream.of(constraintAnnotation.enumClass().getEnumConstants())
                .map(Enum::name)
                .collect(Collectors.toSet());
    }

    @Override
    public boolean isValid(StatusType statusType, ConstraintValidatorContext constraintValidatorContext) {
        return values.contains(statusType.toString());
    }
}
