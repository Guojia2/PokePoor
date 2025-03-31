package ca.uwo.group69.pokepoor.users;

import ca.uwo.group69.pokepoor.data.users.Parent;
import ca.uwo.group69.pokepoor.data.users.Player;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ParentTest {

    Parent parent = new Parent("QWERTY");

    @BeforeEach
    void setUp() {
    }

    @AfterEach
    void tearDown() {
    }

    @Test
    void getAccessPassword() {
        System.out.println("getAccessPassword()");
        String expected = "QWERTY";
        String actual = parent.getAccessPassword();
        assertEquals(expected,actual);
    }

    @Test
    void setAccessPassword() {
        System.out.println("setAccessPassword()");
        String expected = "ABCD";
        parent.setAccessPassword("ABCD");
        String actual = parent.getAccessPassword();
        assertEquals(expected,actual);
    }

    @Test
    void getTimeLimit() {
        System.out.println("getTimeLimit()");
        parent.setTimeLimit(0, 60); // allowed to play only from 12:00 am to 1:00 am
        assertEquals(0, parent.getTimeLimit()[0]);
        assertEquals(60, parent.getTimeLimit()[1]);
    }

    @Test
    void setTimeLimit() {
        System.out.println("setTimeLimit()");
        parent.setTimeLimit(0, 60); // allowed to play only from 12:00 am to 1:00 am
        assertEquals(0, parent.getTimeLimit()[0]);
        assertEquals(60, parent.getTimeLimit()[1]);
    }

    @Test
    void setTimeLimitOff() {
        System.out.println("setTimeLimitOff()");
        parent.setTimeLimitOff(); // can't get time limit after turning it off
        assertThrows(IllegalStateException.class, () -> { parent.getTimeLimit();});

    }

    @Test
    void getTotalTimePlayed() {
        System.out.println("getTotalTimePlayed()");
        Player player1 = new Player();
        parent.addPlayer(player1);
        Player player2 = new Player();
        parent.addPlayer(player2);
        long expected = 0;
        for (int i = 0; i < parent.getPlayerCount(); i++) {
            expected += parent.getPlayers().get(i).calculateTimePlayed();
        }
        parent.updateTotalTimePlayed();
        long actual = parent.getTotalTimePlayed();
        assertEquals(expected, actual);
    }

    @Test
    void updateTotalTimePlayed() {
        System.out.println("updateTotalTimePlayed()");
        Player player1 = new Player();
        parent.addPlayer(player1);
        Player player2 = new Player();
        parent.addPlayer(player2);
        long expected = 0;
        for (int i = 0; i < parent.getPlayerCount(); i++) {
            expected += parent.getPlayers().get(i).calculateTimePlayed();
        }
        parent.updateTotalTimePlayed();
        long actual = parent.getTotalTimePlayed();
        assertEquals(expected, actual);
    }

    @Test
    void getPlayerCount() {
        System.out.println("getPlayerCount()");
        Player player1 = new Player();
        parent.addPlayer(player1);
        Player player2 = new Player();
        parent.addPlayer(player2);

        int expected = 2;
        int actual = parent.getPlayerCount();

        assertEquals(expected, actual);
    }

    @Test
    void updatePlayerCount() {
        System.out.println("updatePlayerCount()");
        Player player1 = new Player();
        parent.addPlayer(player1);
        Player player2 = new Player();
        parent.addPlayer(player2);

        int expected = 2;
        parent.updatePlayerCount();
        int actual = parent.getPlayerCount();

        assertEquals(expected, actual);
    }

    @Test
    void addPlayer() {
        System.out.println("updatePlayerCount()");
        Player player1 = new Player();
        parent.addPlayer(player1);
        assertEquals(player1, parent.getPlayer(player1));
    }

    @Test
    void removePlayer() {
        System.out.println("removePlayer()");
        Player player1 = new Player();
        parent.addPlayer(player1);
        parent.removePlayer(player1);
        assertEquals(0, parent.getPlayerCount());
    }

    @Test
    void getPlayer() {
        System.out.println("getPlayer()");
        Player player1 = new Player();
        parent.addPlayer(player1);
        assertEquals(player1, parent.getPlayer(player1));
    }

    @Test
    void getPlayers() {
        System.out.println("getPlayers()");
        Player player1 = new Player();
        parent.addPlayer(player1);
        assertEquals(player1, parent.getPlayers().getFirst());
    }
}