/**
 * Store and manipulate player information including score, inventory, pets, and its parent.
 *
 * @author Josh
 * @version 1.0
 * @see "Pet, Parent classes"
 */

package ca.uwo.group69.pokepoor.users;

public class Player {

    private int score;
    private int foodCount;
    private int giftCount;
    protected boolean allowedPlay = true;

    // TODO: Change this to Parent and Pet once classes are created
    private Object parent;
    private Object[] pets;

    // TODO: Change this to Parent once class is created

    /**
     * Constructor to initialize player class.
     * @param parent - the parent of this player
     */
    public Player(Object parent) {
        score = 0;
        foodCount = 3;
        giftCount = 3;
        this.parent = parent;

        //TODO: How to assign Pets to Player?
    }

    /*
     * Getters
     */

    /**
     * Get the player's current score.
     * @author Josh
     * @return score
     */
    public int getScore() {
        return score;
    }

    /**
     * Get the current amount of food the player has.
     * @author Josh
     * @return food count
     */
    public int getFoodCount() {
        return foodCount;
    }

    /**
     *  Get the current number of gifts the player has.
     * @author Josh
     * @return gift count
     */
    public int getGiftCount() {
        return giftCount;
    }

    /**
     * Check if the player is authorized to play the game.
     * @author Josh
     * @return if the player is allowed to play
     */
    public boolean checkPlayAvailability() {
        return allowedPlay;
    }

    /*
     * Manipulation methods
     */

    /**
     * Increase the player's current score.
     * @author Josh
     * @param score - amount to increase score by
     * @throws Exception - when a programmer tries to add a negative score
     */
    public void addScore(int score) throws Exception {
        // TODO: Make Exception classes
        if (score < 0)
            throw new Exception("Cannot add negative score.");
        this.score += score;
    }

    /**
     * Decrease the player's current score.
     * @author Josh
     * @param score - amount to decrease score by
     * @throws Exception - when a programmer tries to decrease by a negative score
     */
    public void loseScore(int score) throws Exception {
        // TODO: Make Exception classes
        if (score < 0)
            throw new Exception("Cannot lose negative score.");
        this.score -= score;
        if (this.score < 0)
            this.score = 0;

    }

    // Note: I changed this from getFood to addFood, because we need to differentiate from the getter

    /**
     * Give the player more food.
     * @author Josh
     * @param foodCount - amount of food to give the player
     * @throws Exception - when a programmer tries to give the player negative food
     */
    public void addFood(int foodCount) throws Exception {
        // TODO: Make Exception classes
        if (foodCount < 0)
            throw new Exception("Cannot acquire negative food.");
        this.foodCount += foodCount;
    }

    // Note: I changed this from getGift to addGifts, because we need to differentiate from the getter

    /**
     * Give the player more gifts
     * @author Josh
     * @param giftCount - number of gifts to give
     * @throws Exception - when a programmer tries to give the player negative gifts
     */
    public void addGifts(int giftCount) throws Exception {
        // TODO: Make Exception classes
        if (giftCount < 0)
            throw new Exception("Cannot acquire negative gifts.");
        this.giftCount += giftCount;
    }

    /**
     * Consume food items
     * @author Josh
     * @param foodCount - amount of food to consume
     * @throws Exception - when programmer tries to consume negative food items
     * @throws Exception - if the programmer tries to consume more food than the player currently has
     */
    public void useFood(int foodCount) throws Exception {
        // TODO: Make Exception classes
        if (foodCount < 0)
            throw new Exception("Cannot consume negative food.");
        if (this.foodCount - foodCount < 0)
            throw new Exception("Not enough food.");
        this.foodCount -= foodCount;
    }

    /**
     * Give gift to Pet
     * @author Josh
     * @throws Exception - when Player has no gifts
     */
    public void useGift() throws Exception {
        // TODO: Make Exception classes
        if (giftCount <= 0)
            throw new Exception("No gifts in inventory.");
        giftCount--;
    }

    /**
     * Override the equals method to compare two Player objects
     * @author Minh
     * @param o - reference to the object to compare
     * @return if the two player instances are equal
     */
    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Player player)) return false;

        if (score != player.score) return false;
        if (foodCount != player.foodCount) return false;
        if (giftCount != player.giftCount) return false;
        return allowedPlay == player.allowedPlay;

        // TODO: skip this for now since we don't have the Parent and Pet classes
        //if (!parent.equals(player.parent)) return false;
        //return Arrays.equals(pets, player.pets);
    }

    /**
     * Save the Player data to persistent storage
     */
    public void savePlayer() {
        // TODO: Save player data
    }
}