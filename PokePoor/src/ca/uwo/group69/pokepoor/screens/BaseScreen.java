package ca.uwo.group69.pokepoor.screens;

import javax.swing.*;
import java.awt.*;

public abstract class BaseScreen extends JPanel implements Screen {

    private boolean active = false;

    public BaseScreen() {
        // Set any default LayoutManager or other configuration here
        setLayout(null); // or better yet, a LayoutManager
        setDoubleBuffered(true);
    }

    @Override
    public JPanel getPanel() {
        return this;
    }

    @Override
    public void display() {
        setVisible(true);
        active = true;
    }

    @Override
    public void dispose() {
        setVisible(false);
        active = false;
    }

    public boolean isActive() {
        return active;
    }

    /**
     * Override paintComponent for custom drawing, if needed.
     * Swing calls paintComponent(...) whenever the panel needs to be redrawn.
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw((Graphics2D) g);
    }

    /**
     * Subclasses can implement their own drawing logic in draw(...).
     */
    protected abstract void draw(Graphics2D g2);
}