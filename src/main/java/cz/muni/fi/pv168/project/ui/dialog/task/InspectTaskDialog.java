package cz.muni.fi.pv168.project.ui.dialog.task;

import cz.muni.fi.pv168.project.business.model.Task;
import cz.muni.fi.pv168.project.ui.UIDataManager;
import cz.muni.fi.pv168.project.ui.actions.menu.task.LogTimeAction;
import cz.muni.fi.pv168.project.ui.dialog.abstracts.EntityDialog;
import cz.muni.fi.pv168.project.ui.panels.panelFactories.InfoPanelFactory;
import cz.muni.fi.pv168.project.ui.panels.timePanels.InspectTaskTimePanel;
import cz.muni.fi.pv168.project.ui.model.storagemodels.LogTimeInfoTableModel;
import cz.muni.fi.pv168.project.ui.utils.Colors;
import jiconfont.icons.font_awesome.FontAwesome;
import cz.muni.fi.pv168.project.ui.utils.UIElements;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

import static cz.muni.fi.pv168.project.ui.utils.UIElements.*;

/**
 * Displays task details and allows logging time spent on the task.
 */
public class InspectTaskDialog extends EntityDialog<Task> {
    private final Task task;
    private final JLabel taskName = new JLabel();
    private final JTextArea description = new JTextArea();
    private final JLabel customer = new JLabel();
    private final JLabel assignedTo = new JLabel();
    private final JLabel status = new JLabel();
    private final JLabel category = new JLabel();
    private final JLabel loggedTime = new JLabel();
    private final JLabel allocatedTime = new JLabel();
    private final JLabel date = new JLabel();
    private final JLabel[] labels = {
            taskName, customer, assignedTo, status,
            category, loggedTime, allocatedTime, date
    };

    private final UIDataManager data;
    private final LogTimeInfoTableModel logTimeInfoTableModel;
    private final JTable logTimeTable;

    public InspectTaskDialog(Task task, UIDataManager data) {
        super(550, 250);

        this.data = data;
        this.task = task;
        this.logTimeInfoTableModel = data.getLogTimeInfoTableModel();
        this.logTimeTable = createLogTimeInfoTable(this.logTimeInfoTableModel, this.task);

        setValues();
        styleFields();
        setupPanels();
    }

    private void setupPanels() {
        JPanel detailsPanel = new JPanel();
        JPanel logPanel = new JPanel();

        super.getPanel().setLayout(new GridLayout(1, 2));
        detailsPanel.setLayout(new BorderLayout());
        logPanel.setLayout(new BorderLayout());

        detailsPanel.setBorder(new EmptyBorder(0, 0, 0, 15));

        super.getLabelPanel().setLayout(new GridLayout(0, 1));
        super.getComponentPanel().setLayout(new GridLayout(0, 1));

        super.getPanel().add(detailsPanel);
        super.getPanel().add(logPanel);

        detailsPanel.add(setupInfoPanel());
        detailsPanel.add(createDescriptionPanel(), BorderLayout.SOUTH);

        logPanel.add(setupLogTablePanel(), BorderLayout.CENTER);
        logPanel.add(setupLogTimePanel(), BorderLayout.SOUTH);
    }

    private JPanel setupLogTimePanel() {
        JButton logTimeBtn = createIconButton(
                FontAwesome.PLUS,
                "Log time",
                32,
                Colors.PASTEL_GREEN
        );
        logTimeBtn.addActionListener(new LogTimeAction(data, this, task));

        return new InspectTaskTimePanel(allocatedTime, loggedTime, logTimeBtn);
    }

    private JPanel setupInfoPanel() {
        return InfoPanelFactory.createPanel(taskName, customer, category, assignedTo, status, date);
    }

    private JPanel createDescriptionPanel() {
        return UIElements.createDescriptionPanel(description, 200, 100);
    }

    private JPanel setupLogTablePanel() {
        JScrollPane scrollPane = new JScrollPane(logTimeTable);
        scrollPane.setPreferredSize(new Dimension(230, 160));

        JPanel panel = new JPanel(new BorderLayout());
        panel.add(scrollPane, BorderLayout.CENTER);
        return panel;
    }

    private void styleFields() {
        for (JLabel label : labels) {
            label.setOpaque(true);
            label.setBackground(Colors.FIELD_NEUTRAL);
            label.setHorizontalAlignment(SwingConstants.CENTER);
        }
        description.setEditable(false);
        description.setFocusable(false);
        description.setOpaque(true);
        description.setBackground(Colors.FIELD_NEUTRAL);
    }

    private void setValues() {
        taskName.setText(task.getName());
        taskName.setBorder(taskName.getBorder());
        description.setText(task.getDescription());
        customer.setText(task.getCustomer());
        assignedTo.setText(task.getAssignedTo());
        category.setText(task.getCategory().getName());
        status.setText(task.getStatus().toString());
        allocatedTime.setText(task.getFormattedAllocatedTime());
        loggedTime.setText(task.getFormattedLoggedTime());
        date.setText(task.getDueDate().toString());
    }

    public void updateLoggedTime() {
        loggedTime.setText(task.getFormattedLoggedTime());
        logTimeInfoTableModel.refresh();
    }

    @Override
    public Task getEntity() {
        return task;
    }
}
