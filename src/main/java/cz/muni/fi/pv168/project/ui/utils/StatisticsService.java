package cz.muni.fi.pv168.project.ui.utils;

import cz.muni.fi.pv168.project.business.model.Statistics.Statistic;
import cz.muni.fi.pv168.project.business.model.Statistics.Statistics;
import cz.muni.fi.pv168.project.business.model.Statistics.TimeStatistic;
import cz.muni.fi.pv168.project.business.model.Status;
import cz.muni.fi.pv168.project.business.model.Task;
import cz.muni.fi.pv168.project.ui.model.storagemodels.TaskTableModel;

import javax.swing.*;
import javax.swing.table.TableModel;
import java.time.LocalDate;

public class StatisticsService {

    public static Statistics calculateGlobalStatistics(TaskTableModel taskTableModel,
                                                       LocalDate dateTime
    ) {
        return calculateStatistics(taskTableModel, dateTime, null);
    }

    public static Statistics calculateFilteredStatistics(TaskTableModel taskTableModel,
                                                         LocalDate dateTime,
                                                         RowSorter<? extends TableModel> sorter
    ) {
        return calculateStatistics(taskTableModel, dateTime, sorter);
    }

    private static Statistics calculateStatistics(
            TaskTableModel taskTableModel,
            LocalDate dateTime,
            RowSorter<? extends TableModel> sorter
    ) {
        int total = (sorter == null) ? taskTableModel.getRowCount() : sorter.getViewRowCount();
        int completed = 0, inProgress = 0, overdue = 0, logged = 0, allocated = 0;

        for (int i = 0; i < total; i++) {
            int modelIndex = (sorter == null) ? i : sorter.convertRowIndexToModel(i);
            Task task = taskTableModel.getEntity(modelIndex);

            logged += task.getLoggedTime();
            allocated += task.getAllocatedTime();

            if (task.getStatus() == Status.COMPLETED) {
                completed++;
            } else {
                inProgress++;
            }

            LocalDate dueDate = task.getDueDate();
            if (dueDate != null && dateTime.isAfter(dueDate)) {
                overdue++;
            }
        }

        return new Statistics(
                new Statistic(total),
                new Statistic(completed),
                new Statistic(inProgress),
                new Statistic(overdue),
                new TimeStatistic(logged, allocated)
        );
    }
}
