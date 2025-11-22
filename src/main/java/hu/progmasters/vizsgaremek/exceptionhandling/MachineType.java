package hu.progmasters.vizsgaremek.exceptionhandling;

import javax.validation.Constraint;
import javax.validation.Payload;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@Constraint(validatedBy = MachineTypeValidator.class)
public @interface MachineType {

    String message() default "Invalid types";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
