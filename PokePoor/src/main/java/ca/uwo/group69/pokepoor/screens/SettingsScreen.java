package ca.uwo.group69.pokepoor.screens;

import ca.uwo.group69.pokepoor.PokePoor;
import ca.uwo.group69.pokepoor.data.GameData;
import ca.uwo.group69.pokepoor.data.SaveData;
import ca.uwo.group69.pokepoor.data.enums.GameModes;
import ca.uwo.group69.pokepoor.io.GameKeyManager;
import ca.uwo.group69.pokepoor.io.GameKeys;
import ca.uwo.group69.pokepoor.users.Player;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class SettingsScreen extends BaseScreen {
    private final MainMenuScreen menuScreen;
    private final ArrayList<JButton> buttons;
    private int selectedButton;
    private final JPanel cardPanel;
    private String currentCard = "main";

    public SettingsScreen(PokePoor game, MainMenuScreen menuScreen) {
        super(game);
        this.menuScreen = menuScreen;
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
        cardPanel.add(createDisplayPanel(), "display");
        cardPanel.add(createAudioPanel(), "audio");
        cardPanel.add(createCreditsPanel(), "credits");
        cardPanel.add(createManageSavesPanel(), "saves");

        // Add cardPanel to your SettingsScreen.
        add(cardPanel, BorderLayout.CENTER);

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

        // Create buttons with fixed height but allow horizontal expansion
        Dimension buttonDimension = new Dimension(300, 64);
        Dimension maxDimension = new Dimension(Integer.MAX_VALUE, 64);

        JButton displayButton = UIFactory.createButton("Display", buttonDimension, maxDimension);
        displayButton.addActionListener(e -> {
            showSettingPanel("display");
        });
        buttons.add(displayButton);

        JButton audioButton = UIFactory.createButton("Audio", buttonDimension, maxDimension);
        audioButton.addActionListener(e -> {
            showSettingPanel("audio");
        });
        buttons.add(audioButton);
        JButton savesButton = UIFactory.createButton("Manage Saves", buttonDimension, maxDimension);
        savesButton.addActionListener(e -> {
            showSettingPanel("saves");
        });
        buttons.add(savesButton);

        JButton parentButton = UIFactory.createButton("Parental Controls", buttonDimension, maxDimension);
        parentButton.addActionListener(e -> {
            game.setScreen(new ParentScreen(game, this));
        });
        buttons.add(parentButton);

        JButton creditsButton = UIFactory.createButton("Credits", buttonDimension, maxDimension);
        creditsButton.addActionListener(e -> {
            showSettingPanel("credits");
        });
        buttons.add(creditsButton);

        JButton returnButton = UIFactory.createButton("Return", buttonDimension, maxDimension);
        returnButton.addActionListener(e -> {
            dispose();
            game.setScreen(menuScreen);
        });
        buttons.add(returnButton);


        JPanel buttonPanel = UIFactory.createButtonPanel(buttons, 20);
        cardPanel.add(buttonPanel, "main");
        return buttonPanel;
    }

    private JPanel createDisplayPanel() {
        // Define desired sizes.
        Dimension buttonSize = new Dimension(256, 64);  // for Apply and Cancel
        Dimension exitButtonDimension = new Dimension(300, 64); // for Return

        // Main panel with BorderLayout and overall padding.
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Top: Display label with bottom padding.
        JLabel displayLabel = new JLabel("Display", SwingConstants.CENTER);
        displayLabel.setFont(new Font("Arial", Font.BOLD, 32));
        displayLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        panel.add(displayLabel, BorderLayout.PAGE_START);

        // Center row: use BoxLayout to prevent components from expanding vertically.
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.X_AXIS));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));

        // Left: Use JSpinner components for width and height input.
        JPanel dimensionPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        int currentWidth = game.getFrame().getWidth();
        int currentHeight = game.getFrame().getHeight();
        // Create models with a minimum value (e.g., 100), a maximum (e.g., 5000), and a step size.
        SpinnerNumberModel widthModel = new SpinnerNumberModel(currentWidth, 100, 5000, 1);
        SpinnerNumberModel heightModel = new SpinnerNumberModel(currentHeight, 100, 5000, 1);
        JSpinner widthSpinner = new JSpinner(widthModel);
        JSpinner heightSpinner = new JSpinner(heightModel);

        // Add labels and spinners.
        dimensionPanel.add(new JLabel("Width:"));
        dimensionPanel.add(widthSpinner);
        dimensionPanel.add(new JLabel("Height:"));
        dimensionPanel.add(heightSpinner);
        dimensionPanel.setPreferredSize(new Dimension(300, 64));
        dimensionPanel.setMaximumSize(new Dimension(300, 64));
        centerPanel.add(dimensionPanel);

        // Add space between the dimension inputs and the buttons.
        centerPanel.add(Box.createHorizontalStrut(20));

        // Right: Panel for the two buttons.
        JPanel buttonsPanel = new JPanel();
        buttonsPanel.setLayout(new BoxLayout(buttonsPanel, BoxLayout.X_AXIS));
        buttonsPanel.setPreferredSize(new Dimension(300, 64));
        buttonsPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 64));

        JButton applyButton = UIFactory.createButton("Apply", buttonSize, buttonSize);
        applyButton.setFocusable(false);
        applyButton.addActionListener(e -> {
            int w = (Integer) widthSpinner.getValue();
            int h = (Integer) heightSpinner.getValue();
            game.resize(w, h);
            System.out.println("Display setting applied: " + w + "x" + h);
        });
        buttonsPanel.add(applyButton);

        // Add space between the two buttons.
        buttonsPanel.add(Box.createHorizontalStrut(20));

        JButton cancelButton = UIFactory.createButton("Cancel", buttonSize, buttonSize);
        cancelButton.setFocusable(false);
        cancelButton.addActionListener(e -> {
            // Reset spinner values to the current frame dimensions.
            int currentW = game.getFrame().getWidth();
            int currentH = game.getFrame().getHeight();
            widthSpinner.setValue(currentW);
            heightSpinner.setValue(currentH);
            System.out.println("Display setting cancelled. Reverted to: " + currentW + "x" + currentH);
        });
        buttonsPanel.add(cancelButton);

        centerPanel.add(buttonsPanel);
        panel.add(centerPanel, BorderLayout.CENTER);

        // Bottom: Return button.
        JButton returnButton = UIFactory.createButton("Return", exitButtonDimension, exitButtonDimension);
        returnButton.addActionListener(e -> {
            panel.setOpaque(false);
            panel.setVisible(false);
        });
        panel.add(returnButton, BorderLayout.PAGE_END);

        return panel;
    }

    private JPanel createAudioPanel() {
        // Define desired sizes.
        Dimension buttonSize = new Dimension(256, 64);  // for Apply and Cancel buttons
        Dimension exitButtonDimension = new Dimension(300, 64); // for Return button

        // Main panel with BorderLayout and overall padding.
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Top: Audio label with bottom padding.
        JLabel audioLabel = new JLabel("Audio", SwingConstants.CENTER);
        audioLabel.setFont(new Font("Arial", Font.BOLD, 32));
        audioLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        panel.add(audioLabel, BorderLayout.PAGE_START);

        // Center row: use BoxLayout to prevent components from expanding vertically.
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.X_AXIS));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));

        // Left: Panel for audio controls (enable/disable and volume).
        JPanel audioSettingsPanel = new JPanel();
        audioSettingsPanel.setLayout(new BoxLayout(audioSettingsPanel, BoxLayout.PAGE_AXIS));

        // Checkbox to enable/disable audio.
        JCheckBox enableAudioCheckBox = new JCheckBox("Enable Audio");
        // Assume game.isAudioEnabled() returns the current state.
        enableAudioCheckBox.setSelected(game.isAudioEnabled());
        enableAudioCheckBox.setAlignmentX(Component.CENTER_ALIGNMENT);
        audioSettingsPanel.add(enableAudioCheckBox);

        // Add some vertical space.
        audioSettingsPanel.add(Box.createVerticalStrut(20));

        // Label for the volume slider.
        JLabel volumeLabel = new JLabel("Volume", SwingConstants.CENTER);
        volumeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        audioSettingsPanel.add(volumeLabel);

        // Volume slider from 0 to 100.
        JSlider volumeSlider = new JSlider(0, 100, game.getVolume()); // Assume game.getVolume() returns an int [0-100].
        volumeSlider.setMajorTickSpacing(25);
        volumeSlider.setMinorTickSpacing(5);
        volumeSlider.setPaintTicks(true);
        volumeSlider.setPaintLabels(true);
        volumeSlider.setAlignmentX(Component.CENTER_ALIGNMENT);
        audioSettingsPanel.add(volumeSlider);

        // Set a preferred size to ensure consistent layout.
        audioSettingsPanel.setPreferredSize(new Dimension(300, 128));
        audioSettingsPanel.setMaximumSize(new Dimension(300, 128));
        centerPanel.add(audioSettingsPanel);

        // Add space between audio controls and the buttons.
        centerPanel.add(Box.createHorizontalStrut(20));

        // Right: Panel for the Apply and Cancel buttons.
        JPanel buttonsPanel = new JPanel();
        buttonsPanel.setLayout(new BoxLayout(buttonsPanel, BoxLayout.Y_AXIS));
        buttonsPanel.setPreferredSize(new Dimension(300, 128));
        buttonsPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 128));

        JButton applyButton = UIFactory.createButton("Apply", buttonSize, buttonSize);
        applyButton.setFocusable(false);
        applyButton.addActionListener(e -> {
            boolean enabled = enableAudioCheckBox.isSelected();
            int volume = volumeSlider.getValue();
            // Update the game audio settings.
            game.setAudioEnabled(enabled);
            game.setVolume(volume);
            System.out.println("Audio settings applied: Enabled=" + enabled + ", Volume=" + volume);
        });
        buttonsPanel.add(applyButton);

        // Add vertical spacing between buttons.
        buttonsPanel.add(Box.createVerticalStrut(20));

        JButton cancelButton = UIFactory.createButton("Cancel", buttonSize, buttonSize);
        cancelButton.setFocusable(false);

        cancelButton.addActionListener(e -> {
            // Revert the controls to the current game settings.
            enableAudioCheckBox.setSelected(game.isAudioEnabled());
            volumeSlider.setValue(game.getVolume());
            System.out.println("Audio settings cancelled. Reverted to: Enabled="
                    + game.isAudioEnabled() + ", Volume=" + game.getVolume());
        });
        buttonsPanel.add(cancelButton);

        centerPanel.add(buttonsPanel);
        panel.add(centerPanel, BorderLayout.CENTER);

        // Bottom: Return button.
        JButton returnButton = UIFactory.createButton("Return", exitButtonDimension, exitButtonDimension);
        returnButton.addActionListener(e -> {
            panel.setOpaque(false);
            panel.setVisible(false);
        });
        panel.add(returnButton, BorderLayout.PAGE_END);

        return panel;
    }

    private JPanel createCreditsPanel() {
        // Define desired size for the Return button.
        Dimension exitButtonDimension = new Dimension(300, 64); // for Return

        // Main panel with BorderLayout and overall padding.
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Top: Credits label with bottom padding.
        JLabel creditsLabel = new JLabel("Credits", SwingConstants.CENTER);
        creditsLabel.setFont(new Font("Arial", Font.BOLD, 32));
        creditsLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        panel.add(creditsLabel, BorderLayout.PAGE_START);

        // Center: Panel with vertical list of names.
        JPanel namesPanel = new JPanel();
        namesPanel.setLayout(new BoxLayout(namesPanel, BoxLayout.Y_AXIS));
        namesPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // List of credit names.
        String[] names = {
                "Michael Quick",
                "Josh Muszka",
                "Minh Nguyen",
                "Eunsung Kim",
                "Guojia La"
        };

        for (String name : names) {
            JLabel nameLabel = new JLabel(name, SwingConstants.CENTER);
            nameLabel.setFont(new Font("Arial", Font.PLAIN, 24));
            nameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            namesPanel.add(nameLabel);
            namesPanel.add(Box.createVerticalStrut(10));  // Add spacing between names.
        }
        panel.add(namesPanel, BorderLayout.CENTER);

        // Bottom: Return button.
        JButton returnButton = UIFactory.createButton("Return", exitButtonDimension, exitButtonDimension);
        returnButton.addActionListener(e -> {
            panel.setOpaque(false);
            panel.setVisible(false);
        });
        panel.add(returnButton, BorderLayout.PAGE_END);

        return panel;
    }

    // In your SettingsScreen class, add this method:
    private JPanel createManageSavesPanel() {
        // Main panel with BorderLayout
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Title at the top
        JLabel title = new JLabel("Manage Saves", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 32));
        title.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        panel.add(title, BorderLayout.PAGE_START);

        // For demonstration, simulate three save slots.
        // In a real application, these would come from your save manager.
        SaveData[] saves = new SaveData[3];
        // For example, first two slots have data and the third is empty.
        saves[0] = new SaveData(new Player("Alice"), new GameData("Game1", GameModes.SINGLEPLAYER, System.currentTimeMillis()));
        saves[1] = new SaveData(new Player("Bob"), new GameData("Game2", GameModes.SINGLEPLAYER, System.currentTimeMillis()));
        saves[2] = null; // empty slot

        // Panel to hold the three slots side by side.
        JPanel slotsPanel = new JPanel(new GridLayout(1, 3, 10, 10));
        for (int i = 0; i < 3; i++) {
            slotsPanel.add(createSaveSlotPanel(i, saves));
        }
        panel.add(slotsPanel, BorderLayout.CENTER);

        // Bottom: Return button to go back to the main settings card.
        Dimension returnButtonDim = new Dimension(300, 64);
        JButton returnButton = UIFactory.createButton("Return", returnButtonDim, returnButtonDim);
        returnButton.addActionListener(e -> {
            showSettingPanel("main");
        });
        JPanel bottomPanel = new JPanel();
        bottomPanel.add(returnButton);
        panel.add(bottomPanel, BorderLayout.PAGE_END);

        return panel;
    }

    // Helper method to create an individual save slot panel.
    private JPanel createSaveSlotPanel(int slot, SaveData[] saves) {
        JPanel slotPanel = new JPanel();
        slotPanel.setLayout(new BoxLayout(slotPanel, BoxLayout.PAGE_AXIS));
        slotPanel.setBorder(BorderFactory.createTitledBorder("Slot " + (slot + 1)));

        // Display save information or indicate an empty slot.
        if (saves[slot] == null) {
            JLabel emptyLabel = new JLabel("Empty Slot");
            emptyLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            slotPanel.add(emptyLabel);
        } else {
            // For demonstration we use GameData's toString; in your application you might show more details.
            JLabel infoLabel = new JLabel(saves[slot].toString());
            infoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            slotPanel.add(infoLabel);
        }

        // Add some vertical space before the delete button.
        slotPanel.add(Box.createVerticalStrut(10));

        // Delete button to clear this save slot.
        Dimension buttonSize = new Dimension(120, 32);
        JButton deleteButton = UIFactory.createButton("Delete", buttonSize, buttonSize);
        deleteButton.setFocusable(false);
        deleteButton.addActionListener(e -> {
            int confirmed = JOptionPane.showConfirmDialog(null,
                    "Are you sure you want to delete this save?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
            if (confirmed == JOptionPane.YES_OPTION) {
                saves[slot] = null;
                // Update the slot panel UI
                slotPanel.removeAll();
                slotPanel.setBorder(BorderFactory.createTitledBorder("Slot " + (slot + 1)));
                JLabel emptyLabel = new JLabel("Empty Slot");
                emptyLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
                slotPanel.add(emptyLabel);
                slotPanel.add(Box.createVerticalStrut(10));
                slotPanel.add(deleteButton);
                slotPanel.revalidate();
                slotPanel.repaint();
                System.out.println("Save slot " + (slot + 1) + " deleted.");
            }
        });
        slotPanel.add(deleteButton);

        return slotPanel;
    }

    private void showSettingPanel(String panelName) {
        CardLayout cl = (CardLayout) cardPanel.getLayout();
        cl.show(cardPanel, panelName);
        currentCard = panelName;
    }

    // Updates the visual focus on the currently selected button.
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
                if (!currentCard.equals("main")) {
                    showSettingPanel("main");
                } else {
                    dispose();
                    game.setScreen(menuScreen);
                }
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
