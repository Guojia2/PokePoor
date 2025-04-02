/**
 * Class for Pet of a Player. Stores and manipulates pet statistics and state.
 *
 * @author Eunsung Kim
 * @version 1.0
 * @see "Player class"
 */
package ca.uwo.group69.pokepoor.data.users;

import javax.imageio.ImageIO;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import ca.uwo.group69.pokepoor.data.enums.pet.State;
import ca.uwo.group69.pokepoor.data.enums.pet.PetType;

/**
 * Class for each Pet of the PokePoor game.
 *
 * <p>Containing pet statistics (health, happiness, fullness, happiness),
 * its type (Normal, Angry, Hungry, Sleeping, Dead), and its type
 * (Charizard, Miku, Cerberus, Squirrel, Fancy, Wallet).</p>
 *
 */
public class Pet extends Rectangle2D.Double {
    private PetType petType;
    private State petState = State.NORMAL;
    private int health;
    private int happiness;
    private int fullness;
    private int sleep;
    private static String FILEPATH = "./src/main/java/ca/uwo/group69/pokepoor/res/";

    public static final int LOW_STATS = 80;
    public static final int MID_STATS = 100;
    public static final int HIGH_STATS = 120;
    public static final int MAX_STATS = 100;
    public int max_health;
    public int max_happiness;
    public int max_fullness;
    public int max_sleep;

    public static final int HEALTH_PENALTY = 30;

    private String name;

    public boolean isMoving = true;
    public boolean healthWarn = false;
    public boolean happinessWarn = false;
    public boolean fullnessWarn = false;
    public boolean sleepWarn = false;
    public long lastPlayed = 0;
    private transient BufferedImage sprite;
    private String spritePathDir;


    private transient BufferedImage currentSprite;
    private transient BufferedImage normalSprite;
    private transient BufferedImage sleepingSprite;
    private transient BufferedImage angrySprite;
    private transient BufferedImage hungrySprite;
    private transient BufferedImage deadSprite;

    /**
     * Constructor for Pet creation
     * @param petType Pet type (Bulbasaur, Squirtle, Charmander)
     * @throws IllegalArgumentException exception thrown if pet type is not valid.
     */
    public Pet(PetType petType, BufferedImage sprite)
            throws IllegalArgumentException, IOException {
        super(375, 275, 50.0, 50.0);

        // Throw exception if pet type is not valid
        if (petType == null) {
            throw new IllegalArgumentException("Invalid pet type");
        }
        this.normalSprite = sprite;
        deadSprite = ImageIO.read(new File("./src/main/java/ca/uwo/group69/pokepoor/res/Gravestone.png"));
        this.petType = petType;

        this.health = MAX_STATS;
        this.happiness = MAX_STATS;
        this.fullness = MAX_STATS;
        this.sleep = MAX_STATS;

        // Load the sprite image based on the pet type
        // TODO: Load actual images instead of creating empty BufferedImages
        switch (petType) {
            case CHARIZARD:
                spritePathDir = FILEPATH + "charizard.png";
                this.sprite = ImageIO.read(new File(spritePathDir));
                this.health = LOW_STATS;
                this.happiness = MID_STATS;
                this.fullness = MID_STATS;
                this.sleep = HIGH_STATS;
                break;
            case MIKU:
                spritePathDir = FILEPATH + "miku.png";
                this.sprite = ImageIO.read(new File(spritePathDir));
                this.health = MID_STATS;
                this.happiness = HIGH_STATS;
                this.fullness = LOW_STATS;
                this.sleep = MID_STATS;
                break;
            case CERBERUS:
                spritePathDir = FILEPATH + "cerberus.png";
                this.sprite = ImageIO.read(new File(spritePathDir));
                this.health = HIGH_STATS;
                this.happiness = MID_STATS;
                this.fullness = MID_STATS;
                this.sleep = LOW_STATS;
                break;
            case SQUIRREL:
                spritePathDir = FILEPATH + "alvin.png";
                this.sprite = ImageIO.read(new File(spritePathDir));
                this.health = LOW_STATS;
                this.happiness = MID_STATS;
                this.fullness = HIGH_STATS;
                this.sleep = MID_STATS;
                break;
            case FANCY:
                spritePathDir = FILEPATH + "pants.png";
                this.sprite = ImageIO.read(new File(spritePathDir));
                this.health = MID_STATS;
                this.happiness = HIGH_STATS;
                this.fullness = MID_STATS;
                this.sleep = LOW_STATS;
                break;
            case WALLET:
                spritePathDir = FILEPATH + "wallet.png";
                this.sprite = ImageIO.read(new File(spritePathDir));
                this.health = MID_STATS;
                this.happiness = MID_STATS;
                this.fullness = HIGH_STATS;
                this.sleep = LOW_STATS;
                break;
            default:
                throw new IllegalArgumentException("Invalid pet type");

        }
        max_health = this.health;
        max_happiness = this.happiness;
        max_fullness = this.fullness;
        max_sleep = this.sleep;

    }

