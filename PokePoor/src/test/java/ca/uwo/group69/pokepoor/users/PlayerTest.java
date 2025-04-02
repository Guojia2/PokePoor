package ca.uwo.group69.pokepoor.users;

import ca.uwo.group69.pokepoor.data.enums.inventory.FoodType;
import ca.uwo.group69.pokepoor.data.enums.inventory.GiftType;
import ca.uwo.group69.pokepoor.data.enums.pet.PetType;
import ca.uwo.group69.pokepoor.data.inventory.InventoryItem;
import ca.uwo.group69.pokepoor.data.users.Player;
import org.junit.jupiter.api.Test;

import java.time.Instant;

import static org.junit.jupiter.api.Assertions.*;

class PlayerTest {

    // TODO: Test with parent class once parent class is created
    private final Player player = new Player();

    @Test
    void getScore() throws Exception {
        System.out.println("getScore()");
        player.addScore(3);
        int expected = 3;
        int actual = player.getScore();
        assertEquals(expected, actual);
    }

    @Test
    void getFoodCount() {
        System.out.println("getFoodCount()");
        int expected = 3; // default is 3
        int actual = player.getFoodCount();
        assertEquals(expected, actual);

    }

    @Test
    void getGiftCount() {
        System.out.println("getGiftCount()");
        int expected = 3; // default is 3
        int actual = player.getGiftCount();
        assertEquals(expected, actual);
    }

    @Test
    void getInventoryItems() {
        System.out.println("getInventoryItems()");
        InventoryItem item = new InventoryItem(1, GiftType.BRUSH, null);
        player.addInventoryItem(item);

        assertEquals(player.getInventoryItems()[0], item);
    }

    @Test
    void getPet() {
        System.out.println("getPet()");
        assertNull(player.getPet()); // get pet not null
        player.addPet(PetType.CHARIZARD);
        assertNotNull(player.getPet()); // get pet not null
    }

    @Test
    void addScore() throws Exception {
        System.out.println("addScore()");
        int expected = 100;
        player.addScore(100);
        int actual = player.getScore();
        assertEquals(expected, actual);
    }

    @Test
    void loseScore() throws Exception {
        System.out.println("addScore()");
        int expected = 0;
        player.loseScore(1000);
        int actual = player.getScore();
        assertEquals(expected, actual);
    }

    @Test
    void addFood() throws Exception {
        System.out.println("addFood()");
        int expected = 1003; // initial food count is 3
        player.addFood(1000);
        int actual = player.getFoodCount();
        assertEquals(expected, actual);
    }

    @Test
    void addGifts() throws Exception {
        System.out.println("addGifts()");
        int expected = 1003; // initial food count is 3
        player.addGifts(1000);
        int actual = player.getGiftCount();
        assertEquals(expected, actual);
    }

    @Test
    void addPet() {
        System.out.println("addPet()");
        assertNull(player.getPet()); // null when no pet
        player.addPet(PetType.CHARIZARD);
        assertNotNull(player.getPet()); // not null after adding pet
    }

    @Test
    void removePet() {
        System.out.println("removePet()");
        player.addPet(PetType.CHARIZARD);
        assertNotNull(player.getPet()); // not null after adding pet
        player.removePet();
        assertNull(player.getPet()); // null after removing pet
    }

    @Test
    void addInventoryItem() {
        System.out.println("addInventoryItem()");
        InventoryItem item = new InventoryItem(11, null, FoodType.APPLE);
        assertNull(player.getInventoryItems()[0]); // first item
        player.addInventoryItem(item);
        assertNotNull(player.getInventoryItems()[0]); // first item
    }

    @Test
    void removeInventoryItem() {
        System.out.println("removeInventoryItem()");
        InventoryItem addItem = new InventoryItem(3, null, FoodType.APPLE);
        player.addInventoryItem(addItem);
        assertNotNull(player.getInventoryItems()[0]); // first item
        InventoryItem removeItem = new InventoryItem(3, null, FoodType.APPLE);
        player.removeInventoryItem(removeItem);
        assertNull(player.getInventoryItems()[0]); // first item
    }

    @Test
    void useFood() {
        System.out.println("useFood()");

        assertThrows(Exception.class, () -> {
            player.useFood(1000);
        });
    }

    @Test
    void useGift() {
        System.out.println("useFood()");

        assertThrows(Exception.class, () -> {
            player.useFood(1000);
        });
    }

    @Test
    void updateCurrentTime() {
        System.out.println("updateCurrentTime()");
        System.out.println(player.startTime);
        player.updateCurrentTime(Instant.now().getEpochSecond());
        long expected = player.currentTime - player.startTime;
        long actual = player.calculateTimePlayed();
        assertEquals(expected, actual);

    }

    @Test
    void calculateTimePlayed() {
        System.out.println("calculateTimePlayed()");
        player.updateCurrentTime(Instant.now().getEpochSecond());
        long expected = player.currentTime - player.startTime;
        long actual = player.calculateTimePlayed();
        assertEquals(expected, actual);
    }

}

