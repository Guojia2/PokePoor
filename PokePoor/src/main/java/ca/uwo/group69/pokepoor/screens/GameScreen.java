package ca.uwo.group69.pokepoor.screens;

import ca.uwo.group69.pokepoor.PokePoor;
import java.awt.*;

public class GameScreen extends BaseScreen {
    // Fields to store the rectangle's position
    private int rectX = 0;
    private int rectY = 0;

    public GameScreen(PokePoor game) {
        super(game);
        display();
    }

    @Override
    public void display() {
        // Any display-specific initialization can go here
        setVisible(true);
    }

    @Override
    public void update() {
        // Update the rectangle's position by incrementing its x and y values
        rectX++;
        rectY++;
    }

    @Override
    protected void draw(Graphics2D g2) {
        // Optionally, clear the background each frame
        g2.setColor(Color.WHITE);
        g2.fillRect(0, 0, getWidth(), getHeight());

        // Set the drawing color for the rectangle
        g2.setColor(Color.RED);
        // Draw the rectangle at the new position (with width 50 and height 50)
        g2.fillRect(rectX, rectY, 50, 50);
    }

    @Override
    public void dispose() {
        // Any cleanup logic when disposing of the screen
        setVisible(false);
    }
}
