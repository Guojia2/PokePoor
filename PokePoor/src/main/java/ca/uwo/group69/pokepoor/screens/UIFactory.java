/**
 * @author Michael Quick
 * @version v1.0
 * A factory class for creating UI objects used in menus and the game
 */

package ca.uwo.group69.pokepoor.screens;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class UIFactory {
    /**
     * Creates a new JButton
     * @param label the text written in the button
     * @param prefDimension the preferred dimension of the button
     * @param maxDimension the largest size the button may expand to
     * @return a JButton with the specified parameters
     */
    public static JButton createButton(String label, Dimension prefDimension, Dimension maxDimension) {
        JButton button = new JButton(label);
        button.setFocusPainted(false);
        button.setContentAreaFilled(false);
        button.setPreferredSize(prefDimension);
        button.setMaximumSize(maxDimension);
        button.setAlignmentX(Component.CENTER_ALIGNMENT);

        return button;
    }

    /**
     * Creates a new panel to group buttons into
     * @param buttons an arraylist of all the buttons in the panel
     * @param gap the gap in between the buttons
     * @return a panel that uses a box layout to group buttons
     */
    public static JPanel createButtonPanel(ArrayList<JButton> buttons, int gap) {
        // Create a new panel with a boxlayout that holds buttons in a vertical stack
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        panel.add(Box.createVerticalStrut(gap));

        // Add the given buttons to the panel
        for (JButton button : buttons) {
            panel.add(button);
            // Put a gap/padding between buttons
            panel.add(Box.createVerticalStrut(gap));
        }

        return panel;
    }
}
