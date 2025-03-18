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

    /**
     * Clean up the screen on exit
     */
    void dispose();
}
