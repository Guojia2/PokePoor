/**
 * Store and manipulate player information including score, inventory, pets, and its parent.
 * @author Josh
 * @version 1.0
 * @see "Pet, Parent classes"
 */

package ca.uwo.group69.pokepoor.data.users;

import ca.uwo.group69.pokepoor.data.enums.pet.PetType;
import ca.uwo.group69.pokepoor.data.inventory.InventoryItem;

import java.io.IOException;
import java.time.Instant;

public class Player {

    private static final int SECONDS_IN_DAY = 86400;
    private int score;
    private int foodCount;
    private int giftCount;
    public final long startTime;
    public long currentTime;


    // TODO: Change this to Parent and Pet once classes are created
    protected Parent parent;
    private Pet pet;
    private InventoryItem[] inventoryItems;

    // TODO: Change this to Parent once class is created

    /**
     * Constructor to initialize player class.
     */
    public Player() {
        this.score = 0;
        this.foodCount = 3;
        this.giftCount = 3;


        this.startTime = Instant.now().getEpochSecond() % 60;
        this.currentTime = startTime;

        this.inventoryItems = new InventoryItem[10]; // inventory has 10 item types allowed

        // no pets at first
        pet = null;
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
     * Get the player's inventory items.
     * @author Minh
     * @return inventory items
     */
    public InventoryItem[] getInventoryItems() {
        return inventoryItems;
    }

    /**
     * Get the Pet of the player's currently selected game session.
     * @return Player's pet
     */
    public Pet getPet() { return pet; }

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
     * Add a pet to the player
     * @author Minh
     * @param petType - type of pet to add
     * @throws RuntimeException - when the player already has a pet
     */
    public void addPet(PetType petType) throws RuntimeException {
        if (pet != null) {
            throw new RuntimeException("Player already has a pet.");
        }
        try {
            this.pet = new Pet(petType, null);
        }
        catch (IOException e) {
            throw new RuntimeException("Error creating pet: " + e.getMessage());
        }
        catch (IllegalArgumentException e) {
            throw new RuntimeException("Error creating pet: " + e.getMessage());
        }
    }

    /**
     * Remove the pet from the player
     * @author Minh
     * @throws RuntimeException - when the player has no pet
     */
    public void removePet() throws RuntimeException {
        if (pet == null) {
            throw new RuntimeException("Player has no pet.");
        }
        this.pet = null;
    }

    /**
     * Add an item to the player's inventory
     * @author Minh
     * @param item - item to add
     * @throws RuntimeException - when the player has no space in their inventory
     */
    public void addInventoryItem(InventoryItem item) throws RuntimeException {
        // Check if the inventory already has that item type, if so, add quantity
        for (InventoryItem inventoryItem : inventoryItems) {
            if (item.equals(inventoryItem)) {
                inventoryItem.setQuantity(inventoryItem.getQuantity() + item.getQuantity());
                return;
            }
        }

        // Add the item to the inventory if there is space
        for (int i = 0; i < inventoryItems.length; i++) {
            if (inventoryItems[i] == null) {
                inventoryItems[i] = item;
                return;
            }
        }

        // If no space is available, throw an exception
        throw new RuntimeException("No space in inventory.");
    }

    /**
     * Remove an item from the player's inventory
     * @author Minh
     * @param item - item to remove
     * @throws RuntimeException - when the player has no such item in their inventory
     */
    public void removeInventoryItem(InventoryItem item) throws RuntimeException {
        for (int i = 0; i < inventoryItems.length; i++) {
            if (inventoryItems[i] != null && inventoryItems[i].equals(item)) {
                inventoryItems[i].setQuantity(inventoryItems[i].getQuantity() - item.getQuantity());
                if (inventoryItems[i].getQuantity() <= 0) {
                    inventoryItems[i] = null;
                }
                return;
            }
        }
        throw new RuntimeException("No such item in inventory.");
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
     * Update the current time of the game
     * @author Minh
     */
    public void updateCurrentTime(long currentTime) {
        this.currentTime = currentTime;
    }

    /**
     * Calculate the time played for the player
     * @author Minh
     */
    public long calculateTimePlayed() {
        return currentTime - startTime;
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
        if (startTime != player.startTime) return false;
        if (currentTime != player.currentTime) return false;

        // Compare pet
        if (pet == null && player.pet != null) return false;
        if (pet != null && !pet.equals(player.pet)) return false;

        // Compare inventory items
        for (int i = 0; i < inventoryItems.length; i++) {
            if (inventoryItems[i] == null && player.inventoryItems[i] != null) return false;
            if (inventoryItems[i] != null && !inventoryItems[i].equals(player.inventoryItems[i])) return false;
        }
        return true;
        // TODO: skip this for now since we don't have the Parent and Pet classes
        //return Arrays.equals(pets, player.pets);
    }
}