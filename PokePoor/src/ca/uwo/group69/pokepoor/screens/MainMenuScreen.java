package ca.uwo.group69.pokepoor.screens;

import ca.uwo.group69.pokepoor.PokePoor;

import javax.swing.*;
import java.awt.*;

public class MainMenuScreen extends BaseScreen {

    public MainMenuScreen(PokePoor game) {
        super(game);

        //TODO use a layout manager
        setLayout(null);

        JLabel titleLabel = new JLabel("Welcome to PokePoor!");
        //TODO create util class to align components (Magic numbers are bad)
        titleLabel.setBounds(100, 50, 200, 30);
        add(titleLabel);

        JButton startButton = new JButton("Start Game");
        startButton.setBounds((game.getFrame().getWidth() / 2) - 60, 200, 120, 30);
        add(startButton);

        // Example button
        startButton.addActionListener(e -> System.out.println("Start button clicked!"));
    }

    @Override
    protected void draw(Graphics2D g2) {
    }
}
