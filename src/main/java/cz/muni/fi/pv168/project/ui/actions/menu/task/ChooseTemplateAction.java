package cz.muni.fi.pv168.project.ui.actions.menu.task;

import cz.muni.fi.pv168.project.ui.UIDataManager;
import cz.muni.fi.pv168.project.ui.dialog.task.ChooseTemplateDialog;
import cz.muni.fi.pv168.project.ui.utils.Icons;

import javax.swing.*;
import java.awt.event.ActionEvent;

/**
 * Action to choose a template for a task.
 * Opens a dialog to select a template.
 */
public class ChooseTemplateAction extends AbstractAction {

    private final UIDataManager data;
    private final JFrame frame;

    public ChooseTemplateAction(UIDataManager data,
                                JFrame frame) {
        super("Choose a template", Icons.ADD_ICON);
        this.data = data;
        this.frame = frame;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        var dialog = new ChooseTemplateDialog(frame, data);
        dialog.setVisible(true);
    }
}
