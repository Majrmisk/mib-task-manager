package cz.muni.fi.pv168.project.ui;

import com.github.lgooddatepicker.components.DatePicker;
import cz.muni.fi.pv168.project.business.model.Category;
import cz.muni.fi.pv168.project.business.model.Status;
import cz.muni.fi.pv168.project.business.model.Task;
import cz.muni.fi.pv168.project.business.model.Template;
import cz.muni.fi.pv168.project.business.model.User;
import cz.muni.fi.pv168.project.business.service.crud.CrudService;
import cz.muni.fi.pv168.project.ui.actions.menu.task.ChooseTemplateAction;
import cz.muni.fi.pv168.project.ui.actions.menu.ResetFilterAction;
import cz.muni.fi.pv168.project.ui.actions.menu.category.AddCategoryAction;
import cz.muni.fi.pv168.project.ui.actions.menu.category.ManageCategoriesAction;
import cz.muni.fi.pv168.project.ui.actions.menu.export.ExportAction;
import cz.muni.fi.pv168.project.ui.actions.menu.export.ImportAction;
import cz.muni.fi.pv168.project.ui.actions.menu.task.DeleteTaskAction;
import cz.muni.fi.pv168.project.ui.actions.menu.task.EditTaskAction;
import cz.muni.fi.pv168.project.ui.actions.menu.task.InspectTaskAction;
import cz.muni.fi.pv168.project.ui.actions.menu.template.AddTemplateAction;
import cz.muni.fi.pv168.project.ui.actions.menu.template.DeleteTemplateAction;
import cz.muni.fi.pv168.project.ui.actions.menu.template.EditTemplateAction;
import cz.muni.fi.pv168.project.ui.actions.menu.template.ManageTemplatesAction;
import cz.muni.fi.pv168.project.ui.actions.menu.timeunit.AddTimeUnitAction;
import cz.muni.fi.pv168.project.ui.actions.menu.timeunit.ManageTimeUnitsAction;
import cz.muni.fi.pv168.project.ui.filters.TaskTableFilter;
import cz.muni.fi.pv168.project.ui.filters.TemplateTableFilter;
import cz.muni.fi.pv168.project.ui.filters.components.FilterComboboxBuilder;
import cz.muni.fi.pv168.project.ui.filters.values.SpecialFilterCategoryValues;
import cz.muni.fi.pv168.project.ui.model.TaskProgressBarRenderer;
import cz.muni.fi.pv168.project.ui.model.abstracts.BaseListModel;
import cz.muni.fi.pv168.project.ui.model.storagemodels.StatisticsTableModel;
import cz.muni.fi.pv168.project.ui.model.storagemodels.TaskTableModel;
import cz.muni.fi.pv168.project.ui.model.storagemodels.TemplateTableModel;
import cz.muni.fi.pv168.project.ui.renderers.CategoryCellRenderer;
import cz.muni.fi.pv168.project.ui.renderers.CategoryRenderer;
import cz.muni.fi.pv168.project.ui.renderers.SpecialFilterCategoryValuesRenderer;
import cz.muni.fi.pv168.project.ui.utils.Icons;
import cz.muni.fi.pv168.project.ui.utils.Colors;
import cz.muni.fi.pv168.project.util.Either;
import cz.muni.fi.pv168.project.wiring.DependencyProvider;
import jiconfont.icons.font_awesome.FontAwesome;

import javax.swing.*;
import javax.swing.event.MouseInputAdapter;
import javax.swing.table.TableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

import static cz.muni.fi.pv168.project.ui.utils.UIElements.createIconButton;

/**
 * Main application window for the MIB Task Manager.
 * Handles the creation and layout of the main frame.
 */
public class MainWindow {
    private final JFrame frame;
    private final UIDataManager data;
    private final DependencyProvider dependencyProvider;

    private final Map<Status, JCheckBox> statusCheckboxes = new EnumMap<>(Status.class);
    private final DatePicker fromDatePicker = new DatePicker();
    private final DatePicker toDatePicker = new DatePicker();

