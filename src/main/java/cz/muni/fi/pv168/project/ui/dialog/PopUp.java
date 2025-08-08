package cz.muni.fi.pv168.project.ui.dialog;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class PopUp {

    /**
     * Creates dialogue informing user about some action
     *
     * @param message     Error messages
     * @param title       Title of the popup window
     * @param messageType JOptionPane type of message to be displayed
     * @param parent      Parent component for the dialog, can be null
     */
    public static void infoDialog(String message, String title, int messageType, Component parent) {
        if (title == null) {
            title = "User message";
        }
        JOptionPane.showMessageDialog(parent,
                message,
                title,
                messageType);
    }

    /**
     * Creates dialogue informing user about some action
     *
     * @param messages    List of error messages
     * @param title       Title of the popup window
     * @param messageType JOptionPane type of message to be displayed
     * @param parent      Parent component for the dialog, can be null
     */
    public static void infoDialog(List<String> messages, String title, int messageType, Component parent) {
        if (title == null) {
            title = "User message";
        }
        StringBuilder stringBuilder = new StringBuilder();
        for (String message : messages) {
            stringBuilder.append(message);
            stringBuilder.append("\n");
        }
        JOptionPane.showMessageDialog(parent,
                stringBuilder.toString(),
                title,
                messageType);
    }

    /**
     * Creates dialogue for asking the user, whether to add tasks or override them
     *
     * @param message Message for the user
     * @param title   Title of the popup window
     * @param options String option for two buttons
     * @param parent  Parent component for the dialog, can be null
     * @return chosen option by teh user, 0 == Override Tasks
     */
    public static int optionDialog(String message, String title, String[] options, Component parent) {
        return JOptionPane.showOptionDialog(parent,
                message,
                title,
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                options[0]);
    }
}
