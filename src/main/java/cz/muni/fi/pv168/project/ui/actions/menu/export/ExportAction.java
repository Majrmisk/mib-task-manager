package cz.muni.fi.pv168.project.ui.actions.menu.export;

import cz.muni.fi.pv168.project.business.service.export.ExportService;
import cz.muni.fi.pv168.project.ui.utils.Icons;
import cz.muni.fi.pv168.project.ui.workers.AsyncExporter;
import cz.muni.fi.pv168.project.util.Filter;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class ExportAction extends AbstractAction {
    private final Exporter exporter;
    private final Component parent;

    public ExportAction(ExportService exportService, Component parent) {
        super("Export Data", Icons.EXPORT_ICON);
        this.exporter = new AsyncExporter(exportService);
        this.parent = parent;
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Specify a file to save");
        exporter.getFormats().forEach(f -> fileChooser.addChoosableFileFilter(new Filter(f)));

        int dialogResult = fileChooser.showSaveDialog(parent);
        if (dialogResult == JFileChooser.APPROVE_OPTION) {
            String exportFilePath = fileChooser.getSelectedFile().getAbsolutePath();
            var filter = fileChooser.getFileFilter();
            if (filter instanceof Filter) {
                exportFilePath = ((Filter) filter).decorate(exportFilePath);
            }
            exporter.exportData(exportFilePath);
        }
    }
}

