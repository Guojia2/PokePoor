package ca.uwo.group69.pokepoor.utils;

import ca.uwo.group69.pokepoor.data.GameData;
import ca.uwo.group69.pokepoor.data.SaveData;
import ca.uwo.group69.pokepoor.data.enums.GameModes;
import ca.uwo.group69.pokepoor.users.Player;

import org.junit.jupiter.api.Test;

import java.time.Instant;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class JsonSerializerTest {
    private static final String filePathWrite = "saves/jsonTestWrite.json";
    private static final String filePathRead = "saves/jsonTestRead.json";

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
    public void writeToJson() {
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
        JsonSerializer.writeToJson(saveData, filePathWrite);

        // Read the JSON file and check if the SaveData object is the same as the one written to the file
        assertEquals(saveData, JsonSerializer.readFromJson(filePathWrite));
    }



}
