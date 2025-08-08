package cz.muni.fi.pv168.project.business.service.validation;

import java.util.Collections;
import java.util.List;

/**
 * Exception thrown when validation fails.
 * Contains a list of validation errors.
 */
public class ValidationException extends RuntimeException {
    private final List<String> validationErrors;

    public ValidationException(String message, List<String> validationErrors) {
        super("Validation failed: " + message);
        this.validationErrors = validationErrors;
    }

    public List<String> getValidationErrors() {
        return Collections.unmodifiableList(validationErrors);
    }
}
