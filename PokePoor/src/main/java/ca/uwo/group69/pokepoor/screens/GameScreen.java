package ca.uwo.group69.pokepoor.screens;

import ca.uwo.group69.pokepoor.PokePoor;
import ca.uwo.group69.pokepoor.data.users.Pet;
import ca.uwo.group69.pokepoor.data.users.Player;
import ca.uwo.group69.pokepoor.io.GameKeyManager;
import ca.uwo.group69.pokepoor.io.GameKeys;

import javax.imageio.ImageIO;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import javax.swing.*;
import java.awt.*;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class GameScreen extends BaseScreen {
    // Fields to store the rectangle's position
    private Rectangle2D.Double rect = new Rectangle2D.Double(375, 275, 50.0, 50.0);
    private Rectangle2D.Double bgRect = new Rectangle2D.Double(370, 270, 60.0, 60.0);
    private Player currentPlayer;
    private Pet currentPet;
    final private Font font = new Font("Arial", Font.PLAIN, 24);
    final private Font littleFont = new Font("Arial", Font.BOLD, 20);

    BufferedImage health;
    BufferedImage hunger;
    BufferedImage happiness;
    BufferedImage sleep;

    public GameScreen(PokePoor game) {
        super(game);

        currentPlayer = game.getCurrentlySelectedPlayer();
        currentPet = currentPlayer.getPet();

        setLayout(new BorderLayout());

        display();

        try {
            health = ImageIO.read(new File("./src/main/java/ca/uwo/group69/pokepoor/res/health.png"));
            hunger = ImageIO.read(new File("./src/main/java/ca/uwo/group69/pokepoor/res/hunger.png"));
            happiness = ImageIO.read(new File("./src/main/java/ca/uwo/group69/pokepoor/res/happiness.png"));
            sleep = ImageIO.read(new File("./src/main/java/ca/uwo/group69/pokepoor/res/sleep.png"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.X_AXIS));
        JLabel scoreLabel = new JLabel("Score: " + currentPlayer.getScore());

        JButton playButton = new JButton("Play");
        playButton.addActionListener(e -> {
            currentPet.addHappiness(30);
            playButton.setEnabled(false); // disable button
            playButton.setToolTipText("Must wait 30 seconds between play sessions");

            Thread thread = new Thread(() ->{

                long start = System.currentTimeMillis();

                while (System.currentTimeMillis() - start < 3000) {}
                playButton.setEnabled(true); // re-enable button
                playButton.setToolTipText(null); // remove tool tip

            });
            thread.start();
        });

        JButton feedButton = new JButton("Feed");

        JButton petButton = new JButton("Pet");

        JButton vetButton = new JButton("Go to vet");
        vetButton.addActionListener(e -> {
            dispose();
            game.setScreen(new VetScreen(game, this));

            vetButton.setEnabled(false); // disable button
            vetButton.setToolTipText("Must wait 10 minutes between vet visits");

            Thread thread = new Thread(() ->{

                long start = System.currentTimeMillis();

                while (System.currentTimeMillis() - start < 10*60000) {}
                vetButton.setEnabled(true); // re-enable button
                vetButton.setToolTipText(null); // remove tool tip

            });
            thread.start();
        });

        buttonPanel.add(scoreLabel);
        buttonPanel.add(playButton);
        buttonPanel.add(feedButton);
        buttonPanel.add(petButton);
        buttonPanel.add(vetButton);
        add(buttonPanel, BorderLayout.PAGE_END);

//        add(UIFactory.createButton("Play", new Dimension(100, 100), new Dimension(100, 100)), BorderLayout.PAGE_END);
//        add(UIFactory.createButton("Feed", new Dimension(100, 100), new Dimension(100, 100)), BorderLayout.PAGE_END);
//        add(UIFactory.createButton("Pet", new Dimension(100, 100), new Dimension(100, 100)), BorderLayout.PAGE_END);
//        add(UIFactory.createButton("Go to vet", new Dimension(100, 100), new Dimension(100, 100)), BorderLayout.PAGE_END);
    }

    @Override
    public void display() {
        // Any display-specific initialization can go here
        setVisible(true);
//        try {
//            game.setScreen(new VetScreen(game, this));
//        } catch (IOException ex) {
//            throw new RuntimeException(ex);
//        }
    }

    double angle = 0;

    @Override
    public void update(double delta) {
        // Diagonal line
//        rect.x += delta;
//        rect.y += delta;

        currentPet.x = 375 - 10 * 16 * Math.sin(angle) * Math.sin(angle) * Math.sin(angle);
        //currentPet.y = 275-10*(13*Math.cos(angle)-5*Math.cos(2*angle) - 2*Math.cos(3*angle)-Math.cos(4*angle));
        bgRect.x = 370 - 10 * 16 * Math.sin(angle) * Math.sin(angle) * Math.sin(angle);
        bgRect.y = 270 - 10 * (13 * Math.cos(angle) - 5 * Math.cos(2 * angle) - 2 * Math.cos(3 * angle) - Math.cos(4 * angle));

        if (currentPet.isMoving && Math.random() > 0.99) currentPet.isMoving = false;
        else if (!currentPet.isMoving && Math.random() > 0.99) currentPet.isMoving = true;

        if (currentPet.isMoving) angle += 0.01;
    }

    @Override
    protected void draw(Graphics2D g2) {
        // Optionally, clear the background each frame
        g2.setColor(Color.decode("#fbfbfb"));
        g2.fillRect(0, 0, getWidth(), getHeight());

        // Set the drawing color for the rectangle
//        g2.setColor(Color.decode("#2a2a2a"));
//        // Draw the rectangle at the new position (with width 50 and height 50)
//        g2.fill(bgRect);

        // Set the drawing color for the rectangle
        g2.setColor(Color.decode("#a9a9a9"));
        // Draw the rectangle at the new position (with width 50 and height 50)
        //g2.fill(currentPet);

        g2.drawImage(currentPet.getSprite(), (int) (currentPet.x - currentPet.width / 2), (int) (currentPet.y - currentPet.height), null);

        g2.setColor(Color.black);
        g2.setFont(font);

        // Draw pet's name
        g2.drawString(currentPet.getName(),
                this.getWidth() - (int)(0.55*font.getSize()*(currentPet.getName().length()))-10,
                font.getSize()+5);

        // Draw health bar
        int barWidth = 300;
        int barHeight = 30;
        g2.setFont(littleFont);

        g2.setColor(Color.RED);
        g2.fillRect(10, 10, (int)currentPet.getHealth()/ currentPet.max_health * barWidth, barHeight);
        g2.setColor(Color.BLACK);
        g2.drawRect(10, 10, barWidth, barHeight);
        g2.drawString("Health", 2*10, 3*10+2);
        g2.drawImage(health, barWidth+15, 10, null);


        // Draw happiness bar
        g2.setColor(Color.ORANGE);
        g2.fillRect(10, (barHeight+10)+10, (int)currentPet.getHappiness()/ currentPet.max_happiness * barWidth, barHeight);
        g2.setColor(Color.BLACK);
        g2.drawRect(10, (barHeight+10)+10, barWidth, barHeight);
        g2.drawString("Happiness", 2*10, 7*10+2);
        g2.drawImage(happiness, barWidth+15, (barHeight+10)+10, null);

        // Draw hunger bar
        g2.setColor(Color.GREEN);
        g2.fillRect(10, 2*(barHeight+10)+10, (int)currentPet.getFullness()/ currentPet.max_fullness * barWidth, barHeight);
        g2.setColor(Color.BLACK);
        g2.drawRect(10, 2*(barHeight+10)+10, barWidth, barHeight);
        g2.drawString("Hunger", 2*10, 11*10+2);
        g2.drawImage(hunger, barWidth+15, 2*(barHeight+10)+10, null);

        // Draw sleep bar
        g2.setColor(Color.BLUE);
        g2.fillRect(10, 3*(barHeight+10)+10, (int)currentPet.getSleep()/ currentPet.max_sleep * barWidth, barHeight);
        g2.setColor(Color.BLACK);
        g2.drawRect(10, 3*(barHeight+10)+10, barWidth, barHeight);
        g2.drawString("Sleep", 2*10, 15*10+2);
        g2.drawImage(sleep, barWidth+15, 3*(barHeight+10)+10, null);
    }


    @Override
    public void dispose() {
        // Any cleanup logic when disposing of the screen
        setVisible(false);
    }

    @Override
    public void keyUp(GameKeyManager manager, GameKeys key) {
        if (key.equals(GameKeys.ESC)) {
            game.setScreen(new MainMenuScreen(game));
            try {
                game.startMenuMusic();
            } catch (UnsupportedAudioFileException | LineUnavailableException | IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    @Override
    public void keyDown(GameKeyManager manager, GameKeys key) {

    }
}
