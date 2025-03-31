package ca.uwo.group69.pokepoor.screens;

import ca.uwo.group69.pokepoor.PokePoor;
import ca.uwo.group69.pokepoor.io.GameKeyManager;
import ca.uwo.group69.pokepoor.io.GameKeys;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class ParentScreen extends BaseScreen {
    private final ArrayList<JButton> buttons;
    private int selectedButton = 0;
    private final SettingsScreen settingsScreen;
    private final JPanel cardPanel;
    private String currentCard = "main";

    public ParentScreen(PokePoor game, SettingsScreen settingsScreen) {
        super(game);
        this.settingsScreen = settingsScreen;
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        cardPanel = new JPanel(new CardLayout());

        buttons = new ArrayList<>();
        selectedButton = 0;

        // Global padding around the entire screen so components don't touch the window edges
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setLayout(new BorderLayout(16, 32));

        //Text panel for title
        JPanel textPanel = createTextPanel();

        // Buttons panel
        JPanel buttonPanel = createButtonPanel();

        // Add sub-panels as additional cards.

        // Add cardPanel to your SettingsScreen.
        add(cardPanel, BorderLayout.CENTER);

    }

    private JPanel createTextPanel() {
        JPanel textPanel = new JPanel();
        // Use box layout for the text panel
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.PAGE_AXIS));

        JLabel title = new JLabel("Parent Controls");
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

        // Create buttons with fixed height but allow horizontal expansion
        Dimension buttonDimension = new Dimension(300, 64);
        Dimension maxDimension = new Dimension(Integer.MAX_VALUE, 64);

        JButton reviveButton = UIFactory.createButton("Revive a pet", buttonDimension, maxDimension);
        buttons.add(reviveButton);

        JButton statsButton = UIFactory.createButton("View Playtime Statistics", buttonDimension, maxDimension);
        buttons.add(statsButton);

        JButton limitButton = UIFactory.createButton("Set Time Limits", buttonDimension, maxDimension);
        buttons.add(limitButton);

        JButton returnButton = UIFactory.createButton("Return", buttonDimension, maxDimension);
        returnButton.addActionListener(e -> {
            dispose();
            game.setScreen(settingsScreen);
        });
        buttons.add(returnButton);


        JPanel buttonPanel = UIFactory.createButtonPanel(buttons, 20);
        cardPanel.add(buttonPanel, "main");
        return buttonPanel;
    }

    @Override
    protected void draw(Graphics2D g2) {

    }

    @Override
    public void update(double delta) {

    }

    private void updateButtonFocus() {
        for (int i = 0; i < buttons.size(); i++) {
            JButton button = buttons.get(i);
            // Ensure rollover is enabled.
            button.setRolloverEnabled(true);
            // Simulate mouse rollover for the selected button.
            button.getModel().setRollover(i == selectedButton);
        }
    }

    @Override
    public void keyUp(GameKeyManager manager, GameKeys key) {
        // Enter should be done on keyUp to avoid misclicks
        switch (key) {
            case ENTER:
                buttons.get(selectedButton).doClick();
                break;
            case ESC:
                dispose();
                game.setScreen(settingsScreen);
                break;
        }
    }

    @Override
    public void keyDown(GameKeyManager manager, GameKeys key) {
        switch (key) {
            case UP:
                selectedButton = (selectedButton - 1 + buttons.size()) % buttons.size();
                updateButtonFocus();
                break;
            case DOWN:
                selectedButton = (selectedButton + 1) % buttons.size();
                updateButtonFocus();
                break;
            default:
                break;
        }
    }
}
