package cz.muni.fi.pv168.project.business.service.validation;

import cz.muni.fi.pv168.project.business.model.LogTimeInfo;
import cz.muni.fi.pv168.project.business.service.validation.common.NotNegativeDoubleValidator;
import cz.muni.fi.pv168.project.business.service.validation.interfaces.Validator;

import java.util.List;

/**
 * Validator for {@link LogTimeInfo} entities.
 * Validates that the logged time is not negative.
 */
public class LogTimeInfoValidator implements Validator<LogTimeInfo> {
    @Override
    public ValidationResult validate(LogTimeInfo loggedTime) {
        var validators = List.of(
                Validator.extracting(
                        LogTimeInfo::getLoggedTime, new NotNegativeDoubleValidator("Logged time value"))
        );

        return Validator.compose(validators).validate(loggedTime);
    }
}
