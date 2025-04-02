/**
 * @author Michael Quick
 * @version V1.0
 * The loading screen where players can select a save slot to load
 */
package ca.uwo.group69.pokepoor.screens;

import ca.uwo.group69.pokepoor.PokePoor;
import ca.uwo.group69.pokepoor.data.enums.pet.PetType;
import ca.uwo.group69.pokepoor.data.users.Player;
import ca.uwo.group69.pokepoor.io.GameKeyManager;
import ca.uwo.group69.pokepoor.io.GameKeys;

import javax.imageio.ImageIO;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

public class LoadScreen extends BaseScreen {
    // For demonstration, we'll simulate three save slots.
    // In a real application these would be loaded from your save manager.
    private final GameScreen gameScreen;
    private final ArrayList<JButton> buttons;
    private int selectedButton;
    private static String FILEPATH = "./src/main/java/ca/uwo/group69/pokepoor/res/";

    /**
     * Creates a new loading screen for selecting saves
     *
     * @param game the main game object
     */
    public LoadScreen(PokePoor game) {
        super(game);

        this.gameScreen = new GameScreen(game);
        buttons = new ArrayList<>();
        selectedButton = 0;

        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setLayout(new BorderLayout(16, 32));

        // Top: Title panel
        add(createTitlePanel(), BorderLayout.PAGE_START);
        // Center: Panel with three save slots
        add(createSaveSlotsPanel(), BorderLayout.CENTER);
        // Bottom: Return button panel
        add(createReturnPanel(), BorderLayout.PAGE_END);
    }

