package cz.muni.fi.pv168.project.ui.renderers;

import cz.muni.fi.pv168.project.business.model.Category;
import cz.muni.fi.pv168.project.util.ColorService;

import javax.swing.*;

/**
 * Renderer for {@link Category} objects, it sets the label text to the category name
 * and the background color according to the category's color.
 */
public class CategoryRenderer extends AbstractRenderer<Category> {

    public CategoryRenderer() {
        super(Category.class);
    }

    @Override
    protected void updateLabel(JLabel label, Category value) {
        label.setText(value.getName());
        label.setBackground(ColorService.customColorToAWTColor(value.getColor()));
        label.setForeground(CategoryComboboxRenderer.getRightTextColor(ColorService.customColorToAWTColor(value.getColor())));
    }
}