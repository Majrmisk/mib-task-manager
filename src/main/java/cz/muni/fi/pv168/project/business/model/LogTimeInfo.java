package cz.muni.fi.pv168.project.business.model;

import cz.muni.fi.pv168.project.business.model.abstracts.Entity;

import static cz.muni.fi.pv168.project.business.model.abstracts.WorkItem.DECIMAL_FORMAT;

/**
 * Represents a log entry for time spent on a task by a user.
 */
public class LogTimeInfo extends Entity {
    private Double loggedTime;
    private final User user;
    private Long taskID;
    private final TimeUnit timeUnit;

    public LogTimeInfo(Double loggedTime, User user, Long taskID, TimeUnit timeUnit) {
        super(null);
        this.loggedTime = loggedTime;
        this.user = user;
        this.taskID = taskID;
        this.timeUnit = timeUnit;
    }

    public LogTimeInfo(Long id, Double loggedTime, User user, Long taskID, TimeUnit timeUnit) {
        super(id);
        this.loggedTime = loggedTime;
        this.user = user;
        this.taskID = taskID;
        this.timeUnit = timeUnit;
    }

    public Double getLoggedTime() {
        return this.loggedTime;
    }

    public void setLoggedTime(Double newLoggedTime) {
        this.loggedTime = newLoggedTime;
    }

    public void setTaskID(Long taskID) {
        this.taskID = taskID;
    }

    public Long getTaskID() {
        return taskID;
    }

    public Long getUserId() {
        return user.id();
    }

    public String getUsername() {
        return user.username();
    }

    public TimeUnit getTimeUnit() {
        return timeUnit;
    }

    public String getFormattedTime() {
        return DECIMAL_FORMAT.format(loggedTime / getTimeUnit().getRate()) + " " + getTimeUnit().getShortName();
    }
}
