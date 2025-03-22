package ca.uwo.group69.pokepoor.screens;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class UIFactory {
    public static JButton createButton(String label, Dimension prefDimension, Dimension maxDimension) {
        JButton button = new JButton(label);
        button.setFocusPainted(false);
        button.setContentAreaFilled(false);
        button.setPreferredSize(prefDimension);
        button.setMaximumSize(maxDimension);
        button.setAlignmentX(Component.CENTER_ALIGNMENT);

        return button;
    }

    public static JPanel createButtonPanel(ArrayList<JButton> buttons, int gap) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        panel.add(Box.createVerticalStrut(gap));

        for (JButton button : buttons) {
            panel.add(button);
            panel.add(Box.createVerticalStrut(gap));
        }

        return panel;
    }
}
