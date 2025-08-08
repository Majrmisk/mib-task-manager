package cz.muni.fi.pv168.project.ui.model;

import cz.muni.fi.pv168.project.ui.utils.Colors;

import javax.swing.*;
import javax.swing.table.TableCellRenderer;
import java.awt.*;

public class TaskProgressBarRenderer extends JProgressBar implements TableCellRenderer {


    public TaskProgressBarRenderer() {
        setStringPainted(true);
        setFont(getFont().deriveFont(Font.BOLD));
    }

    @Override
    public Component getTableCellRendererComponent(JTable table, Object value,
                                                   boolean isSelected, boolean hasFocus, int row, int column) {
        if (value instanceof Float) {
            int progress = Math.round((Float) value);
            setValue(progress);
            setString(String.join(" ", String.valueOf(progress), "%"));
            if (progress >= 100) {
                setForeground(Colors.PASTEL_RED);
            } else {
                setForeground(Colors.PASTEL_GREEN);
            }
        } else {
            setValue(0);
            setForeground(table.getForeground());
        }

        if (isSelected) {
            setBackground(table.getSelectionBackground());
        } else {
            setBackground(table.getBackground());
        }

        return this;
    }
}
