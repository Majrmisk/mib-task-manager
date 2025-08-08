package cz.muni.fi.pv168.project.business.model.Statistics;

public record Statistics(
        Statistic total,
        Statistic completed,
        Statistic inProgress,
        Statistic overdue,
        TimeStatistic logAlloc
) {
}
