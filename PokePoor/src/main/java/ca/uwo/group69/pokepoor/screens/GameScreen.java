package ca.uwo.group69.pokepoor.screens;

import ca.uwo.group69.pokepoor.PokePoor;
import ca.uwo.group69.pokepoor.data.enums.inventory.FoodType;
import ca.uwo.group69.pokepoor.data.enums.inventory.GiftType;
import ca.uwo.group69.pokepoor.data.enums.pet.State;
import ca.uwo.group69.pokepoor.data.inventory.InventoryItem;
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
import java.util.Arrays;
import java.util.Collections;
import java.util.Random;

public class GameScreen extends BaseScreen {
    private static long SCORE_COOLDOWN = 10000;
    private static long SLEEP_COOLDOWN = 3000;
    private static long HUNGER_COOLDOWN = 5000;
    private static long HAPPY_COOLDOWN = 5000;
    private static long ITEM_COOLDOWN = 10000;

    // Fields to store the rectangle's position
    private Rectangle2D.Double rect = new Rectangle2D.Double(375, 275, 50.0, 50.0);
    private Rectangle2D.Double bgRect = new Rectangle2D.Double(370, 270, 60.0, 60.0);
    private final Font font = new Font("Arial", Font.PLAIN, 24);
    private final Font littleFont = new Font("Arial", Font.BOLD, 20);

    private long lastScoreTime;

    BufferedImage health;
    BufferedImage hunger;
    BufferedImage happiness;
    BufferedImage sleep;

    long happinessTimer = System.currentTimeMillis();
    long hungerTimer = System.currentTimeMillis();
    long sleepTimer = System.currentTimeMillis();
    long itemTimer = System.currentTimeMillis();

