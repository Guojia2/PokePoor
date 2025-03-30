package ca.uwo.group69.pokepoor.users;

import ca.uwo.group69.pokepoor.data.users.Player;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PlayerTest {

    // TODO: Test with parent class once parent class is created
    private final Player player = new Player(new Object());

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
    void checkPlayAvailability() {
        System.out.println("checkPlayAvailability()");
        boolean expected = true;
        boolean actual = player.checkPlayAvailability();
        assertEquals(expected, actual);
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

}

