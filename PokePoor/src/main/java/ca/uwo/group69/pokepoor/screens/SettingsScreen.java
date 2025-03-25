package ca.uwo.group69.pokepoor.screens;

import ca.uwo.group69.pokepoor.PokePoor;
import ca.uwo.group69.pokepoor.io.GameKeyManager;
import ca.uwo.group69.pokepoor.io.GameKeys;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class SettingsScreen extends BaseScreen {
    private final MainMenuScreen menuScreen;
    private final JPanel displayPanel;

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

        displayPanel = createDisplayPanel();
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
        ArrayList<JButton> buttons = new ArrayList<>();

        // Create buttons with fixed height but allow horizontal expansion
        Dimension buttonDimension = new Dimension(300, 64);
        Dimension maxDimension = new Dimension(Integer.MAX_VALUE, 64);

        JButton displayButton = UIFactory.createButton("Display", buttonDimension, maxDimension);
        displayButton.addActionListener(e -> {
            showSettingPanel(displayPanel);
        });
        buttons.add(displayButton);

        JButton audioButton = UIFactory.createButton("Audio", buttonDimension, maxDimension);
        buttons.add(audioButton);
        JButton savesButton = UIFactory.createButton("Manage Saves", buttonDimension, maxDimension);
        buttons.add(savesButton);

        JButton creditsButton = UIFactory.createButton("Credits", buttonDimension, maxDimension);
        buttons.add(creditsButton);

        JButton returnButton = UIFactory.createButton("Return", buttonDimension, maxDimension);
        returnButton.addActionListener(e -> {
            dispose();
            game.setScreen(menuScreen);
        });
        buttons.add(returnButton);


        JPanel buttonPanel = UIFactory.createButtonPanel(buttons, 20);
        add(buttonPanel, BorderLayout.CENTER);
        return buttonPanel;
    }

    private JPanel createDisplayPanel() {
        JPanel panel = new JPanel();

        panel.add(new Label("Display"));

        return panel;
    }

    private void showSettingPanel(JPanel settingPanel) {
        settingPanel.setOpaque(true);
        getRootPane().setGlassPane(settingPanel);
        settingPanel.setVisible(true);
    }

    @Override
    public void keyUp(GameKeyManager manager, GameKeys key) {

    }

    @Override
    public void keyDown(GameKeyManager manager, GameKeys key) {

    }
}
