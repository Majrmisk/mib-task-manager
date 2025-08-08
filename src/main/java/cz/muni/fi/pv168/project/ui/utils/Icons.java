package cz.muni.fi.pv168.project.ui.utils;

import jiconfont.swing.IconFontSwing;
import jiconfont.icons.font_awesome.FontAwesome;

import javax.swing.*;

/**
 * Icons class that loads icon images for the application from the resources.
 * This class is not instantiable and only provides static access to icons.
 */
public final class Icons {

    private static final String RESOURCE_PATH = "src/main/resources/cz.muni.fi.pv168.project.ui.resources/";
    public static final Icon DELETE_ICON = IconFontSwing.buildIcon(FontAwesome.TRASH, 24);
    public static final Icon RESET_ICON = IconFontSwing.buildIcon(FontAwesome.REFRESH, 24);
    public static final Icon MANAGE_ICON = IconFontSwing.buildIcon(FontAwesome.COG, 24);
    public static final Icon ADD_ICON = IconFontSwing.buildIcon(FontAwesome.PLUS, 24, Colors.PASTEL_GREEN);
    public static final Icon QUIT_ICON = IconFontSwing.buildIcon(FontAwesome.POWER_OFF, 24);
    public static final Icon IMPORT_ICON = IconFontSwing.buildIcon(FontAwesome.ARROW_CIRCLE_O_DOWN, 24);
    public static final Icon EXPORT_ICON = IconFontSwing.buildIcon(FontAwesome.ARROW_CIRCLE_O_UP, 24);
    public static final Icon INSPECT_ICON = IconFontSwing.buildIcon(FontAwesome.EYE, 24);
    public static final Icon NUCLEAR_QUIT_ICON = new ImageIcon(RESOURCE_PATH + "Nuclear.png");

    public static final ImageIcon MIB_TM_IMAGE = new ImageIcon(RESOURCE_PATH + "MIB_TM.png");

    public static final ImageIcon APP_ICON = new ImageIcon(RESOURCE_PATH + "AppIcon.png");


    /**
     * Private constructor to prevent instantiation.
     */
    private Icons() {
        throw new AssertionError("This class is not instantiable");
    }
}