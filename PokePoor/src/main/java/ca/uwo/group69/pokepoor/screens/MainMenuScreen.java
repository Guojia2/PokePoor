package ca.uwo.group69.pokepoor.screens;

import ca.uwo.group69.pokepoor.PokePoor;

import javax.swing.*;
import java.awt.*;

public class MainMenuScreen extends BaseScreen {

    public MainMenuScreen(PokePoor game) {
        super(game);
        setLayout(new BoxLayout(this.getPanel(), BoxLayout.PAGE_AXIS));

        // Title
        JLabel titleLabel = new JLabel("PokePoor - das geileste Spiel in der ganze Welt!");
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));
        add(titleLabel);



        // TODO make start button change screen
        JButton startButton = new JButton("Spiel starten");
        startButton.setSize(120, 30);
        startButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(startButton);

        // Example button
        startButton.addActionListener(e -> {
            dispose();
            game.setScreen(new GameScreen(game));
        });
    }

    @Override
    protected void draw(Graphics2D g2) {

    }

    @Override
    public void update() {

    }

    @Override
    public void updateSmooth(double delta) {

    }
}

