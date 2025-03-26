package ca.uwo.group69.pokepoor.utils;

import ca.uwo.group69.pokepoor.data.SaveData;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.*;


public class JsonSerializer {
    private final static Gson gson = new GsonBuilder().setPrettyPrinting().create();

    public static void writeToJson(SaveData saveData, String filePath)  {
        try {
            FileWriter fileWriter = new FileWriter(filePath);
            gson.toJson(saveData, fileWriter);
            fileWriter.close();

        } catch (Exception e) {
            System.err.println("[JSON] Error when serializing data");
        }
    }

    public static SaveData readFromJson(String filePath) {
        SaveData loadedData;
        try {
            FileReader fileReader = new FileReader(filePath);
            Reader reader = new BufferedReader(fileReader);
            loadedData = gson.fromJson(reader, SaveData.class);
            fileReader.close();
        }
        catch (Exception e) {
            System.err.println("[JSON] Error when deserializing data. Returning null.");
            loadedData = null;

        }

        return loadedData;
    }
}
