package ca.uwo.group69.pokepoor.users;

import ca.uwo.group69.pokepoor.data.enums.pet.PetType;
import ca.uwo.group69.pokepoor.data.users.Pet;
import ca.uwo.group69.pokepoor.data.users.Player;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class PetTest {

    // owner player of the pet
    private final Player player = new Player();
    public Pet instance;
    BufferedImage sprite = ImageIO.read(new File("./src/main/java/ca/uwo/group69/pokepoor/res/Gravestone.png"));

    PetTest() throws IOException {
    }

    @BeforeEach
    void setUp() throws IOException {
        instance = new Pet(PetType.CHARIZARD, sprite);
    }

    @Test
    void testAddHealth() {
        System.out.println("addHealth()");
        int expected = instance.max_health;
        instance.addHealth(500);
        int actual = instance.getHealth();
        assertEquals(expected, actual);
    }

    @Test
    void useHealth() {
        System.out.println("useHealth()");
        int expected = instance.max_health - 20;
        instance.useHealth(20);
        int actual = instance.getHealth();
        assertEquals(expected, actual);
    }

    @Test
    void addHappiness() {
        System.out.println("addHappiness()");
        int expected = instance.max_happiness;
        instance.addHappiness(500);
        int actual = instance.getHappiness();
        assertEquals(expected, actual);
    }

    @Test
    void useHappiness() {
        System.out.println("useHappiness()");
        int expected = instance.max_happiness - 20;
        instance.useHappiness(20);
        int actual = instance.getHappiness();
        assertEquals(expected, actual);
    }

    @Test
    void addFullness() {
        System.out.println("addFullness()");
        int expected = instance.max_fullness;
        instance.addFullness(500);
        int actual = instance.getFullness();
        assertEquals(expected, actual);
    }

    @Test
    void useFullness() {
        System.out.println("useFullness()");
        int expected = instance.max_fullness - 20;
        instance.useFullness(20);
        int actual = instance.getFullness();
        assertEquals(expected, actual);
    }

    @Test
    void addSleep() {
        System.out.println("addSleep()");
        int expected = instance.max_sleep;
        instance.addSleep(500);
        int actual = instance.getSleep();
        assertEquals(expected, actual);
    }

    @Test
    void useSleep() {
        System.out.println("useSleep()");
        int expected = 0;
        instance.useSleep(instance.max_sleep);
        int actual = instance.getSleep();
        assertEquals(expected, actual);
        // test if health penalty of 10 is implemented
        expected = instance.max_health - Pet.HEALTH_PENALTY;
        actual = instance.getHealth();
        assertEquals(expected, actual);

    }

    @Test
    void getHealth() {
        System.out.println("getHealth()");
        int expected = instance.max_health;
        int actual = instance.getHealth();
        assertEquals(expected, actual);
    }

    @Test
    void getHappiness() {
        System.out.println("getHappiness()");
        int expected = instance.max_happiness;
        int actual = instance.getHappiness();
        assertEquals(expected, actual);
    }

    @Test
    void getFullness() {
        System.out.println("getFullness()");
        int expected = instance.max_fullness;
        int actual = instance.getFullness();
        assertEquals(expected, actual);
    }

    @Test
    void getSleep() {
        System.out.println("getSleep()");
        int expected = instance.max_sleep;
        int actual = instance.getSleep();
        assertEquals(expected, actual);
    }

    @Test
    void getType() throws IOException {
        System.out.println("getType()");
        // check Bulbasaur type
        instance = new Pet(PetType.CHARIZARD, sprite);
        String expected = "CHARIZARD";
        String actual = instance.getType();
        assertEquals(expected, actual);
        // check Squirtle type
        instance = new Pet(PetType.MIKU, sprite);
        expected = "MIKU";
        actual = instance.getType();
        assertEquals(expected, actual);
        // check Charmander type
        instance = new Pet(PetType.CERBERUS, sprite);
        expected = "CERBERUS";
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
        instance.useSleep(instance.max_sleep);
        instance.useFullness(instance.max_fullness);
        instance.useHappiness(instance.max_happiness);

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