    public MainWindow(User loggedUser, DependencyProvider dependencyProvider) {
        this.frame = createFrame();
        this.dependencyProvider = dependencyProvider;
        this.data = new UIDataManager(loggedUser, dependencyProvider, frame);

        var taskTable = createTaskTable(dependencyProvider.getTaskCrudService());
        data.setTaskTable(taskTable);

        var templateTable = createTemplateTable(dependencyProvider.getTemplateCrudService());
        data.setTemplateTable(templateTable);

        var statisticsTable = createStatisticsTable();
        data.setStatisticsTable(statisticsTable);

        frame.setJMenuBar(createMenuBar());

        var taskToolBar = createTaskToolBar(taskTable, data);
        var templateToolBar = createTemplateToolBar(templateTable, data);
        frame.add(taskToolBar, BorderLayout.BEFORE_FIRST_LINE);

        var splitPane = new JSplitPane(
                JSplitPane.VERTICAL_SPLIT,
                new JScrollPane(taskTable),
                new JScrollPane(statisticsTable)
        );
        splitPane.setDividerSize(10);
        splitPane.setResizeWeight(0.82);

        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.addTab("Tasks", splitPane);
        tabbedPane.addTab("Templates", new JScrollPane(templateTable));
        tabbedPane.addChangeListener(e -> updateToolBarForSelectedTab(tabbedPane, taskToolBar, templateToolBar, frame));
        frame.add(tabbedPane, BorderLayout.CENTER);

        setUpTaskInspect();

        frame.pack();
        frame.setSize(1024, 768);
        frame.setLocationRelativeTo(null);
    }

    public void show() {
        frame.setVisible(true);
    }

    private JFrame createFrame() {
        JFrame frame = new JFrame("MIB Task Manager");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setIconImage(Icons.APP_ICON.getImage());
        return frame;
    }

    private JTable createTaskTable(CrudService<Task> taskCrudService) {
        var table = createTable(new TaskTableModel(taskCrudService));
        table.getColumnModel().getColumn(7).setCellRenderer(new TaskProgressBarRenderer());
        table.setComponentPopupMenu(createTaskTablePopupMenu());
        bindDeleteKey(table, new DeleteTaskAction(data));
        return table;
    }

    private JTable createTemplateTable(CrudService<Template> templateCrudService) {
        var table = createTable(new TemplateTableModel(templateCrudService));
        table.setComponentPopupMenu(createTemplateTablePopupMenu());
        bindDeleteKey(table, new DeleteTemplateAction(data));
        return table;
    }

    private JTable createStatisticsTable() {
        var table = new JTable(new StatisticsTableModel(data));
        table.setSelectionBackground(Colors.PASTEL_LIGHT_BLUE);
        table.setSelectionForeground(table.getForeground());
        table.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        return table;
    }

    private JTable createTable(TableModel model) {
        var table = new JTable(model);

        table.setSelectionBackground(Colors.PASTEL_BLUE);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        table.setAutoCreateRowSorter(true);
        table.getColumnModel().getColumn(2).setCellRenderer(new CategoryCellRenderer());

        return table;
    }

    private JMenuBar createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        menuBar.setBackground(new Color(240, 240, 240));

        menuBar.add(createJMenu("File",
                new ImportAction(dependencyProvider.getImportService(), this::refresh, frame),
                new ExportAction(dependencyProvider.getExportService(), frame)));
        menuBar.add(createJMenu("Templates", new AddTemplateAction(data),
                new ManageTemplatesAction(data, frame)));
        menuBar.add((createJMenu("Categories", new AddCategoryAction(data),
                new ManageCategoriesAction(data, frame))));
        menuBar.add((createJMenu("Time Units", new AddTimeUnitAction(data),
                new ManageTimeUnitsAction(data, frame))));

