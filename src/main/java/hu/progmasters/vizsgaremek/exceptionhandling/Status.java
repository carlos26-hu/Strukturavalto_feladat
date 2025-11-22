package hu.progmasters.vizsgaremek.exceptionhandling;


import javax.validation.Constraint;
import javax.validation.Payload;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@Constraint(validatedBy = StatusValidator.class)
public @interface Status {

    Class<? extends Enum<?>> enumClass();

    String message() default "must be any of enum ";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
