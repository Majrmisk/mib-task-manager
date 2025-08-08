package cz.muni.fi.pv168.project.business.service.validation.common;

import cz.muni.fi.pv168.project.business.service.validation.ValidationResult;

/**
 * Validator for Double properties.
 * Validates that the value is not null and not negative.
 */
public class NotNegativeDoubleValidator extends PropertyValidator<Double> {

    public NotNegativeDoubleValidator(String name) {
        super(name);
    }

    @Override
    public ValidationResult validate(Double value) {
        ValidationResult result = new ValidationResult();
        if (value == null) {
            result.add(getName() + " must not be null.");
        } else if (value < 0) {
            result.add(getName() + " must not be negative.");
        }
        return result;
    }
}
