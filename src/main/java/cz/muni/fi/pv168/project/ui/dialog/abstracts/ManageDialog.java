package cz.muni.fi.pv168.project.ui.dialog.abstracts;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

/**
 * Abstract class for dialogs that manage entities, providing a common layout and setup.
 */
public abstract class ManageDialog extends JDialog {
    public ManageDialog(JFrame parent, String text) {
        super(parent, text, true);
        setLayout(new BorderLayout(5, 5));
        ((JComponent)getContentPane())
                .setBorder(new EmptyBorder(5, 5, 5, 5));
    }

    protected void set() {
        pack();
        setLocationRelativeTo(getParent());
    }
}