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

    // Navigation lists for each card
    private final ArrayList<JButton> mainButtons;
    private int selectedMainButton;

    private final ArrayList<JButton> displayButtons;
    private int selectedDisplayButton;

    private final ArrayList<JButton> audioButtons;
    private int selectedAudioButton;

    private final ArrayList<JButton> creditsButtons;
    private int selectedCreditsButton;

    private final ArrayList<JButton> savesButtons;
    private int selectedSavesButton;

    private final JPanel cardPanel;
    private String currentCard = "main";

    public SettingsScreen(PokePoor game, MainMenuScreen menuScreen) {
        super(game);
        this.menuScreen = menuScreen;
        cardPanel  = new JPanel(new CardLayout());

        // Initialize the button lists and indices
        mainButtons = new ArrayList<>();
        selectedMainButton = 0;

        displayButtons = new ArrayList<>();
        selectedDisplayButton = 0;

        audioButtons = new ArrayList<>();
        selectedAudioButton = 0;

        creditsButtons = new ArrayList<>();
        selectedCreditsButton = 0;

        savesButtons = new ArrayList<>();
        selectedSavesButton = 0;

        // Global padding and layout
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setLayout(new BorderLayout(16, 32));

        // Top: Title panel (consistent styling)
        JPanel textPanel = createTextPanel();

        // Main settings panel with buttons
        JPanel buttonPanel = createButtonPanel();

        // Create sub-panels
        JPanel displayPanel = createDisplayPanel();
        JPanel audioPanel = createAudioPanel();
        JPanel creditsPanel = createCreditsPanel();
        JPanel manageSavesPanel = createManageSavesPanel();

        // Add cards to the card panel
        cardPanel.add(buttonPanel, "main");
        cardPanel.add(displayPanel, "display");
        cardPanel.add(audioPanel, "audio");
        cardPanel.add(creditsPanel, "credits");
        cardPanel.add(manageSavesPanel, "saves");

        add(cardPanel, BorderLayout.CENTER);

        // Request focus so that key events are received.
        setFocusable(true);
        requestFocusInWindow();
    }

    // Creates the title panel (used at the top of every screen)
    private JPanel createTextPanel() {
        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.PAGE_AXIS));
        JLabel title = new JLabel("Settings");
        title.setFont(new Font("Arial", Font.BOLD, 32));
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        title.setMaximumSize(new Dimension(Integer.MAX_VALUE, 64));
        textPanel.add(title);
        add(textPanel, BorderLayout.PAGE_START);
        return textPanel;
    }

    // Creates the main button panel with keyboard navigation.
    private JPanel createButtonPanel() {
        Dimension buttonDimension = new Dimension(300, 64);
        Dimension maxDimension = new Dimension(Integer.MAX_VALUE, 64);

        JButton displayButton = UIFactory.createButton("Display", buttonDimension, maxDimension);
        displayButton.addActionListener(e -> {
            showSettingPanel("display");
            selectedDisplayButton = 0;
            updateButtonFocus(displayButtons, selectedDisplayButton);
        });
        mainButtons.add(displayButton);

        JButton audioButton = UIFactory.createButton("Audio", buttonDimension, maxDimension);
        audioButton.addActionListener(e -> {
            showSettingPanel("audio");
            selectedAudioButton = 0;
            updateButtonFocus(audioButtons, selectedAudioButton);
        });
        mainButtons.add(audioButton);

        JButton savesButton = UIFactory.createButton("Manage Saves", buttonDimension, maxDimension);
        savesButton.addActionListener(e -> {
            showSettingPanel("saves");
            selectedSavesButton = 0;
            updateButtonFocus(savesButtons, selectedSavesButton);
        });
        mainButtons.add(savesButton);

        JButton parentButton = UIFactory.createButton("Parental Controls", buttonDimension, maxDimension);
        parentButton.addActionListener(e -> {
            game.setScreen(new ParentScreen(game, this));
        });
        mainButtons.add(parentButton);

        JButton creditsButton = UIFactory.createButton("Credits", buttonDimension, maxDimension);
        creditsButton.addActionListener(e -> {
            showSettingPanel("credits");
            selectedCreditsButton = 0;
            updateButtonFocus(creditsButtons, selectedCreditsButton);
        });
        mainButtons.add(creditsButton);

        JButton returnButton = UIFactory.createButton("Return", buttonDimension, maxDimension);
        returnButton.addActionListener(e -> {
            dispose();
            game.setScreen(menuScreen);
        });
        mainButtons.add(returnButton);

        // Build and return the panel (using your UIFactory method)
        JPanel buttonPanel = UIFactory.createButtonPanel(mainButtons, 20);
        return buttonPanel;
    }

    // Display Panel (with its own navigation list)
    private JPanel createDisplayPanel() {
        displayButtons.clear();
        Dimension buttonSize = new Dimension(256, 64);
        Dimension exitButtonDimension = new Dimension(300, 64);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel displayLabel = new JLabel("Display", SwingConstants.CENTER);
        displayLabel.setFont(new Font("Arial", Font.BOLD, 32));
        displayLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        panel.add(displayLabel, BorderLayout.PAGE_START);

        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.X_AXIS));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));

        // Dimension input
        JPanel dimensionPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        int currentWidth = game.getFrame().getWidth();
        int currentHeight = game.getFrame().getHeight();
        SpinnerNumberModel widthModel = new SpinnerNumberModel(currentWidth, 100, 5000, 1);
        SpinnerNumberModel heightModel = new SpinnerNumberModel(currentHeight, 100, 5000, 1);
        JSpinner widthSpinner = new JSpinner(widthModel);
        widthSpinner.setFocusable(false);
        JSpinner heightSpinner = new JSpinner(heightModel);
        heightSpinner.setFocusable(false);
        dimensionPanel.add(new JLabel("Width:"));
        dimensionPanel.add(widthSpinner);
        dimensionPanel.add(new JLabel("Height:"));
        dimensionPanel.add(heightSpinner);
        dimensionPanel.setPreferredSize(new Dimension(300, 64));
        dimensionPanel.setMaximumSize(new Dimension(300, 64));
        centerPanel.add(dimensionPanel);

        centerPanel.add(Box.createHorizontalStrut(20));

        // Buttons for display settings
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
        displayButtons.add(applyButton);

        buttonsPanel.add(Box.createHorizontalStrut(20));

        JButton cancelButton = UIFactory.createButton("Cancel", buttonSize, buttonSize);
        cancelButton.setFocusable(false);
        cancelButton.addActionListener(e -> {
            int currentW = game.getFrame().getWidth();
            int currentH = game.getFrame().getHeight();
            widthSpinner.setValue(currentW);
            heightSpinner.setValue(currentH);
            System.out.println("Display setting cancelled. Reverted to: " + currentW + "x" + currentH);
        });
        buttonsPanel.add(cancelButton);
        displayButtons.add(cancelButton);

        centerPanel.add(buttonsPanel);
        panel.add(centerPanel, BorderLayout.CENTER);

        // Return button
        JButton returnButton = UIFactory.createButton("Return", exitButtonDimension, exitButtonDimension);
        returnButton.addActionListener(e -> {
            showSettingPanel("main");
        });
        panel.add(returnButton, BorderLayout.PAGE_END);
        returnButton.setFocusable(false);
        displayButtons.add(returnButton);

        return panel;
    }

    // Audio Panel with its own navigation
    private JPanel createAudioPanel() {
        audioButtons.clear();
        Dimension buttonSize = new Dimension(256, 64);
        Dimension exitButtonDimension = new Dimension(300, 64);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel audioLabel = new JLabel("Audio", SwingConstants.CENTER);
        audioLabel.setFont(new Font("Arial", Font.BOLD, 32));
        audioLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        panel.add(audioLabel, BorderLayout.PAGE_START);

        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.X_AXIS));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));

        // Audio settings controls
        JPanel audioSettingsPanel = new JPanel();
        audioSettingsPanel.setLayout(new BoxLayout(audioSettingsPanel, BoxLayout.PAGE_AXIS));
        JCheckBox enableAudioCheckBox = new JCheckBox("Enable Audio");
        enableAudioCheckBox.setSelected(game.isAudioEnabled());
        enableAudioCheckBox.setAlignmentX(Component.CENTER_ALIGNMENT);
        enableAudioCheckBox.setFocusable(false);
        audioSettingsPanel.add(enableAudioCheckBox);
        audioSettingsPanel.add(Box.createVerticalStrut(20));
        JLabel volumeLabel = new JLabel("Volume", SwingConstants.CENTER);
        volumeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        audioSettingsPanel.add(volumeLabel);
        JSlider volumeSlider = new JSlider(0, 100, game.getVolume());
        volumeSlider.setMajorTickSpacing(25);
        volumeSlider.setMinorTickSpacing(5);
        volumeSlider.setPaintTicks(true);
        volumeSlider.setPaintLabels(true);
        volumeSlider.setAlignmentX(Component.CENTER_ALIGNMENT);
        volumeLabel.setFocusable(false);
        audioSettingsPanel.add(volumeSlider);
        audioSettingsPanel.setPreferredSize(new Dimension(300, 128));
        audioSettingsPanel.setMaximumSize(new Dimension(300, 128));
        centerPanel.add(audioSettingsPanel);

        centerPanel.add(Box.createHorizontalStrut(20));

        JPanel buttonsPanel = new JPanel();
        buttonsPanel.setLayout(new BoxLayout(buttonsPanel, BoxLayout.Y_AXIS));
        buttonsPanel.setPreferredSize(new Dimension(300, 128));
        buttonsPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 128));

        JButton applyAudioButton = UIFactory.createButton("Apply", buttonSize, buttonSize);
        applyAudioButton.addActionListener(e -> {
            boolean enabled = enableAudioCheckBox.isSelected();
            int volume = volumeSlider.getValue();
            game.setAudioEnabled(enabled);
            game.setVolume(volume);
            System.out.println("Audio settings applied: Enabled=" + enabled + ", Volume=" + volume);
        });
        buttonsPanel.add(applyAudioButton);
        applyAudioButton.setFocusable(false);
        audioButtons.add(applyAudioButton);

        buttonsPanel.add(Box.createVerticalStrut(20));

        JButton cancelAudioButton = UIFactory.createButton("Cancel", buttonSize, buttonSize);
        cancelAudioButton.addActionListener(e -> {
            enableAudioCheckBox.setSelected(game.isAudioEnabled());
            volumeSlider.setValue(game.getVolume());
            System.out.println("Audio settings cancelled. Reverted.");
        });
        buttonsPanel.add(cancelAudioButton);
        cancelAudioButton.setFocusable(false);
        audioButtons.add(cancelAudioButton);

        centerPanel.add(buttonsPanel);
        panel.add(centerPanel, BorderLayout.CENTER);

        JButton returnAudioButton = UIFactory.createButton("Return", exitButtonDimension, exitButtonDimension);
        returnAudioButton.addActionListener(e -> {
            showSettingPanel("main");
        });
        panel.add(returnAudioButton, BorderLayout.PAGE_END);
        audioButtons.add(returnAudioButton);

        return panel;
    }

    // Credits Panel with its own navigation
    private JPanel createCreditsPanel() {
        creditsButtons.clear();
        Dimension exitButtonDimension = new Dimension(300, 64);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel creditsLabel = new JLabel("Credits", SwingConstants.CENTER);
        creditsLabel.setFont(new Font("Arial", Font.BOLD, 32));
        creditsLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        panel.add(creditsLabel, BorderLayout.PAGE_START);

        JPanel namesPanel = new JPanel();
        namesPanel.setLayout(new BoxLayout(namesPanel, BoxLayout.Y_AXIS));
        namesPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        String[] names = {"Michael Quick", "Josh Muszka", "Minh Nguyen", "Eunsung Kim", "Guojia La"};
        for (String name : names) {
            JLabel nameLabel = new JLabel(name, SwingConstants.CENTER);
            nameLabel.setFont(new Font("Arial", Font.PLAIN, 24));
            nameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            namesPanel.add(nameLabel);
            namesPanel.add(Box.createVerticalStrut(10));
        }
        panel.add(namesPanel, BorderLayout.CENTER);

        JButton returnCreditsButton = UIFactory.createButton("Return", exitButtonDimension, exitButtonDimension);
        returnCreditsButton.addActionListener(e -> {
            showSettingPanel("main");
        });
        panel.add(returnCreditsButton, BorderLayout.PAGE_END);
        returnCreditsButton.setFocusable(false);
        creditsButtons.add(returnCreditsButton);
        return panel;
    }

    // Manage Saves Panel with its own navigation
    private JPanel createManageSavesPanel() {
        Dimension returnButtonDim = new Dimension(300, 64);
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel("Manage Saves", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 32));
        title.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        panel.add(title, BorderLayout.PAGE_START);

        // For demonstration, simulate three save slots.
        SaveData[] saves = new SaveData[3];
        saves[0] = new SaveData(new Player("Alice"), new GameData("Game1", GameModes.SINGLEPLAYER, System.currentTimeMillis()));
        saves[1] = new SaveData(new Player("Bob"), new GameData("Game2", GameModes.SINGLEPLAYER, System.currentTimeMillis()));
        saves[2] = null; // empty slot

        JPanel slotsPanel = new JPanel(new GridLayout(1, 3, 10, 10));
        for (int i = 0; i < 3; i++) {
            slotsPanel.add(createSaveSlotPanel(i, saves));
        }
        panel.add(slotsPanel, BorderLayout.CENTER);

        JButton returnSavesButton = UIFactory.createButton("Return", returnButtonDim, returnButtonDim);
        returnSavesButton.addActionListener(e -> {
            showSettingPanel("main");
        });
        returnSavesButton.setFocusable(false);
        JPanel bottomPanel = new JPanel();
        bottomPanel.add(returnSavesButton);
        panel.add(bottomPanel, BorderLayout.PAGE_END);
        savesButtons.add(returnSavesButton);
        return panel;
    }

    // Helper to create a single save slot panel (unchanged)
    private JPanel createSaveSlotPanel(int slot, SaveData[] saves) {
        JPanel slotPanel = new JPanel();
        slotPanel.setLayout(new BoxLayout(slotPanel, BoxLayout.PAGE_AXIS));
        slotPanel.setBorder(BorderFactory.createTitledBorder("Slot " + (slot + 1)));

        if (saves[slot] == null) {
            JLabel emptyLabel = new JLabel("Empty Slot");
            emptyLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            slotPanel.add(emptyLabel);
        } else {
            JLabel infoLabel = new JLabel(saves[slot].toString());
            infoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            slotPanel.add(infoLabel);
        }

        slotPanel.add(Box.createVerticalStrut(10));
        Dimension buttonSize = new Dimension(120, 32);
        JButton deleteButton = UIFactory.createButton("Delete", buttonSize, buttonSize);
        deleteButton.setFocusable(false);
        deleteButton.addActionListener(e -> {
            int confirmed = JOptionPane.showConfirmDialog(null, "Are you sure you want to delete this save?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
            if (confirmed == JOptionPane.YES_OPTION) {
                saves[slot] = null;
                slotPanel.removeAll();
                slotPanel.setBorder(BorderFactory.createTitledBorder("Slot " + (slot + 1)));
                JLabel emptyLabel = new JLabel("Empty Slot");
                emptyLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
                slotPanel.add(emptyLabel);
                slotPanel.add(Box.createVerticalStrut(10));
                slotPanel.add(deleteButton);
                deleteButton.setFocusable(false);
                slotPanel.revalidate();
                slotPanel.repaint();
                System.out.println("Save slot " + (slot + 1) + " deleted.");
            }
        });
        savesButtons.add(deleteButton);
        slotPanel.add(deleteButton);
        return slotPanel;
    }

    // Method to show the requested card.
    private void showSettingPanel(String panelName) {
        CardLayout cl = (CardLayout) cardPanel.getLayout();
        cl.show(cardPanel, panelName);
        currentCard = panelName;
    }

    @Override
    protected void draw(Graphics2D g2) {

    }

    @Override
    public void update(double delta) {
    
    }

    // Methods to update visual focus (simulate rollover) for each panel.
    private void updateButtonFocus(ArrayList<JButton> buttons, int selectedButton) {
        for (int i = 0; i < buttons.size(); i++) {
            JButton button = buttons.get(i);
            button.getModel().setRollover(i == selectedButton);
        }
    }

    // Key handling for all cards
    @Override
    public void keyUp(GameKeyManager manager, GameKeys key) {
        switch (key) {
            case ENTER:
                if (currentCard.equals("main")) {
                    mainButtons.get(selectedMainButton).doClick();
                } else if (currentCard.equals("display")) {
                    displayButtons.get(selectedDisplayButton).doClick();
                } else if (currentCard.equals("audio")) {
                    audioButtons.get(selectedAudioButton).doClick();
                } else if (currentCard.equals("credits")) {
                    creditsButtons.get(selectedCreditsButton).doClick();
                } else if (currentCard.equals("saves")) {
                    savesButtons.get(selectedSavesButton).doClick();
                }
                break;
            case ESC:
                if (!currentCard.equals("main")) {
                    showSettingPanel("main");
                    selectedMainButton = 0;
                    updateButtonFocus(mainButtons, selectedMainButton);
                } else {
                    dispose();
                    game.setScreen(menuScreen);
                }
                break;
        }
    }

    @Override
    public void keyDown(GameKeyManager manager, GameKeys key) {
        if (currentCard.equals("main")) {
            switch (key) {
                case UP:
                    selectedMainButton = (selectedMainButton - 1 + mainButtons.size()) % mainButtons.size();
                    updateButtonFocus(mainButtons, selectedMainButton);
                    break;
                case DOWN:
                    selectedMainButton = (selectedMainButton + 1) % mainButtons.size();
                    updateButtonFocus(mainButtons, selectedMainButton);
                    break;
                default:
                    break;
            }
        } else if (currentCard.equals("display")) {
            switch (key) {
                case UP:
                    selectedDisplayButton = (selectedDisplayButton - 1 + displayButtons.size()) % displayButtons.size();
                    updateButtonFocus(displayButtons, selectedDisplayButton);
                    break;
                case DOWN:
                    selectedDisplayButton = (selectedDisplayButton + 1) % displayButtons.size();
                    updateButtonFocus(displayButtons, selectedDisplayButton);
                    break;
                default:
                    break;
            }
        } else if (currentCard.equals("audio")) {
            switch (key) {
                case UP:
                    selectedAudioButton = (selectedAudioButton - 1 + audioButtons.size()) % audioButtons.size();
                    updateButtonFocus(audioButtons, selectedAudioButton);
                    break;
                case DOWN:
                    selectedAudioButton = (selectedAudioButton + 1) % audioButtons.size();
                    updateButtonFocus(audioButtons, selectedAudioButton);
                    break;
                default:
                    break;
            }
        } else if (currentCard.equals("credits")) {
            switch (key) {
                case UP:
                    selectedCreditsButton = (selectedCreditsButton - 1 + creditsButtons.size()) % creditsButtons.size();
                    updateButtonFocus(creditsButtons, selectedCreditsButton);
                    break;
                case DOWN:
                    selectedCreditsButton = (selectedCreditsButton + 1) % creditsButtons.size();
                    updateButtonFocus(creditsButtons, selectedCreditsButton);
                    break;
                default:
                    break;
            }
        } else if (currentCard.equals("saves")) {
            switch (key) {
                case UP:
                    selectedSavesButton = (selectedSavesButton - 1 + savesButtons.size()) % savesButtons.size();
                    updateButtonFocus(savesButtons, selectedSavesButton);
                    break;
                case DOWN:
                    selectedSavesButton = (selectedSavesButton + 1) % savesButtons.size();
                    updateButtonFocus(savesButtons, selectedSavesButton);
                    break;
                default:
                    break;
            }
        }
    }
}