    // Create the title panel with consistent styling
    private JPanel createTitlePanel() {
        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.PAGE_AXIS));
        JLabel title = new JLabel("Load Game");
        title.setFont(new Font("Arial", Font.BOLD, 32));
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        // Ensure the title spans across
        title.setMaximumSize(new Dimension(Integer.MAX_VALUE, 64));
        textPanel.add(title);
        return textPanel;
    }

    // Create the panel containing the three save slots
    private JPanel createSaveSlotsPanel() {
        // Use a GridLayout with 1 row and 3 columns, with gaps between
        JPanel slotsPanel = new JPanel(new GridLayout(1, 3, 10, 10));
        for (int i = 0; i < 3; i++) {
            slotsPanel.add(createSaveSlotPanel(i));
        }
        return slotsPanel;
    }

    // Create an individual save slot panel
    private JPanel createSaveSlotPanel(int slotIndex) {
        JPanel slotPanel = new JPanel();
        slotPanel.setLayout(new BoxLayout(slotPanel, BoxLayout.PAGE_AXIS));
        slotPanel.setBorder(BorderFactory.createTitledBorder("Slot " + (slotIndex + 1)));

        // Display save information or an "Empty Slot" message
        if (game.getParent().getPlayers()[slotIndex] == null) {
            JLabel emptyLabel = new JLabel("Empty Slot");
            emptyLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            slotPanel.add(emptyLabel);
        } else {
            // For demonstration, we use GameData's toString. Adjust to show desired info.
            JLabel infoLabel = new JLabel(game.getParent().getPlayers()[slotIndex].getPet().getName());
            infoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            slotPanel.add(infoLabel);
        }

        // Add vertical spacing
        slotPanel.add(Box.createVerticalStrut(10));

        // Create a Load button for the slot
        Dimension buttonSize = new Dimension(120, 32);
        JButton loadButton = UIFactory.createButton("Load", buttonSize, buttonSize);
        loadButton.setFocusable(false);
        loadButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        loadButton.addActionListener(e -> {
            if (game.getParent().getPlayers()[slotIndex] != null) {
                System.out.println("Loading save slot " + (slotIndex + 1));
                game.setCurrentlySelectedPlayer(game.getParent().getPlayers()[slotIndex]);
                dispose();

                String type = game.getCurrentPet().getType();

                try {
                    if (type.equals("CHARIZARD")) {
                        type = "charizard";
                        System.out.println(FILEPATH + type + ".png");
                        game.getCurrentPet().setSprites(
                                ImageIO.read(new File(FILEPATH + type + ".png")),
                                ImageIO.read(new File(FILEPATH + type + "_sleeping.png")),
                                ImageIO.read(new File(FILEPATH + type + "_angry.png")),
                                ImageIO.read(new File(FILEPATH + type + "_hungry.png"))
                        );
                    } else if (type.equals("MIKU")) {
                        type = "miku";
                        game.getCurrentPet().setSprites(
                                ImageIO.read(new File(FILEPATH + type + ".png")),
                                ImageIO.read(new File(FILEPATH + type + "_sleeping.png")),
                                ImageIO.read(new File(FILEPATH + type + "_angry.png")),
                                ImageIO.read(new File(FILEPATH + type + "_hungry.png"))
                        );
                    } else if (type.equals("CEREBUS")) {
                        type = "cerebus";
                        game.getCurrentPet().setSprites(
                                ImageIO.read(new File(FILEPATH + type + ".png")),
                                ImageIO.read(new File(FILEPATH + type + "_sleeping.png")),
                                ImageIO.read(new File(FILEPATH + type + "_angry.png")),
                                ImageIO.read(new File(FILEPATH + type + "_hungry.png"))
                        );
                    } else if (type.equals("SQUIRREL")) {
                        type = "alvin";
                        game.getCurrentPet().setSprites(
                                ImageIO.read(new File(FILEPATH + type + ".png")),
                                ImageIO.read(new File(FILEPATH + type + "_sleeping.png")),
                                ImageIO.read(new File(FILEPATH + type + "_angry.png")),
                                ImageIO.read(new File(FILEPATH + type + "_hungry.png"))
                        );
                    } else if (type.equals("FANCY")) {
                        type = "pants";
                        game.getCurrentPet().setSprites(
                                ImageIO.read(new File(FILEPATH + type + ".png")),
                                ImageIO.read(new File(FILEPATH + type + "_sleeping.png")),
                                ImageIO.read(new File(FILEPATH + type + "_angry.png")),
                                ImageIO.read(new File(FILEPATH + type + "_hungry.png"))
                        );
                    } else if (type.equals("WALLET")) {
                        type = "wallet";
                        game.getCurrentPet().setSprites(
                                ImageIO.read(new File(FILEPATH + type + ".png")),
                                ImageIO.read(new File(FILEPATH + type + "_sleeping.png")),
                                ImageIO.read(new File(FILEPATH + type + "_angry.png")),
                                ImageIO.read(new File(FILEPATH + type + "_hungry.png"))
                        );
                    }
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }

                game.setScreen(new GameScreen(game)); // TODO add save logic
                if (game.isAudioEnabled()) {
                    try {
                        game.startGameMusic(); // To change background music upon starting game
                    } catch (UnsupportedAudioFileException | LineUnavailableException | IOException ex) {
                        System.err.println("Error starting game music! " + ex.getMessage());
                    }
                }
                // Implement your load functionality here:
                // For example, pass the SaveData instance to your game load method.
            } else {
                JOptionPane.showMessageDialog(null, "This slot is empty!", "Load Game", JOptionPane.INFORMATION_MESSAGE);
            }
        });
        buttons.add(loadButton);
        slotPanel.add(loadButton);

        return slotPanel;
    }

    // Create a bottom panel with a Return button
    private JPanel createReturnPanel() {
        JPanel bottomPanel = new JPanel();
        Dimension buttonSize = new Dimension(300, 64);
        JButton returnButton = UIFactory.createButton("Return", buttonSize, buttonSize);
        returnButton.addActionListener(e -> {
            // Return to the previous screen (for example, the main menu)
            // Adjust this to the appropriate screen in your application.
            game.setScreen(new MainMenuScreen(game));
        });
        buttons.add(returnButton);
        bottomPanel.add(returnButton);
        return bottomPanel;
    }

    @Override
    protected void draw(Graphics2D g2) {

    }

    @Override
    public void update(double delta) {

    }

    /**
     * Updates the focus to the selected button
     */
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
                game.setScreen(new MainMenuScreen(game));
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
