/**
 * Class for Pet of a Player. Stores and manipulates pet statistics and state.
 *
 * @author Eunsung Kim
 * @version 1.0
 * @see "Player class"
 */
package ca.uwo.group69.pokepoor.users;

import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;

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
    private static final int MAX_STATS = 100;
    public boolean isMoving = true;

    private BufferedImage sprite;

    public Pet(Player player, String type, BufferedImage sprite)
            throws IllegalArgumentException {
        super(375, 275, 50.0, 50.0);
        this.sprite = sprite;

        this.player = player;
        this.health = MAX_STATS;
        this.happiness = MAX_STATS;
        this.fullness = MAX_STATS;
        this.sleep = MAX_STATS;
        this.petType = Type.valueOf(type); // may throw IllegalArgumentException if type is not in enum Type
    }

    /**
     * Add specified amount of pet health.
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
     * @param health Pet health to be decremented by.
     */
    public void useHealth(int health) {
        this.health -= health;
        this.checkState();
    }

    /**
     * Add specified amount of pet happiness.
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
     * @param happiness Pet happiness to be decremented by.
     */
    public void useHappiness(int happiness) {
        this.happiness -= happiness;
        this.checkState();
    }

    /**
     * Add specified amount of pet fullness.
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
     * @param fullness Pet fullness to be decremented by.
     */
    public void useFullness(int fullness) {
        this.fullness -= fullness;
        this.checkState();
    }

    /**
     * Add specified amount of pet sleep statistics.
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
     * @param sleep Pet sleep statistics to be decremented by.
     */
    public void useSleep(int sleep) {
        this.sleep -= sleep;
        this.checkState();
    }

    /**
     * Display all Pet statistics.
     */
    public void displayPetStatistics() {

    }

    public int getHealth() {
        return this.health;
    }

    public int getHappiness() {
        return this.happiness;
    }

    public int getFullness() {
        return this.fullness;
    }

    public int getSleep() {
        return this.sleep;
    }

    /**
     * Get type of the Pet.
     * @return the type of Pet in String format
     */
    public String getType() {
        return this.petType.name();
    }

    /**
     * Get state of the Pet.
     * @return the current state of Pet in String format
     */
    public String getState() {
        return this.petState.name();
    }

    private void checkState() {
        if (this.health <= 0) {
            this.health = 0;
            this.petState = State.DEAD;
        } else if (this.sleep <= 0) {
            this.sleep = 0;
            this.petState = State.SLEEPING;
            this.health -= 10; // a set number of health points are removed
        } else if (this.fullness <= 0) {
            this.fullness = 0;
            this.petState = State.HUNGRY;
        } else if (this.happiness <= 0) {
            this.happiness = 0;
            this.petState = State.ANGRY;
        }
    }

    private void checkRestoreNormal() {
        if (this.petState.equals(State.SLEEPING) && this.sleep >= 100) {
            this.petState = State.NORMAL;
        }
        this.checkState();
        if (this.petState.equals(State.HUNGRY) && this.fullness > 0) {
            this.petState = State.NORMAL;
        }
        this.checkState();
        if (this.petState.equals(State.ANGRY) && this.happiness > 50) {
            this.petState = State.NORMAL;
        }
        this.checkState();
    }

    public Player getPlayer() {
        return this.player;
    }

    public BufferedImage getSprite() {
        return sprite;
    }

}