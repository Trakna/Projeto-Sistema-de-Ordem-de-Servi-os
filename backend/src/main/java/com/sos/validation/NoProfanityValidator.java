package com.sos.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.regex.Pattern;

public class NoProfanityValidator implements ConstraintValidator<NoProfanity, String> {

    private static final Pattern PROFANITY_PATTERN = Pattern.compile(
            "(?iu)\\b(?:merda|porra|caralho|foda|foda-se|foda se|bosta|puta|puto|piranha|arrombado|arrombada|cabrao|cabr\\u00e3o|escroto|escrota|ot\\u00e1rio|otaria|otario|viado|vadia|idiota|burro|desgra\\u00e7a|desgra\\u00e7ado|desgracado|desgra\\u00e7ado|cu|rola|pau|fodasse|filho da puta|filhodaputa|safado|vagabundo|vagabunda)\\b"
    );

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null || value.isBlank()) {
            return true;
        }
        return !PROFANITY_PATTERN.matcher(value).find();
    }
}
