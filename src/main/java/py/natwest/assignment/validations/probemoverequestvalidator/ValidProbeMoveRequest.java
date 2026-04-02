package py.natwest.assignment.validations.probemoverequestvalidator;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = ProbeMoveRequestValidator.class)
@Documented
public @interface ValidProbeMoveRequest {

    String message() default "Invalid probe configuration";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
