package cz.muni.fi.pv168.project.ui.actions.menu.export;

import cz.muni.fi.pv168.project.business.service.export.ImportService;
import cz.muni.fi.pv168.project.ui.dialog.PopUp;
import cz.muni.fi.pv168.project.ui.utils.Icons;
import cz.muni.fi.pv168.project.ui.workers.AsyncImporter;
import cz.muni.fi.pv168.project.util.Filter;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.File;

public class ImportAction extends AbstractAction {
    private final Importer importer;
    private final Component parent;

    public ImportAction(ImportService importService, Runnable callback, Component parent) {
        super("Import Data", Icons.IMPORT_ICON);
        this.importer = new AsyncImporter(importService, callback);
        this.parent = parent;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        int deleteData = getDataOverride(parent);
        if (deleteData == -1) {
            return;
        }

        var fileChooser = new JFileChooser();
        importer.getFormats().forEach(f -> fileChooser.addChoosableFileFilter(new Filter(f)));
        int dialogResult = fileChooser.showOpenDialog(parent);
        if (dialogResult == JFileChooser.APPROVE_OPTION) {
            File importFile = fileChooser.getSelectedFile();
            importer.importData(importFile.getAbsolutePath(), deleteData == 0);
        }
    }

    private static int getDataOverride(Component parent) {
        return PopUp.optionDialog(
                "Do you want to override existing items or add new ones?",
                "Import Options",
                new String[]{"Override", "Add"},
                parent);
    }
}
