/**
 * Main class for project. Creates a new JFrame window and threads for use in the project
 *
 * @author Michael Quick
 * @version V1.0
 */

package ca.uwo.group69.pokepoor;

import ca.uwo.group69.pokepoor.screens.BaseScreen;
import ca.uwo.group69.pokepoor.screens.MainMenuScreen;
import ca.uwo.group69.pokepoor.screens.Screen;

import javax.swing.*;
//import java.awt.*;

public class PokePoor implements Runnable {
    private final JFrame frame;

    // Threads for game play
    private Thread logicThread, audioThread;
    private boolean running = false;

    private Screen currentScreen;

    public static void main(String[] args) {
        // Start the game
        SwingUtilities.invokeLater(() -> {
            PokePoor game = new PokePoor();
            game.start();
            game.stop();
        });
    }

    /**
     * Constructor for the game
     */
    public PokePoor() {
        frame = new JFrame("PokePoor V1.0");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 500);
        frame.setLayout(null);
        frame.setVisible(true);
        currentScreen = new MainMenuScreen(this);
        this.setScreen(currentScreen);
    }


    // TODO Likely we will want to move thread and other management style methods to a separate game manager class

    /**
     * A start method to initialize the game threads
     */
    public void start() {
        if (logicThread == null) {
            logicThread = new Thread(this);
            logicThread.start();
        }

        if (audioThread == null) {
            audioThread = new Thread(this);
            audioThread.start();
        }

        running = true;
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
    }

    /**
     * Method for running the game logic, graphics, etc.
     */
    @Override
    public void run() {
        Thread.currentThread().setPriority(Thread.MIN_PRIORITY);

        while (running) {
            // Update game logic here
            try {
                // TODO change this (this is only temporary)
                Thread.sleep(16);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            // Repaint the current screen
            if (currentScreen != null && currentScreen.getPanel() != null) {
                SwingUtilities.invokeLater(() -> {
                    currentScreen.getPanel().repaint();
                });
            }
        }
    }
}