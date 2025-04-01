package ca.uwo.group69.pokepoor.screens;

import ca.uwo.group69.pokepoor.PokePoor;
import ca.uwo.group69.pokepoor.io.GameKeyManager;
import ca.uwo.group69.pokepoor.io.GameKeys;

import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.text.DefaultStyledDocument;
import javax.swing.text.html.HTMLDocument;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

public class VetScreen extends BaseScreen {
    // Required score to do the healing
    private static final int HEAL_SCORE = 9999;
    private final ArrayList<JButton> buttons;
    private int selectedButton;
    private GameScreen screen;

    // Use ImageIcons (will be scaled)
    private final ImageIcon doctorIcon;
    private final ImageIcon insuranceIcon;

    /**
     * Creates a new vet screen
     *
     * @param game the main game object
     */
    public VetScreen(PokePoor game, GameScreen screen) {
        super(game);

        this.screen = screen;
        buttons = new ArrayList<>();
        selectedButton = 0;

        // Load and scale the images
        ImageIcon tempDoctor = new ImageIcon("./src/main/java/ca/uwo/group69/pokepoor/res/doctor.png");
        ImageIcon tempInsurance = new ImageIcon("./src/main/java/ca/uwo/group69/pokepoor/res/UnitedHealthcareLogo.png");

        // Scale the doctor image to 250x250 and the insurance logo to 200x100
        doctorIcon = new ImageIcon(
                tempDoctor.getImage().getScaledInstance(250, 250, Image.SCALE_SMOOTH)
        );
        insuranceIcon = new ImageIcon(
                tempInsurance.getImage().getScaledInstance(200, 100, Image.SCALE_SMOOTH)
        );

        // Basic layout and padding
        setLayout(new BorderLayout(16, 32));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Top panel: Score (left) and title (center)
        add(createTopPanel(), BorderLayout.PAGE_START);

        // Center panel: speech bubble & buttons (left), doc sprite (right)
        add(createCenterPanel(), BorderLayout.CENTER);

        // Bottom panel: sponsor logo using the scaled insurance image.
        add(createBottomPanel(), BorderLayout.PAGE_END);
    }

    /**
     * Top panel: shows score on the left and "Veterinarian Office" in the center.
     */
    private JPanel createTopPanel() {
        JPanel topPanel = new JPanel(new BorderLayout());

        // For now, a dummy score.
        JLabel scoreLabel = new JLabel("Score: " + game.getCurrentlySelectedPlayer().getScore());
        scoreLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        topPanel.add(scoreLabel, BorderLayout.LINE_START);

        JLabel titleLabel = new JLabel("Veterinarian Office", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 32));
        topPanel.add(titleLabel, BorderLayout.CENTER);

        return topPanel;
    }

    /**
     * Center panel: two columns
     * - Left: speech bubble text and buttons (using a non-editable, left‑aligned JTextArea)
     * - Right: displays the doctor's sprite using the scaled doctorIcon image.
     */
    private JPanel createCenterPanel() {
        Dimension buttonDimension = new Dimension(300, 64);
        Dimension maxDimension = new Dimension(Integer.MAX_VALUE, 64);
        JPanel centerPanel = new JPanel(new GridLayout(1, 2, 16, 0));

        // Left side: speech bubble text + buttons
        JPanel leftSide = new JPanel();
        leftSide.setLayout(new BoxLayout(leftSide, BoxLayout.Y_AXIS));

        // Use a JTextArea for multi‑line text that is left aligned.
        String speech = "Hi, I'm Dr. Mangione, the Pokemon prof — I mean, the veterinarian!\nHow can I help you today?";
        JTextArea speechArea = new JTextArea(speech);
        speechArea.setFont(new Font("Arial", Font.PLAIN, 16));
        speechArea.setLineWrap(true);
        speechArea.setWrapStyleWord(true);
        speechArea.setEditable(false);
        speechArea.setOpaque(false);
        speechArea.setAlignmentX(Component.LEFT_ALIGNMENT);
        leftSide.add(speechArea);

        // Spacing before the buttons
        leftSide.add(Box.createVerticalStrut(20));

        // Create buttons and add them to the buttons list
        JButton healButton = UIFactory.createButton("Heal pet (Costs 9999 score)", buttonDimension, maxDimension);
        healButton.addActionListener(e -> {
            if (game.getCurrentlySelectedPlayer().getScore() < HEAL_SCORE) {
                JOptionPane.showMessageDialog(null, "Your health claim was denied (score too low)", "Dr. Mangione", JOptionPane.INFORMATION_MESSAGE);
            } else {
                //game.getCurrentlySelectedPlayer().addHealth(100 - game.getCurrentPet().getHealth());
            }
        });
        healButton.setFocusable(false);
        buttons.add(healButton);

        JButton putDownButton = UIFactory.createButton("Put pet down (Costs 10 score)", buttonDimension, maxDimension);
        putDownButton.addActionListener(e -> {
            if (game.getCurrentlySelectedPlayer().getScore() < HEAL_SCORE) {
                JOptionPane.showMessageDialog(null, "You monster.", "Dr. Mangione", JOptionPane.INFORMATION_MESSAGE);
            } else {
                game.getCurrentPet().addHealth(100 - game.getCurrentPet().getHealth());
            }
        });
        putDownButton.setFocusable(false);
        buttons.add(putDownButton);

        JButton returnButton = UIFactory.createButton("Return", buttonDimension, maxDimension);
        returnButton.setFocusable(false);
        returnButton.addActionListener(e -> {
            dispose();
            game.setScreen(screen);
        });
        buttons.add(returnButton);

        leftSide.add(UIFactory.createButtonPanel(buttons, 20));

        centerPanel.add(leftSide);

        // Right side: display the doctor's image
        JLabel docSpriteLabel = new JLabel(doctorIcon);
        docSpriteLabel.setHorizontalAlignment(SwingConstants.CENTER);
        // Optionally, set a border or scale further if needed.
        centerPanel.add(docSpriteLabel);

        return centerPanel;
    }

    /**
     * Bottom panel: displays the sponsor logo using the scaled insuranceIcon image.
     */
    private JPanel createBottomPanel() {
        JPanel bottomPanel = new JPanel();
        JLabel sponsorLabel = new JLabel(insuranceIcon);
        sponsorLabel.setHorizontalAlignment(SwingConstants.CENTER);
        bottomPanel.add(sponsorLabel);
        return bottomPanel;
    }

    @Override
    protected void draw(Graphics2D g2) {
        // Custom drawing code if needed
    }

    @Override
    public void update(double delta) {
        // Update logic if needed
    }

    // Updates the visual focus on the currently selected button.
    private void updateButtonFocus() {
        for (int i = 0; i < buttons.size(); i++) {
            JButton button = buttons.get(i);
            button.setRolloverEnabled(true);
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
