package cz.muni.fi.pv168.project.ui.dialog.task;

import cz.muni.fi.pv168.project.business.model.Template;
import cz.muni.fi.pv168.project.ui.UIDataManager;
import cz.muni.fi.pv168.project.ui.actions.menu.task.AddTaskAction;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

import static cz.muni.fi.pv168.project.ui.utils.UIElements.createDialogClosingButton;

/**
 * Dialog for choosing a template when adding a new task.
 */
public class ChooseTemplateDialog extends JDialog {

    public ChooseTemplateDialog(JFrame parent, UIDataManager data) {
        super(parent, "Choose a template", true);

        JPanel content = new JPanel(new BorderLayout(0, 5));
        content.setBorder(new EmptyBorder(10, 10, 10, 10));
        setContentPane(content);

        var comboBox = setupComboBox(data);
        var okButton = createDialogClosingButton("OK", new AddTaskAction(data, comboBox), this);

        add(comboBox, BorderLayout.NORTH);
        add(okButton, BorderLayout.SOUTH);
        finalizeDialogSetup(parent);
    }

    private JComboBox<Template> setupComboBox(UIDataManager data) {
        var comboBox = new JComboBox<>(new DefaultComboBoxModel<>(data.getTemplateTableModel().getAllRows().toArray(new Template[0])));
        var emptyTemplate = new Template();

        comboBox.addItem(emptyTemplate);
        comboBox.setSelectedItem(emptyTemplate);

        return comboBox;
    }

    private void finalizeDialogSetup(JFrame parent) {
        pack();
        setLocationRelativeTo(parent);
    }
}