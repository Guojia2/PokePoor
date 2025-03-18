package ca.uwo.group69.pokepoor.screens;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainMenuScreen extends BaseScreen {

    public MainMenuScreen() {
        super();

        //TODO use a layout manager
        setLayout(null);

        JLabel titleLabel = new JLabel("Welcome to PokePoor!");
        //TODO create util class to align components (Magic numbers are bad)
        titleLabel.setBounds(100, 50, 200, 30);
        add(titleLabel);

        JButton startButton = new JButton("Start Game");
        startButton.setBounds(100, 100, 120, 30);
        add(startButton);

        // Example button
        startButton.addActionListener(e -> System.out.println("Start button clicked!"));
    }

    @Override
    protected void draw(Graphics2D g2) {
    }
}
