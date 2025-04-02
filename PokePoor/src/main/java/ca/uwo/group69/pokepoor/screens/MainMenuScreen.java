/**
 * @author Michael Quick
 * @version V1.0
 * The main menu of the game
 */
package ca.uwo.group69.pokepoor.screens;

import ca.uwo.group69.pokepoor.PokePoor;
import ca.uwo.group69.pokepoor.io.GameKeyManager;
import ca.uwo.group69.pokepoor.io.GameKeys;
import ca.uwo.group69.pokepoor.utils.JsonSerializer;

import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.util.ArrayList;

public class MainMenuScreen extends BaseScreen {
    private final JPanel buttonPanel;
    private final ArrayList<JButton> buttons;
    private int selectedButton = 0;

    /**
     * Creates a new main menu screen
     *
     * @param game the main class object of the game
     */
    public MainMenuScreen(PokePoor game) {
        super(game);

        // Global padding around the entire screen so components don't touch the window edges
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setLayout(new BorderLayout(16, 32));

        //Text panel for title and authors
        JPanel textPanel = createTextPanel();

        // Buttons panel
        buttons = new ArrayList<>();
        buttonPanel = createButtonPanel();

        // Left side images: two placeholders at top and bottom
        JPanel leftImagePanel = new JPanel();
        leftImagePanel.setLayout(new BoxLayout(leftImagePanel, BoxLayout.Y_AXIS));
        leftImagePanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        ImageIcon sprite1 = new ImageIcon("./src/main/java/ca/uwo/group69/pokepoor/res/charmander.png");
        JLabel topLeftFiller = new JLabel(sprite1);
        topLeftFiller.setAlignmentX(Component.CENTER_ALIGNMENT);
        leftImagePanel.add(topLeftFiller);
        leftImagePanel.add(Box.createVerticalGlue());

        ImageIcon sprite2 = new ImageIcon("./src/main/java/ca/uwo/group69/pokepoor/res/bulbasaur.png");
        JLabel bottomLeftFiller = new JLabel(new ImageIcon(sprite2.getImage().getScaledInstance(120, 120, java.awt.Image.SCALE_SMOOTH)));
        bottomLeftFiller.setAlignmentX(Component.CENTER_ALIGNMENT);
        leftImagePanel.add(bottomLeftFiller);
        leftImagePanel.setPreferredSize(new Dimension(100, buttonPanel.getPreferredSize().height));
        add(leftImagePanel, BorderLayout.LINE_START);

        // Right side image: one placeholder that spans the height of the button group
        JPanel rightImagePanel = new JPanel(new BorderLayout());
        rightImagePanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        ImageIcon sprite3 = new ImageIcon("./src/main/java/ca/uwo/group69/pokepoor/res/squirtle.png");
        JLabel rightFiller = new JLabel(new ImageIcon(sprite3.getImage().getScaledInstance(120, 120, java.awt.Image.SCALE_SMOOTH)), SwingConstants.CENTER);
        rightImagePanel.add(rightFiller, BorderLayout.CENTER);
        rightImagePanel.setPreferredSize(new Dimension(100, buttonPanel.getPreferredSize().height));
        add(rightImagePanel, BorderLayout.LINE_END);
    }

    @Override
    protected void draw(Graphics2D g2) {
    }

    @Override
    public void update(double delta) {
        // Smooth update logic here
    }

    //TODO possibly move these to a UIUtils or equivalent class for better reuseability (a lot of buttons and such in the UI)

