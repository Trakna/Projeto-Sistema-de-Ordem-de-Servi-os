package com.sos.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.FIELD;
import static java.lang.annotation.ElementType.PARAMETER;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

@Target({FIELD, PARAMETER})
@Retention(RUNTIME)
@Constraint(validatedBy = NoProfanityValidator.class)
@Documented
public @interface NoProfanity {
    String message() default "Conteúdo contém palavrões ou termos ofensivos.";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
