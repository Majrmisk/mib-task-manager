package cz.muni.fi.pv168.project.ui.panels.timePanels;

import javax.swing.*;
import java.awt.*;

public class InspectTaskTimePanel extends JPanel {

    private final JLabel allocatedTime;
    private final JLabel loggedTime;

    public InspectTaskTimePanel(JLabel allocatedTime,
                                JLabel loggedTime,
                                JButton addLogTimeButton) {

        this.allocatedTime = allocatedTime;
        this.loggedTime     = loggedTime;

        JPanel left = new JPanel(new BorderLayout());
        left.add(setupTimeTitlesPanel(), BorderLayout.NORTH);
        left.add(setupTimeInfoPanel(), BorderLayout.CENTER);

        setLayout(new BorderLayout(5, 0));
        add(left, BorderLayout.CENTER);
        add(addLogTimeButton, BorderLayout.EAST);
    }

    private JPanel setupTimeTitlesPanel() {
        JPanel timeTitlesPanel = new JPanel(new GridLayout(1, 2));

        timeTitlesPanel.add(new JLabel("Allocated"));
        timeTitlesPanel.add(new JLabel("Total"));

        return timeTitlesPanel;
    }

    private JPanel setupTimeInfoPanel() {
        JPanel timeInfoPanel = new JPanel();

        timeInfoPanel.setLayout(new GridLayout(1, 2, 5, 0));
        timeInfoPanel.add(this.allocatedTime);
        timeInfoPanel.add(this.loggedTime);

        return timeInfoPanel;
    }
}
