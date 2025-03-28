package ca.uwo.group69.pokepoor.users;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class PetTest {

    // owner player of the pet
    public Player player = new Player(new Object()); // Parent class is a stub
    public Pet instance;

    @BeforeEach
    void setUp() throws IOException {
        instance = new Pet(player,"SQUIRTLE", ImageIO.read(new File("./src/main/java/ca/uwo/group69/pokepoor/res/squirtle.png")));
    }

    @AfterEach
    void tearDown() {
    }

    @Test
    void testAddHealth() throws IOException {
        System.out.println("addHealth()");
        int expected = 100;
        instance.addHealth(500);
        int actual = instance.getHealth();
        assertEquals(expected, actual);
    }

    @Test
    void useHealth() throws IOException {
        System.out.println("useHealth()");
        int expected = 80;
        instance.useHealth(20);
        int actual = instance.getHealth();
        assertEquals(expected, actual);
    }

    @Test
    void addHappiness() throws IOException {
        System.out.println("addHappiness()");
        int expected = 100;
        instance.addHappiness(500);
        int actual = instance.getHappiness();
        assertEquals(expected, actual);
    }

    @Test
    void useHappiness() throws IOException {
        System.out.println("useHappiness()");
        int expected = 80;
        instance.useHappiness(20);
        int actual = instance.getHappiness();
        assertEquals(expected, actual);
    }

    @Test
    void addFullness() throws IOException {
        System.out.println("addFullness()");
        int expected = 100;
        instance.addFullness(500);
        int actual = instance.getFullness();
        assertEquals(expected, actual);
    }

    @Test
    void useFullness() throws IOException {
        System.out.println("useFullness()");
        int expected = 80;
        instance.useFullness(20);
        int actual = instance.getFullness();
        assertEquals(expected, actual);
    }

    @Test
    void addSleep() throws IOException {
        System.out.println("addSleep()");
        int expected = 100;
        instance.addSleep(500);
        int actual = instance.getSleep();
        assertEquals(expected, actual);
    }

    @Test
    void useSleep() throws IOException {
        System.out.println("useSleep()");
        int expected = 0;
        instance.useSleep(100);
        int actual = instance.getSleep();
        assertEquals(expected, actual);
        // test if health penalty of 10 is implemented
        expected = 90;
        actual = instance.getHealth();
        assertEquals(expected, actual);

    }
    
    @Test
    void getHealth() throws IOException {
        System.out.println("getHealth()");
        int expected = 100;
        int actual = instance.getHealth();
        assertEquals(expected, actual);
    }

    @Test
    void getHappiness() throws IOException {
        System.out.println("getHappiness()");
        int expected = 100;
        int actual = instance.getHappiness();
        assertEquals(expected, actual);
    }

    @Test
    void getFullness() throws IOException {
        System.out.println("getFullness()");
        int expected = 100;
        int actual = instance.getFullness();
        assertEquals(expected, actual);
    }

    @Test
    void getSleep() {
        System.out.println("getSleep()");
        int expected = 100;
        int actual = instance.getSleep();
        assertEquals(expected, actual);
    }

    @Test
    void getType() throws IOException {
        System.out.println("getType()");
        // check Bulbasaur type
        instance = new Pet(player,"BULBASAUR", ImageIO.read(new File("./src/main/java/ca/uwo/group69/pokepoor/res/bulbasaur.png")));
        String expected = "BULBASAUR";
        String actual = instance.getType();
        assertEquals(expected, actual);
        // check Squirtle type
        instance = new Pet(player,"SQUIRTLE", ImageIO.read(new File("./src/main/java/ca/uwo/group69/pokepoor/res/squirtle.png")));
        expected = "SQUIRTLE";
        actual = instance.getType();
        assertEquals(expected, actual);
        // check Charmander type
        instance = new Pet(player,"CHARMANDER", ImageIO.read(new File("./src/main/java/ca/uwo/group69/pokepoor/res/charmander.png")));
        expected = "CHARMANDER";
        actual = instance.getType();
        assertEquals(expected, actual);

    }

    @Test
    void getState() {
        // Test Normal State
        System.out.println("getState()");
        String expected = "NORMAL";
        String actual = instance.getState();
        assertEquals(expected, actual);
        // Test Sleeping, Hungry, and Angry States
        instance.useSleep(110);
        instance.useFullness(110);
        instance.useHappiness(110);

        // Test sleeping
        expected = "SLEEPING";
        actual = instance.getState();
        assertEquals(expected, actual);

        // Sleep restored, test hungry
        instance.addSleep(100);
        expected = "HUNGRY";
        actual = instance.getState();
        assertEquals(expected, actual);

        // Fullness restored, test angry
        instance.addFullness(1);
        expected = "ANGRY";
        actual = instance.getState();
        assertEquals(expected, actual);

        // Happiness restored, test normal
        instance.addHappiness(50);
        expected = "NORMAL";
        actual = instance.getState();
        assertEquals(expected, actual);

        // Test Dead State
        instance.useHealth(100);
        expected = "DEAD";
        actual = instance.getState();
        assertEquals(expected, actual);
    }

    @Test
    void getPlayer() {
        System.out.println("getPlayer()");
        Player expected = instance.getPlayer();
        Player actual = player;
        assertEquals(expected, actual);
    }

    @Test
    void checkUnder25() {
        System.out.println("checkUnder25()");
        boolean expected = false;
        boolean actual = instance.healthWarn;
        assertEquals(expected, actual);

        expected = true;
        instance.useHealth(80);
        instance.checkUnder25();
        actual = instance.healthWarn;
        assertEquals(expected, actual);

    }
}