/**
 * Class for Pet of a Player. Stores and manipulates pet statistics and state.
 *
 * @author Eunsung Kim
 * @version 1.0
 * @see "Player class"
 */
package ca.uwo.group69.pokepoor.users;

import javax.imageio.ImageIO;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class Pet extends Rectangle2D.Double {

    enum State {
        NORMAL,
        SLEEPING,
        HUNGRY,
        ANGRY,
        DEAD
    }

    enum Type {
        BULBASAUR,
        SQUIRTLE,
        CHARMANDER
    }

    private final Type petType;
    private State petState = State.NORMAL;
    private int health;
    private int happiness;
    private int fullness;
    private int sleep;
    private final Player player;
    public static final int MAX_STATS = 100;
    private String name;
    public boolean isMoving = true;
    public boolean healthWarn = false;
    public boolean happinessWarn = false;
    public boolean fullnessWarn = false;
    public boolean sleepWarn = false;


    private BufferedImage currentSprite;
    private BufferedImage normalSprite;
    private BufferedImage sleepingSprite;
    private BufferedImage angrySprite;
    private BufferedImage hungrySprite;
    final private BufferedImage deadSprite;

    /**
     * Constructor for Pet creation
     * @param player owner Player
     * @param type Pet type (Bulbasaur, Squirtle, Charmander)
     * @param sprite BufferedImage spirte
     * @throws IllegalArgumentException exception thrown if pet type is not valid.
     */
    public Pet(Player player, String type, BufferedImage sprite)
            throws IllegalArgumentException, IOException {
        super(375, 275, 50.0, 50.0);
        this.normalSprite = sprite;
        deadSprite = ImageIO.read(new File("./src/main/java/ca/uwo/group69/pokepoor/res/Gravestone.png"));

        this.player = player;
        this.health = MAX_STATS;
        this.happiness = MAX_STATS;
        this.fullness = MAX_STATS;
        this.sleep = MAX_STATS;
        this.petType = Type.valueOf(type); // may throw IllegalArgumentException if type is not in enum Type
    }

    /**
     * Add specified amount of pet health.
     *
     * @param health Pet health to be incremented by.
     */
    public void addHealth(int health) {
        this.health += health;
        if (this.health > MAX_STATS) {
            this.health = MAX_STATS;
        }
        this.checkRestoreNormal();
    }

    /**
     * Use specified amount of pet health.
     *
     * @param health Pet health to be decremented by.
     */
    public void useHealth(int health) {
        this.health -= health;
        this.checkState();
    }

    /**
     * Add specified amount of pet happiness.
     *
     * @param happiness Pet happiness to be incremented by.
     */
    public void addHappiness(int happiness) {
        this.happiness += happiness;
        if (this.happiness > MAX_STATS) {
            this.happiness = MAX_STATS;
        }
        this.checkRestoreNormal();

    }

    /**
     * Use specified amount of pet happiness.
     *
     * @param happiness Pet happiness to be decremented by.
     */
    public void useHappiness(int happiness) {
        this.happiness -= happiness;
        this.checkState();
    }

    /**
     * Add specified amount of pet fullness.
     *
     * @param fullness Pet fullness to be incremented by.
     */
    public void addFullness(int fullness) {
        this.fullness += fullness;
        if (this.fullness > MAX_STATS) {
            this.fullness = MAX_STATS;
        }
        this.checkRestoreNormal();
    }

    /**
     * Use specified amount of pet fullness.
     *
     * @param fullness Pet fullness to be decremented by.
     */
    public void useFullness(int fullness) {
        this.fullness -= fullness;
        this.checkState();
    }

    /**
     * Add specified amount of pet sleep statistics.
     *
     * @param sleep Pet sleep statistics to be incremented by.
     */
    public void addSleep(int sleep) {
        this.sleep += sleep;
        if (this.sleep > MAX_STATS) {
            this.sleep = MAX_STATS;
        }
        this.checkRestoreNormal();
    }

    /**
     * Use specified amount of pet sleep statistics.
     *
     * @param sleep Pet sleep statistics to be decremented by.
     */
    public void useSleep(int sleep) {
        this.sleep -= sleep;
        this.checkState();
    }

    /**
     * Get Pet health.
     * @return Pet health
     */
    public int getHealth() {
        return this.health;
    }

    /**
     * Get Pet happiness.
     * @return Pet happiness
     */
    public int getHappiness() {
        return this.happiness;
    }

    /**
     * Get Pet fullness.
     * @return Pet fullness
     */
    public int getFullness() {
        return this.fullness;
    }

    /**
     * Get Pet sleep.
     * @return Pet sleep
     */
    public int getSleep() {
        return this.sleep;
    }

    /**
     * Get type of the Pet.
     *
     * @return the type of Pet in String format
     */
    public String getType() {
        return this.petType.name();
    }

    /**
     * Get state of the Pet.
     *
     * @return the current state of Pet in String format
     */
    public String getState() {
        return this.petState.name();
    }

    /**
     * Check the state of the Pet.
     * The hierarchy is Dead > Sleeping > Hungry > Angry > Normal.
     */
    private void checkState() {
        if (this.health <= 0) {
            this.health = 0;
            this.petState = State.DEAD;
            this.isMoving = false;
            this.setSprite(this.deadSprite);
        } else if (this.sleep <= 0) {
            this.sleep = 0;
            this.petState = State.SLEEPING;
            this.setSprite(this.sleepingSprite);
            this.health -= 10; // a set number of health points are removed
        } else if (this.fullness <= 0) {
            this.fullness = 0;
            this.petState = State.HUNGRY;
            this.setSprite(this.hungrySprite);
            this.health -= 3;
        } else if (this.happiness <= 0) {
            this.happiness = 0;
            this.setSprite(this.angrySprite);
            this.petState = State.ANGRY;
        }
    }

    /**
     * Restore to normal if all normal state requirement is satisfied
     */
    private void checkRestoreNormal() {
        if (this.petState.equals(State.SLEEPING) && this.sleep >= 100) {
            this.petState = State.NORMAL;
        }
        this.checkState();
        if (this.petState.equals(State.HUNGRY) && this.fullness > 0) {
            this.petState = State.NORMAL;
        }
        this.checkState();
        if (this.petState.equals(State.ANGRY) && this.happiness >= 50) {
            this.petState = State.NORMAL;
        }
        this.checkState();
    }

    /**
     * Get owner Player of the Pet
     * @return owner Player
     */
    public Player getPlayer() {
        return this.player;
    }

    /**
     * Get BufferedImage Icon of the Pet
     * @return BufferedImage icon
     */
    public BufferedImage getSprite() {
        return currentSprite;
    }

    /**
     * Update the sprite icon of the pet
     * Used in pet selection menu
     */
    public void setSprite(BufferedImage sprite) {
        this.currentSprite = sprite;
    }

    /**
     * Check whether any statistics dropped under 25% of maximum.
     * If one already warned, set warn for each statistics to true
     *
     */
    public void checkUnder25() {
        healthWarn = this.health < MAX_STATS / 4;
        happinessWarn = this.happiness < MAX_STATS / 4;
        fullnessWarn = this.fullness < MAX_STATS / 4;
        sleepWarn = this.fullness < MAX_STATS / 4;
    }

    /**
     * Get the name of the pet
     * @return
     */
    public String getName() {
        return name;
    }

    /**
     * Set the name of the pet
     * @param name
     */
    public void setName(String name) {
        this.name = name;
    }

    public void setSprites(BufferedImage normal, BufferedImage sleepy, BufferedImage angry, BufferedImage hungry) {
        normalSprite = normal;
        sleepingSprite = sleepy;
        angrySprite = angry;
        hungrySprite = hungry;
    }

    public BufferedImage getNormalSprite() {
        return normalSprite;
    }

    public BufferedImage getSleepingSprite() {
        return sleepingSprite;
    }

    public BufferedImage getAngrySprite() {
        return angrySprite;
    }

    public BufferedImage getHungrySprite() {
        return hungrySprite;
    }
}