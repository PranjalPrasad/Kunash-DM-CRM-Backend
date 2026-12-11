package com.DM.CRM.settings;

import com.DM.CRM.exception.ValidationException;
import org.springframework.stereotype.Component;

import java.util.Locale;

/**
 * Checks one value against its SettingDefinition and returns the cleaned text to store.
 * The browser is never trusted: every rule is checked again here. An empty value clears an optional setting.
 * Text with &lt; or &gt; is refused, because settings are printed on invoices and put into emails.
 */
@Component
public class SettingValidator {

    public String normalize(SettingDefinition definition, String raw) {
        String value = raw == null ? "" : raw.trim();
        String name = definition.key();

        if (value.isEmpty()) {
            if (definition.required()) {
                throw new ValidationException(name + " is required");
            }
            return "";
        }
        for (int i = 0; i < value.length(); i++) {
            char ch = value.charAt(i);
            if (ch < 32 && ch != '\n') {
                throw new ValidationException(name + " has a character that is not allowed");
            }
        }
        switch (definition.type()) {
            case INTEGER:
                return normalizeInteger(definition, value);
            case BOOLEAN:
                if (!value.equalsIgnoreCase("true") && !value.equalsIgnoreCase("false")) {
                    throw new ValidationException(name + " must be true or false");
                }
                return value.toLowerCase(Locale.ROOT);
            default:
                return normalizeText(definition, value);
        }
    }

    private String normalizeInteger(SettingDefinition definition, String value) {
        int number;
        try {
            number = Integer.parseInt(value);
        } catch (NumberFormatException ex) {
            throw new ValidationException(definition.key() + " must be a whole number");
        }
        if (number < definition.min() || number > definition.max()) {
            throw new ValidationException(definition.key() + " must be between " + definition.min() + " and " + definition.max());
        }
        return String.valueOf(number);
    }

    private String normalizeText(SettingDefinition definition, String value) {
        String text = definition.upperCase() ? value.toUpperCase(Locale.ROOT) : value;
        if (text.contains("<") || text.contains(">")) {
            throw new ValidationException(definition.key() + " cannot contain < or >");
        }
        if (text.length() > definition.max()) {
            throw new ValidationException(definition.key() + " can have at most " + definition.max() + " characters");
        }
        if (definition.pattern() != null && !text.matches(definition.pattern())) {
            throw new ValidationException(definition.patternHint());
        }
        return text;
    }
}
