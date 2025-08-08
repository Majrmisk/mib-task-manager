package cz.muni.fi.pv168.project.ui.utils;

import cz.muni.fi.pv168.project.business.model.Category;
import cz.muni.fi.pv168.project.business.model.Task;
import cz.muni.fi.pv168.project.business.model.TimeUnit;
import cz.muni.fi.pv168.project.ui.UIDataManager;
import cz.muni.fi.pv168.project.ui.actions.menu.category.AddCategoryAction;
import cz.muni.fi.pv168.project.ui.actions.menu.timeunit.AddTimeUnitAction;
import cz.muni.fi.pv168.project.ui.model.ComboBoxModelAdapter;
import cz.muni.fi.pv168.project.ui.model.storagemodels.LogTimeInfoTableModel;
import cz.muni.fi.pv168.project.ui.renderers.CategoryComboboxRenderer;
import jiconfont.icons.font_awesome.FontAwesome;
import jiconfont.swing.IconFontSwing;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.TableRowSorter;
import javax.swing.text.NumberFormatter;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.text.DecimalFormat;
import java.text.NumberFormat;

public class UIElements {
    private static final int MANAGE_COMBO_HEIGHT = 30;

    public static JPanel createActionsButtonPanel(Action addAction,
                                                  Action editAction,
                                                  Action deleteAction) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.X_AXIS));

        JButton addBtn = createIconButton(FontAwesome.PLUS, "Add", 32, Colors.PASTEL_GREEN);
        addBtn.addActionListener(addAction);
        JButton editBtn = createIconButton(FontAwesome.WRENCH, "Edit", 32, Colors.DARKER_NEUTRAL);
        editBtn.addActionListener(editAction);
        JButton deleteBtn = createIconButton(FontAwesome.TRASH, "Delete", 32, Colors.PASTEL_RED);
        deleteBtn.addActionListener(deleteAction);

        panel.add(addBtn);
        panel.add(Box.createHorizontalStrut(8));
        panel.add(editBtn);
        panel.add(Box.createHorizontalStrut(8));
        panel.add(deleteBtn);

        return panel;
    }

    public static <E> JComboBox<E> createManageComboBox(ComboBoxModelAdapter<E> modelAdapter) {
        var comboBox = new JComboBox<>(modelAdapter);
        Dimension d = comboBox.getPreferredSize();
        d.height = MANAGE_COMBO_HEIGHT;
        comboBox.setPreferredSize(d);
        comboBox.setMaximumSize(new Dimension(Integer.MAX_VALUE, MANAGE_COMBO_HEIGHT));
        comboBox.setMinimumSize(new Dimension(0, MANAGE_COMBO_HEIGHT));

        return comboBox;
    }

    /**
     * @param buttonText Text to be shown on button
     * @param icon       Icon for the button
     * @param a          Action to be performed
     * @return Button with input characteristics
     */
    public static JButton createButton(String buttonText, Icon icon, Action a) {
        var button = new JButton(buttonText, icon);
        button.addActionListener(a);
        button.setBackground(Colors.BASE_NEUTRAL);
        button.setFocusPainted(false);
        return button;
    }

    public static JButton createIconButton(FontAwesome glyph, String tip, int size, Color iconColor) {
        JButton btn = new JButton(IconFontSwing.buildIcon(glyph, size, iconColor));
        btn.setToolTipText(tip);
        btn.setMaximumSize(new Dimension(size + 8, Integer.MAX_VALUE));
        return btn;
    }

    public static JButton createDialogClosingButton(String buttonText, Action a, Window parentWindow) {
        var button = new JButton(buttonText);
        button.addActionListener(e -> {
            if (parentWindow != null) {
                parentWindow.dispose();
            }
            a.actionPerformed(e);
        });
        button.setBackground(Colors.BASE_NEUTRAL);
        button.setFocusPainted(false);
        return button;
    }

    public static JPanel createTwoPartPanel(JComponent comboBox, JComponent button) {
        var newPanel = new JPanel(new GridBagLayout());
        var constraints = new GridBagConstraints();

        constraints.fill = GridBagConstraints.BOTH;
        constraints.weightx = 1.0;
        constraints.weighty = 1.0;
        constraints.gridx = 0;
        constraints.gridy = 0;
        newPanel.add(comboBox, constraints);

        constraints = new GridBagConstraints();
        constraints.fill = GridBagConstraints.VERTICAL;
        constraints.gridx = 1;
        constraints.gridy = 0;
        constraints.weightx = 0;
        constraints.weighty = 1.0;
        newPanel.add(button, constraints);

        return newPanel;
    }

    public static JPanel createDescriptionPanel(JTextArea area, int w, int h) {
        area.setLineWrap(true);
        area.setWrapStyleWord(true);

        JScrollPane scroll = new JScrollPane(area);
        scroll.setPreferredSize(new Dimension(w, h));

        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.add(new JLabel("Description"), BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);

        return panel;
    }

    public static JTable createLogTimeInfoTable(LogTimeInfoTableModel model, Task task) {
        TableRowSorter<LogTimeInfoTableModel> sorter = new TableRowSorter<>(model);

        JTable logTimeTable = new JTable(model);

        sorter.setRowFilter(RowFilter.numberFilter(RowFilter.ComparisonType.EQUAL, task.getId(), 0));
        logTimeTable.setRowSorter(sorter);

        var cmodel = logTimeTable.getColumnModel();
        var col = cmodel.getColumn(0);
        cmodel.removeColumn(col);

        logTimeTable.setFont(new Font("Segoe UI", Font.PLAIN, 12));

        var idColumn = logTimeTable.getColumnModel().getColumn(0);
        var nameColumn = logTimeTable.getColumnModel().getColumn(1);
        var timeColumn = logTimeTable.getColumnModel().getColumn(2);

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);

        idColumn.setCellRenderer(centerRenderer);
        nameColumn.setCellRenderer(centerRenderer);
        timeColumn.setCellRenderer(centerRenderer);

        logTimeTable.setSelectionBackground(Colors.PASTEL_LIGHT_BLUE);
        logTimeTable.setSelectionForeground(logTimeTable.getForeground());

        return logTimeTable;
    }

    public static JPanel setupCategoryTwoPartPanel(JComboBox<Category> categoryComboBox, UIDataManager data) {
        categoryComboBox.setRenderer(new CategoryComboboxRenderer());

        var addCategoryButton = createButton("", Icons.ADD_ICON,
                new AddCategoryAction(data, categoryComboBox));

        CategoryComboboxRenderer.setCategoryComboboxColor(categoryComboBox);
        categoryComboBox.addActionListener(e -> CategoryComboboxRenderer.setCategoryComboboxColor(categoryComboBox));

        return createTwoPartPanel(categoryComboBox, addCategoryButton);
    }

    public static JPanel setupTimeUnitTwoPartPanel(JComboBox<TimeUnit> timeUnitComboBox, UIDataManager data) {
        var addTimeUnitButton = createButton("", Icons.ADD_ICON,
                new AddTimeUnitAction(data, timeUnitComboBox));
        return createTwoPartPanel(timeUnitComboBox, addTimeUnitButton);
    }

    public static JFormattedTextField createDecimalFormattedTextField() {
        NumberFormat format = new DecimalFormat("#.##");
        format.setGroupingUsed(false);

        NumberFormatter formatter = new NumberFormatter(format);
        formatter.setAllowsInvalid(true);
        formatter.setMinimum(0.0);
        formatter.setValueClass(Double.class);

        JFormattedTextField field = new JFormattedTextField(formatter);
        field.setValue(0.0);
        field.setHorizontalAlignment(SwingConstants.LEFT);

        formatTextFieldBehavior(field);

        return field;
    }

    private static void formatTextFieldBehavior(JFormattedTextField field) {
        field.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();

                if (!Character.isDigit(c) && c != '.' && c != KeyEvent.VK_BACK_SPACE) {
                    e.consume();
                    Toolkit.getDefaultToolkit().beep();
                }

                if (c == '.' && field.getText().contains(".")) {
                    e.consume();
                    Toolkit.getDefaultToolkit().beep();
                }
            }
        });
    }
}
