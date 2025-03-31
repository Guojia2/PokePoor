package ca.uwo.group69.pokepoor.screens;

import ca.uwo.group69.pokepoor.PokePoor;
import ca.uwo.group69.pokepoor.io.GameKeyManager;
import ca.uwo.group69.pokepoor.io.GameKeys;
import org.w3c.dom.Text;
import javax.swing.*;
import java.awt.*;

public class TutorialScreen extends BaseScreen{
    public TutorialScreen(PokePoor game, MainMenuScreen menuScreen ) {
        super(game);
        setLayout(new BorderLayout()); // Ensure layout is set

        add(createTitlePanel(), BorderLayout.NORTH);
        add(createTextPanel(), BorderLayout.CENTER);
        // Return button at the bottom spanning full width
        Dimension buttonDimension = new Dimension(300, 64);
        Dimension maxDimension = new Dimension(Integer.MAX_VALUE, 64);
        JButton returnButton = UIFactory.createButton("Return", buttonDimension, maxDimension);
        returnButton.addActionListener(e -> {
            dispose();
            game.setScreen(menuScreen);
        });
        add(returnButton, BorderLayout.PAGE_END);

    }

    @Override
    protected void draw(Graphics2D g2) {
    }

    @Override
    public void keyUp(GameKeyManager manager, GameKeys key) {

    }

    /*
     *@author Guojia La
     * @param none
     * @return the panel object to hold the text
     * Creates a panel to hold teh text of the tutotorial
     *
     */

    private JPanel createTitlePanel() {
        JPanel titlePanel = new JPanel();
        JLabel titleLabel = new JLabel("Tutorial");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titlePanel.add(titleLabel);
        return titlePanel;
    }
    private JPanel createTextPanel() {

        String tutorialText = "<html><div style='text-align: center; width: 400px;'>" +
                "Welcome to Pokémon for Poors, or PokéPoor for short!<br>" +
                "Before starting your journey, choose a save slot so you can keep track of multiple adventures.<br>" +
                "You can create, load, and delete save files at any time.<br>" +
                "If your pet gets sick or injured, take them to the vet for healing.<br>" +
                "Spend time playing with your Pokémon to boost their happiness and loyalty.<br>" +
                "You can also increase their happiness by giving them gifts!<br>" +
                "Don't forget to feed your pets with food.<br>" +
                "If your pet gets too hungry for too long, they may perish and become DEAD.<br>" +
                "Parents can go to Settings and select Parental Controls to limit playtime, view playtime statistics, and revive dead pets." +
                "</div></html>";

        JLabel textLabel = new JLabel(tutorialText, SwingConstants.CENTER);
        textLabel.setHorizontalAlignment(SwingConstants.CENTER);

        JScrollPane scrollPane = new JScrollPane(textLabel);
        scrollPane.setPreferredSize(new Dimension(400, 200));

        JPanel panel = new JPanel(new BorderLayout());
        panel.add(scrollPane, BorderLayout.CENTER);
        return panel;
    }
    /*
     * Method to allow the screen to be displayed
     */

    @Override
    public void keyDown(GameKeyManager manager, GameKeys key) {

    }


    @Override
    public void update(double delta) {
    }

}
