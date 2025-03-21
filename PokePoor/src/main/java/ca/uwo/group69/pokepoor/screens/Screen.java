/**
 * Container for all objects to be drawn on the JFrame window
 * @author Michael Quick
 * @version V1.0
 */

package ca.uwo.group69.pokepoor.screens;

import javax.swing.*;

public interface Screen {
    /**
     * Returns the JPanel that represents this screen.
     */
    JPanel getPanel();

    /**
     * Display the screen.
     */
    void display();

    void update(double delta);
    /**
     * Clean up the screen on exit
     */
    void dispose();

    void setSize(int width, int height);

    int getWidth();

    int getHeight();

    void refresh();
}


