package ca.uwo.group69.pokepoor.screens;

import ca.uwo.group69.pokepoor.PokePoor;
import ca.uwo.group69.pokepoor.io.GameKeyManager;
import ca.uwo.group69.pokepoor.io.GameKeys;

import java.awt.*;
import java.awt.geom.Rectangle2D;

public class GameScreen extends BaseScreen {
    // Fields to store the rectangle's position
    private Rectangle2D.Double rect = new Rectangle2D.Double(375, 275, 50.0, 50.0);
    private Rectangle2D.Double bgRect = new Rectangle2D.Double(370, 270, 60.0, 60.0);

    public GameScreen(PokePoor game) {
        super(game);
        display();
    }

    @Override
    public void display() {
        // Any display-specific initialization can go here
        setVisible(true);
    }

    double angle = 0;
    @Override
    public void update(double delta) {
        // Diagonal line
//        rect.x += delta;
//        rect.y += delta;

        rect.x = 375-10*16*Math.sin(angle)*Math.sin(angle)*Math.sin(angle);
        rect.y = 275-10*(13*Math.cos(angle)-5*Math.cos(2*angle) - 2*Math.cos(3*angle)-Math.cos(4*angle));
        bgRect.x = 370-10*16*Math.sin(angle)*Math.sin(angle)*Math.sin(angle);
        bgRect.y = 270-10*(13*Math.cos(angle)-5*Math.cos(2*angle) - 2*Math.cos(3*angle)-Math.cos(4*angle));
        angle+=0.03;
    }

    @Override
    protected void draw(Graphics2D g2) {
        // Optionally, clear the background each frame
        g2.setColor(Color.decode("#fbfbfb"));
        g2.fillRect(0, 0, getWidth(), getHeight());

        // Set the drawing color for the rectangle
        g2.setColor(Color.decode("#2a2a2a"));
        // Draw the rectangle at the new position (with width 50 and height 50)
        g2.fill(bgRect);

        // Set the drawing color for the rectangle
        g2.setColor(Color.decode("#a9a9a9"));
        // Draw the rectangle at the new position (with width 50 and height 50)
        g2.fill(rect);
    }

    @Override
    public void dispose() {
        // Any cleanup logic when disposing of the screen
        setVisible(false);
    }

    @Override
    public void keyUp(GameKeyManager manager, GameKeys key) {

    }

    @Override
    public void keyDown(GameKeyManager manager, GameKeys key) {

    }
}
