package cz.muni.fi.pv168.project.business.model;

/**
 * Enum representing the status of a task.
 */
public enum Status {
    TO_DO("TODO"),
    IN_PROGRESS("In Progress"),
    COMPLETED("Completed"),
    ON_HOLD("On Hold");

    private final String displayName;

    Status(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}