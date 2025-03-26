/**
 * An abstract screen which extends JPanel to be set as the content pane for the JFrame
 * @author Michael Quick, Josh Muszka
 * @version V1.0
 */

package ca.uwo.group69.pokepoor.screens;

import ca.uwo.group69.pokepoor.PokePoor;
import ca.uwo.group69.pokepoor.io.GameKeyListener;

import javax.swing.*;
import java.awt.*;

public abstract class BaseScreen extends JPanel implements Screen, GameKeyListener {

    protected final PokePoor game;
    private boolean active = false;

    /**
     * Creates a new base screen
     */
    public BaseScreen(PokePoor game) {
        // Set any default LayoutManager or other configuration here
        setLayout(null); // or better yet, a LayoutManager
        setDoubleBuffered(true);

        // Make screen listen for input
        game.getInputManager().addListener(this);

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
        game.getInputManager().removeListener(this);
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
        Graphics2D g2d = (Graphics2D) g;

        // Antialiasing and interpolation
        g2d.setRenderingHint(RenderingHints.KEY_ALPHA_INTERPOLATION, RenderingHints.VALUE_ALPHA_INTERPOLATION_QUALITY);
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setRenderingHint(RenderingHints.KEY_COLOR_RENDERING, RenderingHints.VALUE_COLOR_RENDER_QUALITY);
        g2d.setRenderingHint(RenderingHints.KEY_DITHERING, RenderingHints.VALUE_DITHER_ENABLE);
        g2d.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_ON);
        g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
        g2d.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);

        draw(g2d);
        getToolkit().sync();
    }

    /**
     * Subclasses can implement their own drawing logic
     */
    protected abstract void draw(Graphics2D g2);

    public void setSize(int width, int height) {
        this.setPreferredSize(new Dimension(width, height));
        game.getFrame().pack();
    }

    public void refresh() {
        this.paintImmediately(0, 0, getWidth(), getHeight());
    }

}

