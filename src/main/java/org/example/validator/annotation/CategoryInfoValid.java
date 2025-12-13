package org.example.validator.annotation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import org.example.validator.CategoryInfoValidated;

import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.TYPE;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

@Target({TYPE})
@Retention(RUNTIME)
@Constraint(validatedBy = {CategoryInfoValidated.class})
public @interface CategoryInfoValid {
	String message() default "";

	Class<?>[] groups() default {};

	Class<? extends Payload>[] payload() default {};
}
