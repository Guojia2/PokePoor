/**
 * @author Michael Quick
 * @version V1.0
 * The new game screen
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
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

public class NewScreen extends BaseScreen {
    private static final int CHARIZARD = 0;
    private static String FILEPATH = "./src/main/java/ca/uwo/group69/pokepoor/res/";
    private final ArrayList<JButton> buttons;
    private int selectedButton;
    private ImageIcon spritePreview = new ImageIcon();
    private final MainMenuScreen menuScreen;
    private String type = "charizard";

    /**
     * Creates a new game creation screen
     *
     * @param game the main game object
     * @author Josh, Michael
     */
    public NewScreen(PokePoor game, MainMenuScreen menuScreen) throws IOException {
        super(game);
        this.menuScreen = menuScreen;

        Player player = new Player();
        // Make a new player!
        game.setCurrentlySelectedPlayer(player);

        buttons = new ArrayList<>();
        selectedButton = 0;
        // Load your image (make sure the path is correct)
        spritePreview.setImage(ImageIO.read(new File(FILEPATH + "charizard.png")));

        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setLayout(new BorderLayout(16, 32));

        // Title at the top
        JLabel title = new JLabel("Create New Game", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 32));
        title.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        add(title, BorderLayout.PAGE_START);

        // Create a container panel with two columns (side by side)
        JPanel mainContentPanel = new JPanel(new GridLayout(1, 2, 16, 0));
        mainContentPanel.add(createButtonPanel());
        mainContentPanel.add(createPreviewPanel());
        add(mainContentPanel, BorderLayout.CENTER);

        // Return button at the bottom spanning full width
        Dimension buttonDimension = new Dimension(300, 64);
        Dimension maxDimension = new Dimension(Integer.MAX_VALUE, 64);
        JButton returnButton = UIFactory.createButton("Return", buttonDimension, maxDimension);
        returnButton.addActionListener(e -> {
            dispose();
            game.setScreen(menuScreen);
            game.getParent().removePlayer(player);
        });
        buttons.add(returnButton);
        add(returnButton, BorderLayout.PAGE_END);
    }

    public JPanel createButtonPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JLabel text = new JLabel("Choose Your Pet:");
        text.setFont(new Font("Arial", Font.BOLD, 24));
        text.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        panel.add(text);

        Dimension buttonDimension = new Dimension(150, 64);
        Dimension maxDimension = new Dimension(Integer.MAX_VALUE, 64);

        game.setCurrentPet(PetType.CHARIZARD); // default pet

        JButton charButton = UIFactory.createButton("Charizard", buttonDimension, maxDimension);
        charButton.setFocusable(false);
        charButton.addActionListener(e -> {
            System.out.println("charizard");
            game.setCurrentPet(PetType.CHARIZARD);
            type = "charizard";
            try {
                spritePreview.setImage(ImageIO.read(new File(FILEPATH + "charizard.png")));
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });
        buttons.add(charButton);

        JButton mikuButton = UIFactory.createButton("Hatsune Miku", buttonDimension, maxDimension);
        mikuButton.setFocusable(false);
        mikuButton.addActionListener(e -> {
            System.out.println("hatsune miku");
            game.setCurrentPet(PetType.MIKU);
            type = "miku";
            try {
                spritePreview.setImage(ImageIO.read(new File(FILEPATH + "miku.png")));
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }


        });
        buttons.add(mikuButton);

        JButton cerbButton = UIFactory.createButton("Cerberus", buttonDimension, maxDimension);
        cerbButton.setFocusable(false);
        cerbButton.addActionListener(e -> {
            System.out.println("cerb");
            game.setCurrentPet(PetType.CERBERUS);
            type = "cerberus";
            try {
                spritePreview.setImage(ImageIO.read(new File(FILEPATH + "cerberus.png")));
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });
        buttons.add(cerbButton);

        JButton squirrelButton = UIFactory.createButton("Squirrel", buttonDimension, maxDimension);
        squirrelButton.setFocusable(false);
        squirrelButton.addActionListener(e -> {
            System.out.println("squirrel");
            game.setCurrentPet(PetType.SQUIRREL);
            type = "alvin";
            try {
                spritePreview.setImage(ImageIO.read(new File(FILEPATH + "Alvin_big.png")));
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });
        buttons.add(squirrelButton);

        JButton pantsButton = UIFactory.createButton("Fancy Pants", buttonDimension, maxDimension);
        pantsButton.setFocusable(false);
        pantsButton.addActionListener(e -> {
            System.out.println("pants");
            game.setCurrentPet(PetType.FANCY);
            type = "pants";
            try {
                spritePreview.setImage(ImageIO.read(new File(FILEPATH + "scraggy_big.png")));
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });
        buttons.add(pantsButton);

        JButton walletButton = UIFactory.createButton("Wallet", buttonDimension, maxDimension);
        walletButton.setFocusable(false);
        walletButton.addActionListener(e -> {
            System.out.println("wallet");
            game.setCurrentPet(PetType.WALLET);
            type = "wallet";
            try {
                spritePreview.setImage(ImageIO.read(new File(FILEPATH + "Wallet_big.png")));
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });
        buttons.add(walletButton);

        panel.add(UIFactory.createButtonPanel(buttons, 20));
        return panel;
    }

    /**
     * Creates a preview panel that uses a vertical BoxLayout.
     * The image panel takes up 3/4 of the available height and the control panel (textfield and button)
     * takes up the remaining 1/4. A 20-pixel gap is added between them.
     */
    private JPanel createPreviewPanel() {
        JPanel previewPanel = new JPanel();
        previewPanel.setLayout(new BoxLayout(previewPanel, BoxLayout.Y_AXIS));

        // Panel for the image preview
        JPanel imagePanel = new JPanel(new BorderLayout());
        imagePanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel imageLabel = new JLabel(spritePreview);
        imageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        imagePanel.add(imageLabel, BorderLayout.CENTER);

        // Panel for the text field and button
        JPanel controlPanel = new JPanel();
        controlPanel.setLayout(new BoxLayout(controlPanel, BoxLayout.Y_AXIS));
        controlPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        JTextField petName = new JTextField("Enter Your Pet's Name!");
        petName.setEnabled(true);
        petName.setFocusable(true);

        // This will remove default text when user clicks on it
        petName.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent focusEvent) {
                petName.setText("");
            }

            @Override
            public void focusLost(FocusEvent focusEvent) {

            }
        });

        petName.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        controlPanel.add(petName);
        controlPanel.add(Box.createVerticalStrut(20));
        Dimension buttonDimension = new Dimension(150, 64);
        Dimension maxDimension = new Dimension(Integer.MAX_VALUE, 64);
        JButton confirmButton = UIFactory.createButton("Confirm", buttonDimension, maxDimension);
        confirmButton.setFocusable(false);
        confirmButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        confirmButton.addActionListener(e -> {
            if (game.isAudioEnabled()) {
                try {
                    game.startGameMusic();
                } catch (UnsupportedAudioFileException | LineUnavailableException | IOException ex) {
                    throw new RuntimeException(ex);
                }
            }
            dispose();

            if (petName.getText().equals("Enter Your Pet's Name!") || petName.getText().isEmpty())
                game.getCurrentPet().setName("Unnamed pet");
            else
                game.getCurrentPet().setName(petName.getText());
            //currentPet.setSprite((BufferedImage) (spritePreview.getImage()));
            game.getCurrentPet().setSprite((BufferedImage) (spritePreview.getImage()));
            System.out.println(FILEPATH + type + ".png");
            try {
                game.getCurrentPet().setSprites(
                        ImageIO.read(new File(FILEPATH + type + ".png")),
                        ImageIO.read(new File(FILEPATH + type + "_sleeping.png")),
                        ImageIO.read(new File(FILEPATH + type + "_angry.png")),
                        ImageIO.read(new File(FILEPATH + type + "_hungry.png"))
                );
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
            game.setScreen(new GameScreen(game));
            System.out.println(game.getCurrentPet().getName());

        });
        buttons.add(confirmButton);
        controlPanel.add(confirmButton);

        // Add the subpanels with a 20-pixel gap between them
        previewPanel.add(imagePanel);
        previewPanel.add(Box.createVerticalStrut(20));
        previewPanel.add(controlPanel);

        return previewPanel;
    }

    @Override
    protected void draw(Graphics2D g2) {
    }

    @Override
    public void update(double delta) {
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
        switch (key) {
            case ENTER:
                buttons.get(selectedButton).doClick();
                break;
            case ESC:
                dispose();
                game.setScreen(new MainMenuScreen(game));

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