    /**
     * Add specified amount of pet health.
     *
     * @param health Pet health to be incremented by.
     */
    public void addHealth(int health) {
        this.health += health;
        if (this.health > max_health) {
            this.health = max_health;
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
     *
     */
    public void reAssembleSprites() throws IOException {
        this.sprite = ImageIO.read(new File(spritePathDir));
    }

    /**
     * Add specified amount of pet happiness.
     *
     * @param happiness Pet happiness to be incremented by.
     */
    public void addHappiness(int happiness) {
        this.happiness += happiness;
        if (this.happiness > max_happiness) {
            this.happiness = max_happiness;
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
        if (this.fullness > max_fullness) {
            this.fullness = max_fullness;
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
        if (this.sleep > max_sleep) {
            this.sleep = max_sleep;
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

    public void setState(State state) {
        this.petState = state;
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
        } else if (this.sleep <= 0) {
            this.sleep = 0;
            this.petState = State.SLEEPING;
            this.health -= HEALTH_PENALTY; // a set number of health points are removed
        } else if (this.fullness <= 0) {
            this.fullness = 0;
            this.petState = State.HUNGRY;
            this.setSprite(this.hungrySprite);
            this.health -= 3;
        } else if (this.happiness <= 0) {
            this.happiness = 0;
            this.setSprite(this.angrySprite);
            this.petState = State.ANGRY;
        } else {
            this.setSprite(this.normalSprite);
        }

        if (this.petState.equals(State.DEAD)) {
            this.setSprite(this.deadSprite);
        } else if (this.petState.equals(State.SLEEPING)) {
            this.setSprite(this.sleepingSprite);
        } else if (this.petState.equals(State.HUNGRY)) {
            this.setSprite(this.hungrySprite);
        } else if (this.petState.equals(State.ANGRY)) {
            this.setSprite(this.angrySprite);
        }
    }

    /**
     * Restore to normal if all normal state requirement is satisfied
     */
    private void checkRestoreNormal() {
        if (this.petState.equals(State.ANGRY) && this.happiness >= 50) {
            this.petState = State.NORMAL;
        }
        this.checkState();
        if (this.petState.equals(State.HUNGRY) && this.fullness > 0) {
            this.petState = State.NORMAL;
        }
        this.checkState();
        if (this.petState.equals(State.SLEEPING) && this.sleep >= 100) {
            this.petState = State.NORMAL;
        }
        this.checkState();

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
        healthWarn = this.health < max_health / 4;
        happinessWarn = this.happiness < max_happiness / 4;
        fullnessWarn = this.fullness < max_fullness / 4;
        sleepWarn = this.fullness < max_sleep / 4;
    }
    @Override
     public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Pet pet = (Pet) obj;
        if (this.health != pet.health) {
            return false;
        }
        if (this.happiness != pet.happiness) {
            return false;
        }
        if (this.fullness != pet.fullness) {
            return false;
        }
        if (this.sleep != pet.sleep) {
            return false;
        }
        if (this.isMoving != pet.isMoving) {
            return false;
        }
        if (this.healthWarn != pet.healthWarn) {
            return false;
        }
        if (this.happinessWarn != pet.happinessWarn) {
            return false;
        }
        if (this.fullnessWarn != pet.fullnessWarn) {
            return false;
        }
        if (this.sleepWarn != pet.sleepWarn) {
            return false;
        }
        if (this.petType != pet.petType) {
            return false;
        }
        return this.petState == pet.petState;
    }

    /**
     * Get the name of the pet
     * @return the name of the pet
     */
    public String getName() {
        return name;
    }

    /**
     * Set the name of the pet
     * @param name - to set the pet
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