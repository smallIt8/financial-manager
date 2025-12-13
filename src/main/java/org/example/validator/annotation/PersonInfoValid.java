package org.example.validator.annotation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import org.example.validator.PersonInfoValidated;

import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.TYPE;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

@Target(TYPE)
@Retention(RUNTIME)
@Constraint(validatedBy = PersonInfoValidated.class)
public @interface PersonInfoValid {
	String message() default "";

	Class<?>[] groups() default {};

	Class<? extends Payload>[] payload() default {};
}
