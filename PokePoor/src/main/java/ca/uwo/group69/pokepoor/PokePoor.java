/**
 * Main class for project. Creates a new JFrame window and threads for use in the project
 *
 * @author Michael Quick, Josh Muszka
 * @version V1.0
 */

package ca.uwo.group69.pokepoor;

import ca.uwo.group69.pokepoor.io.GameKeyManager;
import ca.uwo.group69.pokepoor.screens.BaseScreen;
import ca.uwo.group69.pokepoor.screens.MainMenuScreen;
import ca.uwo.group69.pokepoor.users.Pet;
import ca.uwo.group69.pokepoor.users.Player;

import javax.imageio.ImageIO;
import javax.sound.sampled.*;
import javax.swing.*;
import java.awt.event.WindowEvent;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

public class PokePoor {
    private static final int FPS = 60;
    private final JFrame frame;

    private final GameKeyManager inputManager;

    // Threads for game play
    private Thread logicThread, audioThread;
    private Clip clip;
    String fileName;

    private static Pet pet;

    // Volatile for thread safety
    private volatile boolean running = false;

    private BaseScreen currentScreen;
    private BaseScreen lastScreen;

    public static void main(String[] args) throws IOException {
        // Start the game

        pet = new Pet(null, "CHARMANDER", ImageIO.read(new File("./src/main/java/ca/uwo/group69/pokepoor/res/charmander.png")));

        SwingUtilities.invokeLater(() -> {
            PokePoor game = new PokePoor();
            game.start();
        });
    }

    /**
     * Constructor for the game
     */
    public PokePoor() {
        frame = new JFrame("PokePoor V1.0");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600);
        frame.setLayout(null);
        frame.setVisible(true);

        inputManager = new GameKeyManager();
        currentScreen = null;
        this.setScreen(new MainMenuScreen(this));
        frame.setLocationRelativeTo(null); // center window

        frame.addKeyListener(inputManager);
        frame.setFocusable(true);
    }


    // TODO Likely we will want to move thread and other management style methods to a separate game manager class

    /**
     * A start method to initialize the game threads
     */
    public void start() {
        running = true;
        final double tickDuration = 1e9 / FPS;
        AtomicReference<Double> delta = new AtomicReference<>(0.0);
        AtomicLong lastTime = new AtomicLong(System.nanoTime());
        AtomicInteger frameCount = new AtomicInteger();
        AtomicLong lastFPSTime = new AtomicLong(System.nanoTime());

        // Logic thread: updates game state and schedules repaints
        logicThread = new Thread(() -> {
            while (running) {
                long now = System.nanoTime();
                delta.updateAndGet(v -> (v + (now - lastTime.get()) / tickDuration));
                lastTime.set(now);

                // If the correct amount of time has passed, update the screen
                if (delta.get() >= 1) {
                    if (currentScreen != null) {
                        currentScreen.update(delta.get());
                    }
                    // Schedule a repaint on the EDT
                    SwingUtilities.invokeLater(() -> {
                        if (currentScreen != null && currentScreen.getPanel() != null) {
                            currentScreen.refresh();
                        }
                    });

                    // Decrement value by 1
                    delta.getAndUpdate(v -> (v - 1));

                    // Increase frame count by 1
                    frameCount.getAndIncrement();
                }

                long elapsedTime = System.nanoTime() - lastFPSTime.get();
                if (elapsedTime >= 1e9) {
                    double fps = frameCount.get() / (elapsedTime / 1e9);
                    System.out.println("FPS: " + fps);
                    frameCount.set(0);
                    lastFPSTime.set(System.nanoTime());
                }

                try {
                    Thread.sleep(1);
                } catch (InterruptedException e) {
                    System.err.println("Error in logic thread while thread was trying to sleep: " + e.getMessage());
                }
            }
        });
        logicThread.start();

        // Audio thread: placeholder for audio processing logic
        audioThread = new Thread(() -> {

            // At the beginning, we start the title screen music
            fileName = "title.wav";
            String filePath = "./src/main/java/ca/uwo/group69/pokepoor/res/" + fileName;

            AudioInputStream audioInputStream = null;
            try {
                audioInputStream = AudioSystem.getAudioInputStream(new File(filePath).getAbsoluteFile());
            } catch (UnsupportedAudioFileException | IOException e) {
                throw new RuntimeException(e);
            }
            try {
                clip = AudioSystem.getClip();
            } catch (LineUnavailableException e) {
                throw new RuntimeException(e);
            }
            try {
                clip.open(audioInputStream);
            } catch (LineUnavailableException | IOException e) {
                throw new RuntimeException(e);
            }
            clip.loop(Clip.LOOP_CONTINUOUSLY);
        });
        audioThread.start();
    }

    /**
     * A stop method to join all threads and stop the game
     */
    public void stop() {
        if (!running) {
            // The game isn't running, nothing to stop
            return;
        }

        running = false;

        // Close the frame
        frame.dispatchEvent(new WindowEvent(frame, WindowEvent.WINDOW_CLOSING));

        try {
            logicThread.join();
            audioThread.join();
        } catch (InterruptedException e) {
            System.err.println("Error stopping the game threads: " + e.getMessage());
        }

    }

    public JFrame getFrame() {
        return frame;
    }

    public void setScreen(BaseScreen screen) {
        lastScreen = currentScreen;
        inputManager.removeListener(lastScreen);

        currentScreen = screen;
        currentScreen.setVisible(true);

        // Make screen listen for input
        inputManager.addListener(currentScreen);

        frame.setContentPane(currentScreen.getPanel());
        frame.revalidate();
        frame.repaint();
    }

    public GameKeyManager getInputManager() {
        return inputManager;
    }

    /**
     * Start the game background music
     *
     * @throws UnsupportedAudioFileException
     * @throws IOException
     * @throws LineUnavailableException
     * @author Josh
     */
    public void startGameMusic() throws UnsupportedAudioFileException, IOException, LineUnavailableException {

        // Stop the background music
        clip.stop();
        fileName = "game.wav"; // Change the file
        String filePath = "./src/main/java/ca/uwo/group69/pokepoor/res/" + fileName;

        // Start new music
        try {
            clip = AudioSystem.getClip();
        } catch (LineUnavailableException e) {
            throw new RuntimeException(e);
        }
        clip.open(AudioSystem.getAudioInputStream(new File(filePath).getAbsoluteFile()));
        clip.loop(Clip.LOOP_CONTINUOUSLY);
    }

    public Pet getPet() {
        return pet;
    }

    public void resize(int width, int height) {
        frame.setSize(width, height);
        frame.validate(); // Ensures the layout is updated
        frame.repaint();  // Repaints the frame with the new size
    }
}

