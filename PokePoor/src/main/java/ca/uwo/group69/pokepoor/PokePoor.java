/**
 * Main class for project. Creates a new JFrame window and threads for use in the project
 *
 * @author Michael Quick
 * @version V1.0
 */

package ca.uwo.group69.pokepoor;

import ca.uwo.group69.pokepoor.screens.MainMenuScreen;
import ca.uwo.group69.pokepoor.screens.Screen;

import javax.swing.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
//import java.awt.*;

public class PokePoor {
    private final JFrame frame;

    // Threads for game play
    private Thread logicThread, audioThread;
    // Volatile for thread safety
    private volatile boolean running = false;

    private Screen currentScreen;
    private static final int FPS = 60;

    public static void main(String[] args) {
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
        frame.setLayout(null);
        frame.setVisible(true);

        MainMenuScreen ms = new MainMenuScreen(this);
        currentScreen = ms;
        this.setScreen(currentScreen);
        ms.setSize(800, 600);
        frame.setLocationRelativeTo(null); // center window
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
                        currentScreen.updateSmooth(delta.get());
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
            //while (running) {
                // Implement audio processing here
                //try {
                //    Thread.sleep(16);
                //} catch (InterruptedException e) {
                //    System.err.println("Error in audio thread: " + e.getMessage());
                //}
          //  }
        });
        //audioThread.start();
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

    public void setScreen(Screen screen) {
        currentScreen = screen;
        frame.setContentPane(currentScreen.getPanel());
        frame.revalidate();
        frame.repaint();
    }

    /**
     * Method for running the game logic, graphics, etc.
     */
    /*
    @Override
    public void run() {
        Thread.currentThread().setPriority(Thread.MIN_PRIORITY);

        while (running) {
            // Update game logic here
            try {
                // TODO change this (this is only temporary)
                Thread.sleep(16);
            } catch (InterruptedException e) {
                System.err.println("Error while sleeping thread: " + e.getMessage());
            }

            // Repaint the current screen
            if (currentScreen != null && currentScreen.getPanel() != null) {
                SwingUtilities.invokeLater(() -> {
                    currentScreen.getPanel().repaint();
                });
            }
        }
    }*/
}

