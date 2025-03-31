package ca.uwo.group69.pokepoor.screens;

import ca.uwo.group69.pokepoor.PokePoor;
import ca.uwo.group69.pokepoor.io.GameKeyManager;
import ca.uwo.group69.pokepoor.io.GameKeys;
import org.w3c.dom.Text;

import java.awt.*;

public class TutorialScreen extends BaseScreen{
    /**
     * Creates a new base screen
     *
     * @param game a game object
     */
    public TutorialScreen(PokePoor game) {
        super(game);
    }

    @Override
    protected void draw(Graphics2D g2) {
        String TutorialText = "Welcome to Pokémon for Poors, or PokéPoor for short! Before starting your journey, choose a save slot so you can keep track of multiple adventures. " +
                "You can create, load, and delete save files at any time " +
                "If your pet gets sick or injured, take them to the vet for healing." +
                "Spend time playing with your Pokémon to boost their happiness and loyalty. You can also increase their happiness by giving them gifts! " +
                "Don't forget to feed your pets with food" +
                "If you pet gets too hungry for too long, they may perish and become DEAD." +
                "Parents can use Parental Controls to limit playtime, view playtime statistics, and revive dead pets.";

        g2.drawString(TutorialText, 200, 200);
    }

    @Override
    public void keyUp(GameKeyManager manager, GameKeys key) {

    }

    @Override
    public void keyDown(GameKeyManager manager, GameKeys key) {

    }

    @Override
    public void update(double delta) {
    }

}
