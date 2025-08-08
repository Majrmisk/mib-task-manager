package cz.muni.fi.pv168.project.ui.actions.menu.abstracts;

import cz.muni.fi.pv168.project.ui.UIDataManager;
import cz.muni.fi.pv168.project.ui.utils.Icons;

import javax.swing.*;

/**
 * Abstract class for actions that manage entities in the application.
 */
public abstract class ManageAction extends AbstractAction {

    protected final UIDataManager data;
    protected final JFrame frame;

    public ManageAction(String text, UIDataManager data,
                        JFrame frame) {
        super(text, Icons.MANAGE_ICON);
        this.data = data;
        this.frame = frame;
    }
}
