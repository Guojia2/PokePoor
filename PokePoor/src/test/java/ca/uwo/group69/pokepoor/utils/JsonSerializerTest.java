package ca.uwo.group69.pokepoor.utils;

import ca.uwo.group69.pokepoor.data.GameData;
import ca.uwo.group69.pokepoor.data.SaveData;
import ca.uwo.group69.pokepoor.data.enums.GameModes;
import ca.uwo.group69.pokepoor.users.Player;

import org.junit.jupiter.api.Test;

import java.time.Instant;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class JsonSerializerTest {
    private static final String filePathWrite = "src/test/saves/jsonTestWrite.json";
    private static final String filePathRead = "src/test/saves/jsonTestRead.json";

    @Test
    public void readFromJson() {
        // Mock the SaveData object
        // Start with the mockup of the player object
        Player player = new Player(null);

        try {
            player.addScore(300);
            player.addFood(5);
            player.addGifts(3);
        }
        catch (Exception e) {
            System.err.println("[JSON] Error when setting up player object");
        }

        GameData gameData = new GameData("testGame", GameModes.SINGLEPLAYER, 1743018400);

        SaveData saveData = new SaveData(player, gameData);

        // Check if the SaveData object is the same as the one read from the JSON file
        assertEquals(saveData, JsonSerializer.readFromJson(filePathRead));
    }

    @Test
    public void combinedReadWrite() {
        // Mock the SaveData object
        // Start with the mockup of the player object
        Player player = new Player(null);

        try {
            player.addScore(900);
            player.addFood(2);
            player.addGifts(1);
        }
        catch (Exception e) {
            System.err.println("[JSON] Error when setting up player object");
        }

        GameData gameData = new GameData("testGame", GameModes.SINGLEPLAYER, Instant.now().getEpochSecond());

        SaveData saveData = new SaveData(player, gameData);

        // Write the SaveData object to a JSON file
        JsonSerializer.writeToJson(saveData, filePathWrite);

        // Read the JSON file and check if the SaveData object is the same as the one written to the file
        assertEquals(saveData, JsonSerializer.readFromJson(filePathWrite));
    }

    @Test
    public void writeToJson() {
        // Mock the SaveData object
        Player player = new Player(null);

        try {
            player.addScore(500);
            player.addFood(10);
            player.addGifts(5);
        } catch (Exception e) {
            System.err.println("[JSON] Error when setting up player object");
        }

        GameData gameData = new GameData("testGame", GameModes.SINGLEPLAYER, Instant.now().getEpochSecond());

        SaveData saveData = new SaveData(player, gameData);

        // Write the SaveData object to a JSON file
        JsonSerializer.writeToJson(saveData, filePathWrite);

        // Read the JSON file and check if the SaveData object is the same as the one written to the file
        SaveData readData = JsonSerializer.readFromJson(filePathWrite);
        assertEquals(saveData, readData);
    }

    @Test
    public void readFromJsonInvalidFile() {
        SaveData saveData = JsonSerializer.readFromJson("invalid/path/to/file.json");
        assertNull(saveData);
    }
}