    public GameScreen(PokePoor game) {
        super(game);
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

        JButton playButton = new JButton("Play");
        playButton.setFocusable(false);
        playButton.addActionListener(e -> {
            game.getCurrentPet().addHappiness(30);
            playButton.setEnabled(false); // disable button
            playButton.setToolTipText("Must wait 30 seconds between play sessions");

            Thread thread = new Thread(() -> {

                long start = System.currentTimeMillis();

                while (System.currentTimeMillis() - start < 30000) {
                }
                playButton.setEnabled(true); // re-enable button
                playButton.setToolTipText(null); // remove tool tip

            });
            thread.start();
        });

        JButton feedButton = new JButton("Feed");
        feedButton.setFocusable(false);
        feedButton.addActionListener(e -> {
            game.getCurrentPet().addFullness(game.getCurrentPet().max_fullness - game.getCurrentPet().getFullness());
            feedButton.setEnabled(false); // disable button
            feedButton.setToolTipText("Must wait 30 seconds between feeding sessions");
            Thread thread = new Thread(() -> {

                long start = System.currentTimeMillis();

                while (System.currentTimeMillis() - start < 30000) {
                }
                feedButton.setEnabled(true); // re-enable button
                feedButton.setToolTipText(null); // remove tool tip

            });
            thread.start();
        });

        JButton exerciseButton = new JButton("Exercise");
        exerciseButton.setFocusable(false);
        exerciseButton.addActionListener(e -> {
            game.getCurrentPet().addHealth(10);
            game.getCurrentPet().useFullness(5);
            game.getCurrentPet().useSleep(5);
        });

        JButton sleepButton = new JButton("Sleep");
        sleepButton.setFocusable(false);
        sleepButton.addActionListener(e -> {
            HAPPY_COOLDOWN = 10000000;
            SLEEP_COOLDOWN = 10000000;
            HUNGER_COOLDOWN = 10000000;

            game.getCurrentPet().setState(State.SLEEPING);
            sleepButton.setEnabled(false); // disable button
            sleepButton.setToolTipText("Wait until the pet gets a good night's sleep!");

            Thread thread = new Thread(() -> {
                while (game.getCurrentPet().getSleep() < game.getCurrentPet().max_sleep) {
                    game.getCurrentPet().addSleep(10);
                    game.getCurrentPet().setState(State.SLEEPING);

                    try {
                        Thread.sleep(1000); // Wait for 1 second before adding sleep again
                    } catch (InterruptedException ex) {
                        ex.printStackTrace();
                        break; // Exit loop if interrupted
                    }
                }

                // Re-enable button after sleeping is complete
                SwingUtilities.invokeLater(() -> {
                    sleepButton.setEnabled(true);
                    sleepButton.setToolTipText(null);
                    game.getCurrentPet().checkRestoreNormal();
                    game.getCurrentPet().setState(State.valueOf(game.getCurrentPet().getState()));
                    HAPPY_COOLDOWN = 3000;
                    SLEEP_COOLDOWN = 5000;
                    HUNGER_COOLDOWN = 5000;
                });
            });
            thread.start();
        });


        JButton vetButton = new JButton("Go to vet");
        vetButton.setFocusable(false);
        vetButton.addActionListener(e -> {
            dispose();
            game.setScreen(new VetScreen(game, this));
            game.getCurrentPet().addHealth(50);
            vetButton.setEnabled(false); // disable button
            vetButton.setToolTipText("Must wait 1 minute between vet visits");

            Thread thread = new Thread(() -> {

                long start = System.currentTimeMillis();

                while (System.currentTimeMillis() - start < 10 * 60000) {
                }
                vetButton.setEnabled(true); // re-enable button
                vetButton.setToolTipText(null); // remove tool tip

            });
            thread.start();
        });

        JButton giftButton = new JButton("Give Gift");
        giftButton.setFocusable(false);
        giftButton.addActionListener(e -> {
            game.getCurrentPet().addHappiness(game.getCurrentPet().max_happiness - game.getCurrentPet().getHappiness());
            giftButton.setEnabled(false); // disable button
            giftButton.setToolTipText("Must wait 30 seconds between giving gift sessions");
            Thread thread = new Thread(() -> {

                long start = System.currentTimeMillis();

                while (System.currentTimeMillis() - start < 30000) {
                }
                giftButton.setEnabled(true); // re-enable button
                giftButton.setToolTipText(null); // remove tool tip

            });
            thread.start();
        });

        buttonPanel.add(playButton);
        buttonPanel.add(exerciseButton);
        buttonPanel.add(vetButton);
        buttonPanel.add(sleepButton);
        buttonPanel.add(feedButton);
        buttonPanel.add(giftButton);
        add(buttonPanel, BorderLayout.PAGE_END);

        lastScoreTime = System.currentTimeMillis();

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
        if (System.currentTimeMillis() - happinessTimer >= HAPPY_COOLDOWN) {
            happinessTimer = System.currentTimeMillis();
            game.getCurrentPet().useHappiness(10);
        }

        if (System.currentTimeMillis() - hungerTimer >= HUNGER_COOLDOWN) {
            hungerTimer = System.currentTimeMillis();
            game.getCurrentPet().useFullness(10);
        }

        if (System.currentTimeMillis() - sleepTimer >= SLEEP_COOLDOWN) {
            sleepTimer = System.currentTimeMillis();
            game.getCurrentPet().useSleep(10);
        }

        if (System.currentTimeMillis() - itemTimer >= ITEM_COOLDOWN) {
            itemTimer = System.currentTimeMillis();
            InventoryItem gift;
            InventoryItem food;
            Random rand = new Random();
            int giftRand = rand.nextInt(3); // random numbers 0-2
            int foodRand = rand.nextInt(3);
            // Get random gift
            if (giftRand == 0) {
                gift = new InventoryItem(1, GiftType.BRUSH, null);
            } else if (giftRand == 1) {
                gift = new InventoryItem(1, GiftType.TOY, null);
            } else {
                gift = new InventoryItem(1, GiftType.DUMBBELL, null);
            }
            // Get random food
            if (foodRand == 0) {
                food = new InventoryItem(1, null, FoodType.APPLE);
            } else if (foodRand == 1) {
                food = new InventoryItem(1, null, FoodType.BANANA);
            } else {
                food = new InventoryItem(1, null, FoodType.COCONUT);
            }

            game.getCurrentlySelectedPlayer().addInventoryItem(gift);
            game.getCurrentlySelectedPlayer().addInventoryItem(food);
        }

        if (System.currentTimeMillis() - lastScoreTime >= SCORE_COOLDOWN) {
            lastScoreTime = System.currentTimeMillis();
            try {
                game.getCurrentlySelectedPlayer().addScore(10);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }

        game.getCurrentPet().x = 375 - 10 * 16 * Math.sin(angle) * Math.sin(angle) * Math.sin(angle);
        //game.getPet().y = 275-10*(13*Math.cos(angle)-5*Math.cos(2*angle) - 2*Math.cos(3*angle)-Math.cos(4*angle));
        bgRect.x = 370 - 10 * 16 * Math.sin(angle) * Math.sin(angle) * Math.sin(angle);
        bgRect.y = 270 - 10 * (13 * Math.cos(angle) - 5 * Math.cos(2 * angle) - 2 * Math.cos(3 * angle) - Math.cos(4 * angle));

        if (game.getCurrentPet().isMoving && Math.random() > 0.99) game.getCurrentPet().isMoving = false;
        else if (!game.getCurrentPet().isMoving && Math.random() > 0.99) game.getCurrentPet().isMoving = true;

        if (game.getCurrentPet().isMoving) angle += 0.01;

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
        //g2.fill(game.getCurrentPet());

        g2.drawImage(game.getCurrentPet().getSprite(), (int) (game.getCurrentPet().x - game.getCurrentPet().width / 2), (int) (game.getCurrentPet().y - game.getCurrentPet().height), null);

        g2.setColor(Color.black);
        g2.setFont(font);

        // Draw pet's name
        g2.drawString(game.getCurrentPet().getName(),
                this.getWidth() - (int) (0.55 * font.getSize() * (game.getCurrentPet().getName().length())) - 10,
                font.getSize() + 5);

        // Draw health bar
        int barHeight = 30;
        g2.setFont(littleFont);

        g2.setColor(Color.RED);
        g2.fillRect(10, 10, (game.getCurrentPet().getHealth() * 3), barHeight);
        g2.setColor(Color.BLACK);
        g2.drawRect(10, 10, game.getCurrentPet().max_health * 3, barHeight);
        g2.drawString("Health", 2 * 10, 3 * 10 + 2);
        g2.drawImage(health, game.getCurrentPet().max_health * 3 + 15, 10, null);


        // Draw happiness bar
        g2.setColor(Color.ORANGE);
        g2.fillRect(10, (barHeight + 10) + 10, (game.getCurrentPet().getHappiness() * 3), barHeight);
        g2.setColor(Color.BLACK);
        g2.drawRect(10, (barHeight + 10) + 10, game.getCurrentPet().max_happiness * 3, barHeight);
        g2.drawString("Happiness", 2 * 10, 7 * 10 + 2);
        g2.drawImage(happiness, game.getCurrentPet().max_happiness * 3 + 15, (barHeight + 10) + 10, null);

        // Draw hunger bar
        g2.setColor(Color.GREEN);
        g2.fillRect(10, 2 * (barHeight + 10) + 10, (game.getCurrentPet().getFullness() * 3), barHeight);
        g2.setColor(Color.BLACK);
        g2.drawRect(10, 2 * (barHeight + 10) + 10, game.getCurrentPet().max_fullness * 3, barHeight);
        g2.drawString("Hunger", 2 * 10, 11 * 10 + 2);
        g2.drawImage(hunger, game.getCurrentPet().max_fullness * 3 + 15, 2 * (barHeight + 10) + 10, null);

        // Draw sleep bar
        g2.setColor(Color.BLUE);
        g2.fillRect(10, 3 * (barHeight + 10) + 10, (game.getCurrentPet().getSleep() * 3), barHeight);
        g2.setColor(Color.BLACK);
        g2.drawRect(10, 3 * (barHeight + 10) + 10, game.getCurrentPet().max_sleep * 3, barHeight);
        g2.drawString("Sleep", 2 * 10, 15 * 10 + 2);
        g2.drawImage(sleep, game.getCurrentPet().max_sleep * 3 + 15, 3 * (barHeight + 10) + 10, null);

        g2.drawString("Score: " + game.getCurrentlySelectedPlayer().getScore(), 10, this.getHeight() - 40);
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
            if (game.isAudioEnabled()) {
                try {
                    game.startMenuMusic();
                } catch (UnsupportedAudioFileException | LineUnavailableException | IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }

    @Override
    public void keyDown(GameKeyManager manager, GameKeys key) {

    }
}
