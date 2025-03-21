
package ca.uwo.group69.pokepoor.data;
//import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;

class GameData {
    private String gameName;
    private String gameVersion;
    private String gameMode;
    private String gameDifficulty;
    private int numberSessions;
    private String gameStartTime;
    private String currentGameTime;

    // Getters and setters
    public String getGameName() {
        return gameName;
    }
    public void setGameName(String gameName) {
        this.gameName = gameName;
    }

    public String getGameVersion() {
        return gameVersion;
    }

    public void setGameVersion(String gameVersion) {
        this.gameVersion = gameVersion;
    }

    public String getGameMode() {
        return gameMode;
    }

    public void setGameMode(String gameMode) {
        this.gameMode = gameMode;
    }

    public String getGameDifficulty() {
        return gameDifficulty;
    }

    public void setGameDifficulty(String gameDifficulty) {
        this.gameDifficulty = gameDifficulty;
    }

    public int getNumberSessions() {
        return numberSessions;
    }

    public void setNumberSessions(int numberSessions) {
        this.numberSessions = numberSessions;
    }

    public String getGameStartTime() {
        return gameStartTime;
    }

    public void setGameStartTime(String gameStartTime) {
        this.gameStartTime = gameStartTime;
    }

    public String getCurrentGameTime() {
        return currentGameTime;
    }

    public void setCurrentGameTime(String currentGameTime) {
        this.currentGameTime = currentGameTime;
    }

    // Method to parse JSON into GameData object
    /*
    public static GameData fromJson(String json) throws IOException {
        ObjectMapper objectMapper = new ObjectMapper();
        return objectMapper.readValue(json, GameData.class);
    }
     */

    @Override
    public String toString() {
        return "GameData{" +
                "gameName='" + gameName + '\'' +
                ", gameVersion='" + gameVersion + '\'' +
                ", gameMode='" + gameMode + '\'' +
                ", gameDifficulty='" + gameDifficulty + '\'' +
                ", numberSessions=" + numberSessions +
                ", gameStartTime='" + gameStartTime + '\'' +
                ", currentGameTime='" + currentGameTime + '\'' +
                '}';
    }
}