        return menuBar;
    }

    private JMenu createJMenu(String name, Action... actionList) {
        JMenu menu = new JMenu(name);
        if (actionList.length == 0) {
            menu.add("PLACEHOLDER_ACTION");
        }
        for (Action a : actionList) {
            menu.add(a);
        }
        return menu;
    }

    private void updateToolBarForSelectedTab(JTabbedPane tabbedPane,
                                             JToolBar taskToolBar,
                                             JToolBar templateToolBar,
                                             JFrame frame) {

        String selectedTabTitle = tabbedPane.getTitleAt(tabbedPane.getSelectedIndex());

        if ("Templates".equals(selectedTabTitle)) {
            frame.remove(taskToolBar);
            frame.add(templateToolBar, BorderLayout.BEFORE_FIRST_LINE);
        } else if ("Tasks".equals(selectedTabTitle)) {
            frame.remove(templateToolBar);
            frame.add(taskToolBar, BorderLayout.BEFORE_FIRST_LINE);
        }

        frame.revalidate();
        frame.repaint();
    }

    private JToolBar createTaskToolBar(JTable taskTable, UIDataManager data) {
        var rowSorter = new TableRowSorter<>((TaskTableModel) taskTable.getModel());
        var taskTableFilter = new TaskTableFilter(rowSorter, data);
        taskTable.setRowSorter(rowSorter);

        var filterBar = new JToolBar();
        filterBar.setFloatable(false);
        filterBar.setLayout(new FlowLayout(FlowLayout.LEFT, 5, 0));
        filterBar.setBorder(BorderFactory.createEmptyBorder(0, 5, 5, 5));

        var statusPanel = createStatusCheckboxesPanel(taskTableFilter);
        Map<Boolean, List<JCheckBox>> resetValuesCheckboxes = Map.of(
                true, statusCheckboxes.values().stream().toList(),
                false, List.of());

        var categoryComboBox = createTaskCategoryFilter(taskTableFilter, data.getCategoryListModel());

        JButton newButton = createIconButton(FontAwesome.PLUS_CIRCLE, "Add task", 36, Colors.PASTEL_GREEN);
        newButton.addActionListener(new ChooseTemplateAction(data, frame));
        var resetFiltersButton = createIconButton(FontAwesome.REFRESH, "Reset filters", 36, Colors.PASTEL_RED);
        resetFiltersButton.addActionListener(new ResetFilterAction(
                resetValuesCheckboxes,
                categoryComboBox,
                List.of(fromDatePicker, toDatePicker)));

        filterBar.add(newButton);
        filterBar.addSeparator();
        filterBar.add(statusPanel);
        filterBar.addSeparator();
        filterBar.add(createDateFilterPanel(taskTableFilter));
        filterBar.addSeparator();
        filterBar.add(createCategoryPanel(categoryComboBox));
        filterBar.addSeparator();
        filterBar.add(resetFiltersButton);

        filterBar.setPreferredSize(new Dimension(filterBar.getPreferredSize().width, 50));

        return filterBar;
    }

    private JToolBar createTemplateToolBar(JTable templateTable, UIDataManager data) {
        var rowSorter = new TableRowSorter<>((TemplateTableModel) templateTable.getModel());
        var templateTableFilter = new TemplateTableFilter(rowSorter);
        templateTable.setRowSorter(rowSorter);

        JToolBar filterBar = new JToolBar();
        filterBar.setFloatable(false);
        filterBar.setLayout(new FlowLayout(FlowLayout.LEFT, 5, 0));
        filterBar.setBorder(BorderFactory.createEmptyBorder(0, 5, 5, 5));

        var categoryComboBox = createTemplateCategoryFilter(templateTableFilter, data.getCategoryListModel());

        JButton newButton = createIconButton(FontAwesome.PLUS_CIRCLE, "Add template", 36, Colors.PASTEL_GREEN);
        newButton.addActionListener(new AddTemplateAction(data));
        var resetFiltersButton = createIconButton(FontAwesome.REFRESH, "Reset filters", 36, Colors.PASTEL_RED);
        resetFiltersButton.addActionListener(new ResetFilterAction(categoryComboBox));

        filterBar.add(newButton);
        filterBar.addSeparator();
        filterBar.add(createCategoryPanel(categoryComboBox));
        filterBar.addSeparator();
        filterBar.add(resetFiltersButton);

        return filterBar;
    }

    private JPanel createCategoryPanel(Component bottomComponent) {
        JPanel categoryPanel = new JPanel(new GridLayout(2, 1));
        categoryPanel.add(new JLabel("Category", SwingConstants.CENTER));
        categoryPanel.add(bottomComponent);
        return categoryPanel;
    }

    private JPanel createDateFilterPanel(TaskTableFilter filter) {
        JPanel panel = new JPanel(new GridLayout(2, 1, 0, 2));

        JPanel from = new JPanel(new FlowLayout(FlowLayout.RIGHT, 5, 0));
        from.add(new JLabel("Due From "));
        from.add(fromDatePicker);
        JPanel to = new JPanel(new FlowLayout(FlowLayout.RIGHT, 5, 0));
        to.add(new JLabel("Due To "));
        to.add(toDatePicker);

        panel.add(from);
        panel.add(to);

        fromDatePicker.addDateChangeListener(e -> updateDateFilter(filter));
        toDatePicker.addDateChangeListener(e -> updateDateFilter(filter));
        return panel;
    }

    private void updateDateFilter(TaskTableFilter f) {
        f.filterDueDate(fromDatePicker.getDate(), toDatePicker.getDate());
    }

    private JPanel createStatusCheckboxesPanel(TaskTableFilter filter) {
        JPanel panel = new JPanel(new GridLayout(2, 2));
        for (Status status : Status.values()) {
            JCheckBox checkBox = new JCheckBox(status.getDisplayName(), true);
            checkBox.setFocusPainted(false);
            checkBox.addActionListener(x -> applyStatusFilter(filter));
            statusCheckboxes.put(status, checkBox);
            panel.add(checkBox);
        }
        return panel;
    }

    private void applyStatusFilter(TaskTableFilter f) {
        f.filterStatus(
            statusCheckboxes.get(Status.TO_DO).isSelected(),
            statusCheckboxes.get(Status.IN_PROGRESS).isSelected(),
            statusCheckboxes.get(Status.COMPLETED).isSelected(),
            statusCheckboxes.get(Status.ON_HOLD).isSelected());
    }

    private static JComboBox<Either<SpecialFilterCategoryValues, Category>> createTaskCategoryFilter(
            TaskTableFilter taskTableFilter,
            BaseListModel<Category> categoryListModel
    ) {
        return FilterComboboxBuilder.create(SpecialFilterCategoryValues.class, categoryListModel)
                .setSelectedItem(SpecialFilterCategoryValues.ALL)
                .setSpecialValuesRenderer(new SpecialFilterCategoryValuesRenderer())
                .setValuesRenderer(new CategoryRenderer())
                .setFilter(taskTableFilter::filterCategory)
                .build();
    }

    private static JComboBox<Either<SpecialFilterCategoryValues, Category>> createTemplateCategoryFilter(
            TemplateTableFilter templateTableFilter,
            BaseListModel<Category> categoryListModel
    ) {
        return FilterComboboxBuilder.create(SpecialFilterCategoryValues.class, categoryListModel)
                .setSelectedItem(SpecialFilterCategoryValues.ALL)
                .setSpecialValuesRenderer(new SpecialFilterCategoryValuesRenderer())
                .setValuesRenderer(new CategoryRenderer())
                .setFilter(templateTableFilter::filterCategory)
                .build();
    }

    private JPopupMenu createTaskTablePopupMenu() {
        JPopupMenu menu = new JPopupMenu();
        menu.add(new EditTaskAction(data));
        menu.add(new DeleteTaskAction(data));
        menu.add(new InspectTaskAction(data));

        return menu;
    }

    private JPopupMenu createTemplateTablePopupMenu() {
        JPopupMenu menu = new JPopupMenu();
        menu.add(new EditTemplateAction(data));
        menu.add(new DeleteTemplateAction(data));
        return menu;
    }

    private void setUpTaskInspect() {
        data.getTaskTable().addMouseListener(new MouseInputAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2 && Arrays.stream(data.getTaskTable().getSelectedRows()).count() == 1) {
                    InspectTaskAction inspectAction = new InspectTaskAction(data);
                    inspectAction.actionPerformed(null);
                }
            }
        });

    }

    private void refresh() {
        data.getTaskTableModel().refresh();
        data.getCategoryListModel().refresh();
        data.getTimeUnitListModel().refresh();
        data.getTemplateTableModel().refresh();
        data.getLogTimeInfoTableModel().refresh();
    }

    private void bindDeleteKey(JTable table, Action deleteAction) {
        KeyStroke del = KeyStroke.getKeyStroke(KeyEvent.VK_DELETE, 0);
        InputMap im = table.getInputMap(JComponent.WHEN_ANCESTOR_OF_FOCUSED_COMPONENT);
        im.put(del, "delete-row");
        table.getActionMap().put("delete-row", deleteAction);
    }
}
