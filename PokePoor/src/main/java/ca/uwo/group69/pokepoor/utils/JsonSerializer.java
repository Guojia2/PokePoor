/**
 * JsonSerializer.java
 * This class is responsible for serializing and deserializing Parent objects to and from JSON files.
 * This class uses the Gson library to serialize and deserialize the Parent objects.
 * The Gson library is a Java library that can be used to convert Java Objects into their JSON representation.
 * It can also be used to convert a JSON string to an equivalent Java object.
 * @author Minh
 * @version 1.0
 */

package ca.uwo.group69.pokepoor.utils;

import ca.uwo.group69.pokepoor.data.users.Parent;
import ca.uwo.group69.pokepoor.data.users.Player;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.*;

public class JsonSerializer {
    // Create a Gson object to serialize and deserialize Parent objects
    private final static Gson gson = new GsonBuilder().setPrettyPrinting().create();

    /**
     * This method writes the Parent object to a JSON file.
     * @param Parent - the Parent object to be written to the JSON file
     * @param filePath - the path to the JSON file
     */
    public static void writeToJson(Parent Parent, String filePath)  {
        try {
            FileWriter fileWriter = new FileWriter(filePath);
            gson.toJson(Parent, fileWriter);
            fileWriter.close();

        } catch (Exception e) {
            System.err.println("[JSON] Error when serializing data");
        }
    }

    /**
     * This method reads the Parent object from a JSON file.
     * @param filePath - the path to the JSON file
     * @return the Parent object read from the JSON file
     */
    public static Parent readFromJson(String filePath) {
        Parent loadedData;
        try {
            FileReader fileReader = new FileReader(filePath);
            Reader reader = new BufferedReader(fileReader);
            loadedData = gson.fromJson(reader, Parent.class);

            // For each player. If the player is not null, reasemble the pet sprite
            for (Player player : loadedData.getPlayers()) {
                if (player == null) continue;
                player.getPet().reAssembleSprites();
            }
            fileReader.close();
        }
        catch (Exception e) {
            System.err.println("[JSON] Error when deserializing data. Returning null.");
            loadedData = null;

        }
        return loadedData;
    }
}
