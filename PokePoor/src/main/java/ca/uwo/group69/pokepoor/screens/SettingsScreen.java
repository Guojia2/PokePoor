package ca.uwo.group69.pokepoor.screens;

import ca.uwo.group69.pokepoor.PokePoor;

import javax.swing.*;
import java.awt.*;

public class SettingsScreen extends BaseScreen {
    private final MainMenuScreen menuScreen;

    public SettingsScreen(PokePoor game, MainMenuScreen menuScreen) {
        super(game);
        this.menuScreen = menuScreen;

        // Global padding around the entire screen so components don't touch the window edges
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setLayout(new BorderLayout(16, 32));

        //Text panel for title
        JPanel textPanel = createTextPanel();

        // Buttons panel
        JPanel buttonPanel = createButtonPanel();
    }

    @Override
    protected void draw(Graphics2D g2) {

    }

    @Override
    public void update(double delta) {

    }

    /**
     * Creates a panel containing fields for the title and authors and adds it to the main content panel
     *
     * @return
     */
    private JPanel createTextPanel() {
        JPanel textPanel = new JPanel();
        // Use box layout for the text panel
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.PAGE_AXIS));

        JLabel title = new JLabel("Settings");
        title.setFont(new Font("Arial", Font.BOLD, 32));
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        // Allow the title to span the entire width, regardless of screen size
        title.setMaximumSize(new Dimension(Integer.MAX_VALUE, 64));
        textPanel.add(title);

        // Add the panel to the screen's main panel
        add(textPanel, BorderLayout.PAGE_START);
        return textPanel;
    }

    private JPanel createButtonPanel() {
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));
        // Add horizontal padding within the button panel
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 40, 10, 40));

        // Create buttons with fixed height but allow horizontal expansion
        Dimension buttonDimension = new Dimension(300, 64);
        buttonPanel.add(Box.createVerticalStrut(20));

        JButton displayButton = createButton("Display", buttonDimension);
        buttonPanel.add(displayButton);
        buttonPanel.add(Box.createVerticalStrut(20));

        JButton audioButton = createButton("Audio", buttonDimension);
        buttonPanel.add(audioButton);
        buttonPanel.add(Box.createVerticalStrut(20));

        JButton savesButton = createButton("Manage Saves", buttonDimension);
        buttonPanel.add(savesButton);
        buttonPanel.add(Box.createVerticalStrut(20));

        JButton creditsButton = createButton("Credits", buttonDimension);
        creditsButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        buttonPanel.add(creditsButton);
        buttonPanel.add(Box.createVerticalStrut(20));

        JButton returnButton = createButton("Return", buttonDimension);
        returnButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        returnButton.addActionListener(e -> {
            dispose();
            game.setScreen(menuScreen);
        });
        buttonPanel.add(returnButton);

        add(buttonPanel, BorderLayout.CENTER);
        return buttonPanel;
    }

    private JButton createButton(String text, Dimension buttonDimension) {
        JButton button = new JButton(text);
        button.setFocusPainted(false);
        button.setContentAreaFilled(false);
        button.setPreferredSize(buttonDimension);
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, buttonDimension.height));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);

        return button;
    }


}