    /**
     * Creates a panel containing fields for the title and authors and adds it to the main content panel
     *
     * @return
     */
    private JPanel createTextPanel() {
        JPanel textPanel = new JPanel();
        // Use box layout for the text panel
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.PAGE_AXIS));

        JLabel title = new JLabel("PokePoor");
        title.setFont(new Font("Arial", Font.BOLD, 32));
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        // Allow the title to span the entire width, regardless of screen size
        title.setMaximumSize(new Dimension(Integer.MAX_VALUE, 64));
        textPanel.add(title);

        JLabel authors = new JLabel("Michael Quick, Minh Nguyen, Eunsung Kim, Guojia La, Joshua Muszka");
        authors.setHorizontalAlignment(SwingConstants.CENTER);
        authors.setAlignmentX(Component.CENTER_ALIGNMENT);
        authors.setMaximumSize(new Dimension(Integer.MAX_VALUE, 64));
        textPanel.add(authors);

        // Add the panel to the screen's main panel
        add(textPanel, BorderLayout.PAGE_START);
        return textPanel;
    }

    private JPanel createButtonPanel() {
        Dimension buttonDimension = new Dimension(300, 64);
        Dimension maxDimension = new Dimension(Integer.MAX_VALUE, 64);
        int gap = 20;


        // If the player list is all valid players, grey out the new game button (disable the JButton)
        JButton newButton = UIFactory.createButton("New Game", buttonDimension, maxDimension);

        // By default, the button is disabled for new game.
        newButton.setEnabled(false);
        newButton.setForeground(Color.GRAY);

        // Check if there are any players inside the player list. If there are, enable the button
        if (game.getParent().getPlayers() != null) {
            for (int i = 0; i < game.getParent().getPlayers().length; i++) {
                System.out.println(game.getParent().getPlayers()[i].getPet());
                if (game.getParent().getPlayers()[i] == null) {
                    newButton.setEnabled(true);
                    newButton.setForeground(Color.BLACK);
                    break;
                }
            }
        }

        newButton.addActionListener(e -> {
            dispose();
            try {
                game.setScreen(new NewScreen(game, this));
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });

        buttons.add(newButton);

        // If the player list is empty or null, grey out the load game button (disable the JButton)
        JButton loadButton = UIFactory.createButton("Load Game", buttonDimension, maxDimension);

        // By default, the button is disabled for load game.
        loadButton.setEnabled(false);
        loadButton.setForeground(Color.GRAY);

        // Check if there are any players inside the player list. If there are, enable the button
        if (game.getParent().getPlayers() != null) {
            for (int i = 0; i < game.getParent().getPlayers().length; i++) {
                if (game.getParent().getPlayers()[i] != null) {
                    loadButton.setEnabled(true);
                    loadButton.setForeground(Color.BLACK);
                    break;
                }
            }
        }

        loadButton.addActionListener(e -> {
            dispose();
            game.setScreen(new LoadScreen(game));
        });

        buttons.add(loadButton);

        JButton settingsButton = UIFactory.createButton("Settings", buttonDimension, maxDimension);
        settingsButton.addActionListener(e -> {
            game.setScreen(new SettingsScreen(game, this));
        });

        buttons.add(settingsButton);


        JButton tutorialButton = UIFactory.createButton("Tutorial", buttonDimension, maxDimension);
        tutorialButton.addActionListener(e -> {
            dispose();
            game.setScreen(new TutorialScreen(game, this));
        });
        buttons.add(tutorialButton);

        JButton exitButton = UIFactory.createButton("Exit", buttonDimension, maxDimension);
        exitButton.addActionListener(e -> {
            JsonSerializer.writeToJson(game.getParent(), game.saveFileLocation);
            dispose();
            game.stop();
        });

        buttons.add(exitButton);

        JPanel buttonPanel = UIFactory.createButtonPanel(buttons, gap);


        // Attach a MouseListener to each button to update selectedButton when hovered.
        for (JButton button : buttons) {
            button.addMouseListener(new java.awt.event.MouseAdapter() {
                @Override
                public void mouseEntered(java.awt.event.MouseEvent e) {
                    selectedButton = buttons.indexOf(button);
                    updateButtonFocus();
                }
            });
        }

        // Set initial focus.
        updateButtonFocus();

        add(buttonPanel, BorderLayout.CENTER);
        return buttonPanel;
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
        if (key.equals(GameKeys.ENTER))
            buttons.get(selectedButton).doClick();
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