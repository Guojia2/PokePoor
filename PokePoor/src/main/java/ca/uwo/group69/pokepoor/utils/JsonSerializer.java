package ca.uwo.group69.pokepoor.utils;

import ca.uwo.group69.pokepoor.data.SaveData;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.*;


public class JsonSerializer {

    private final static String filePath = "";
    private final static Gson gson = new GsonBuilder().setPrettyPrinting().create();
    public static void writeToJson(SaveData saveData)  {
        try {
            FileWriter fileWriter = new FileWriter(filePath);
            gson.toJson(saveData, fileWriter);

        } catch (Exception e) {
            System.err.println("[JSON] Error when serializing data");
        }
    }

    public static SaveData readFromJson() {
        SaveData loadedData;
        try {
            FileReader fileReader = new FileReader(filePath);
            Reader reader = new BufferedReader(fileReader);
            loadedData = gson.fromJson(reader, SaveData.class);

        }
        catch (Exception e) {
            System.err.println("[JSON] Error when deserializing data. Returning null.");
            loadedData = null;

        }
        return loadedData;
    }
}
