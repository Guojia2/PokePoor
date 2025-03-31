/**
 * Main class for project. Creates a new JFrame window and threads for use in the project
 *
 * @author Michael Quick, Josh Muszka
 * @version V1.0
 */

package ca.uwo.group69.pokepoor;

import ca.uwo.group69.pokepoor.data.users.Parent;
import ca.uwo.group69.pokepoor.io.GameKeyManager;
import ca.uwo.group69.pokepoor.screens.BaseScreen;
import ca.uwo.group69.pokepoor.screens.GameScreen;
import ca.uwo.group69.pokepoor.screens.MainMenuScreen;
import ca.uwo.group69.pokepoor.screens.VetScreen;
import ca.uwo.group69.pokepoor.data.users.Pet;
import ca.uwo.group69.pokepoor.data.users.Player;
import ca.uwo.group69.pokepoor.data.enums.pet.Type;
import ca.uwo.group69.pokepoor.utils.JsonSerializer;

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

    private String saveFileLocation = "src/main/saves/jsonTestWrite.json";

    // Volatile for thread safety
    private volatile boolean running = false;

    private BaseScreen currentScreen;
    private BaseScreen lastScreen;
    private boolean audioEnabled;

    // Parent class for parental controls
    private Parent parent;

    // Field for currently selected player
    private Player currentlySelectedPlayer;

    // Field for currently selected pet
    private Pet currentPet;

    public static void main(String[] args) throws IOException {
        // Start the game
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

        audioEnabled = true;

        inputManager = new GameKeyManager();
        currentScreen = null;
        this.setScreen(new MainMenuScreen(this));
        frame.setLocationRelativeTo(null); // center window

        frame.addKeyListener(inputManager);
        frame.setFocusable(true);

        // Point the parent to the player object
        parent = JsonSerializer.readFromJson(saveFileLocation);

        // If the deserialization returns null, make a new parent object!
        // TODO: Actually make this password not hardcoded
        if (parent == null) {
            parent = new Parent("verysecurepassword");
        }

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

                // If the correct amount of time has passed, update the screen and stats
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
            if (audioEnabled) {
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
            }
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
     * @author Michael Quick
     */
    public void startMenuMusic() throws UnsupportedAudioFileException, IOException, LineUnavailableException {

        // Stop the background music
        clip.stop();
        fileName = "title.wav"; // Change the file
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

    public void resize(int width, int height) {
        frame.setSize(width, height);
        frame.validate(); // Ensures the layout is updated
        frame.repaint();  // Repaints the frame with the new size
    }

    public boolean isAudioEnabled() {
        return audioEnabled;
    }

    public void setAudioEnabled(boolean enabled) {
        audioEnabled = enabled;
        if (!enabled && clip != null && clip.isRunning()) {
            clip.stop();
        } else if (enabled && clip != null && !clip.isRunning()) {
            clip.loop(Clip.LOOP_CONTINUOUSLY);
        }
    }

    public void setVolume(int volume) {
        if (clip != null) {
            FloatControl control = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);
            // Avoid log10(0) issues. When volume is 0, set the control to its minimum.
            if (volume <= 0) {
                control.setValue(control.getMinimum());
            } else {
                // Map the slider value (0-100) to decibels.
                // When volume is 100, we want 0 dB gain (i.e. full volume).
                float dB = (float) (20 * Math.log10(volume / 100.0));
                control.setValue(dB);
            }
        }
    }

    public int getVolume() {
        if (clip != null) {
            FloatControl control = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);
            // Convert the current dB value back into a percentage.
            // If the control is at its minimum, we interpret that as 0.
            double linearVolume = Math.pow(10, control.getValue() / 20.0);
            return (int) (linearVolume * 100);
        }
        return 0;
    }

    /**
     * Get the parent object
     * @return parent object
     */
    public Parent getParent() {
        return parent;
    }

    /**
     * Get the currently selected player
     * @return currently selected player
     */
    public Player getCurrentlySelectedPlayer() {
        return currentlySelectedPlayer;
    }

    /**
     * Set the currently selected player
     */
    public void setCurrentlySelectedPlayer(Player playerRef) {
        this.currentlySelectedPlayer = playerRef;
    }

    /**
     * Get the current pet
     */
    public Pet getCurrentPet() {
        currentPet = currentlySelectedPlayer.getPet();
        return currentPet;
    }

    /**
     * Set the current pet
     */
    public void setCurrentPet(Type petType) {
        currentlySelectedPlayer.addPet(petType);
    }
}