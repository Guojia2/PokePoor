/**
 * An abstract screen which extends JPanel to be set as the content pane for the JFrame
 * @author Michael Quick
 * @version V1.0
 */

package ca.uwo.group69.pokepoor.screens;

import ca.uwo.group69.pokepoor.PokePoor;

import javax.swing.*;
import java.awt.*;

public abstract class BaseScreen extends JPanel implements Screen {

    private final PokePoor game;
    private boolean active = false;

    /**
     * Creates a new base screen
     */
    public BaseScreen(PokePoor game) {
        // Set any default LayoutManager or other configuration here
        setLayout(null); // or better yet, a LayoutManager
        setDoubleBuffered(true);

        this.game = game;
    }

    /**
     * Gets the panel that the screen is attached to
     * @return the JPanel
     */
    @Override
    public JPanel getPanel() {
        return this;
    }

    /**
     * Method to allow the screen to be displayed
     */
    @Override
    public void display() {
        setVisible(true);
        active = true;
    }

    /**
     * Method to hide and dispose of the screen
     */
    @Override
    public void dispose() {
        setVisible(false);
        active = false;
    }

    /**
     * Gets the active status of the screen
     * @return a boolean that is true if the screen is active, otherwise false
     */
    public boolean isActive() {
        return active;
    }

    /**
     * Override paintComponent for drawing
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw((Graphics2D) g);
        getToolkit().sync();
    }

    /**
     * Subclasses can implement their own drawing logic
     */
    protected abstract void draw(Graphics2D g2);
}

