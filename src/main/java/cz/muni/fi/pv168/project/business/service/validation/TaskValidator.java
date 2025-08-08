package cz.muni.fi.pv168.project.business.service.validation;

import cz.muni.fi.pv168.project.business.model.Task;
import cz.muni.fi.pv168.project.business.service.validation.common.DateValidator;
import cz.muni.fi.pv168.project.business.service.validation.common.NotNegativeDoubleValidator;
import cz.muni.fi.pv168.project.business.service.validation.common.StringLengthValidator;
import cz.muni.fi.pv168.project.business.service.validation.interfaces.Validator;

import java.util.List;

/**
 * Validator for {@link Task} entities.
 * Validates that the task is not null, has valid properties,
 * and that the allocated time is not negative.
 */
public class TaskValidator implements Validator<Task> {
    @Override
    public ValidationResult validate(Task task) {
        var validators = List.of(
                Validator.extracting(
                        Task::getName, new StringLengthValidator(1, 25, "Task name")),
                Validator.extracting(
                        Task::getCustomer, new StringLengthValidator(2, 25, "Customer")),
                Validator.extracting(
                        Task::getDescription, new StringLengthValidator(0, 500, "Description")),
                Validator.extracting(
                        Task::getAssignedTo, new StringLengthValidator(1, 25, "AssignedTo")),
                Validator.extracting(
                        Task::getDueDate, new DateValidator()),
                Validator.extracting(
                        Task::getAllocatedTime, new NotNegativeDoubleValidator("AllocatedTime")
                )
        );

        return Validator.compose(validators).validate(task);
    }
}
