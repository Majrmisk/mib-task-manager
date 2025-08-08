package cz.muni.fi.pv168.project.ui.dialog.manage;

import cz.muni.fi.pv168.project.business.model.Template;
import cz.muni.fi.pv168.project.ui.UIDataManager;
import cz.muni.fi.pv168.project.ui.actions.menu.template.AddTemplateAction;
import cz.muni.fi.pv168.project.ui.actions.menu.template.DeleteTemplateAction;
import cz.muni.fi.pv168.project.ui.actions.menu.template.EditTemplateAction;
import cz.muni.fi.pv168.project.ui.dialog.abstracts.ManageDialog;
import cz.muni.fi.pv168.project.ui.model.ComboBoxModelAdapter;
import cz.muni.fi.pv168.project.ui.utils.UIElements;

import javax.swing.*;
import java.awt.*;

import static cz.muni.fi.pv168.project.ui.utils.UIElements.createActionsButtonPanel;

public class ManageTemplatesDialog extends ManageDialog {

    public ManageTemplatesDialog(JFrame parent, UIDataManager data) {
        super(parent, "Templates");
        JComboBox<Template> comboBox = UIElements.createManageComboBox(new ComboBoxModelAdapter<>(new DefaultListModel<>() {{
            for (Template template : data.getTemplateTableModel().getAllRows()) {
                addElement(template);
            }
        }}));
        add(comboBox, BorderLayout.NORTH);
        add(createActionsButtonPanel(new AddTemplateAction(data, comboBox),
                new EditTemplateAction(data, comboBox),
                new DeleteTemplateAction(data, comboBox)), BorderLayout.SOUTH);
        set();
    }
}