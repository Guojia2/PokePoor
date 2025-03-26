package ca.uwo.group69.pokepoor.data;

import ca.uwo.group69.pokepoor.data.enums.GameModes;
import java.time.LocalDateTime;


public class GameData {
    private String gameName;
    private float gameVersion = 0.1f;
    private GameModes gameMode;
    private int numberSessions = 0;
    private long startTime;
    private long currentTime;

    public GameData(String gameName, GameModes gameMode, long startTime) {
        this.gameName = gameName;
        this.gameMode = gameMode;
        this.startTime = startTime;
    }

    // Getters and setters
    public String getGameName() {
        return gameName;
    }

    public void setGameName(String gameName) {
        this.gameName = gameName;
    }

    public float getGameVersion() {
        return gameVersion;
    }

    public void setGameVersion(float gameVersion) {
        this.gameVersion = gameVersion;
    }

    public GameModes getGameMode() {
        return gameMode;
    }

    public void setGameMode(GameModes gameMode) {
        this.gameMode = gameMode;
    }

    public int getNumberSessions() {
        return numberSessions;
    }

    public void setNumberSessions(int numberSessions) {
        this.numberSessions = numberSessions;
    }

    public long getGameStartTime() {
        return startTime;
    }

    public void setGameStartTime(long newStartTime) {
        this.startTime = newStartTime;
    }

    public long getCurrentTime() {
        return currentTime;
    }

    public void setCurrentTime(long newCurrentTime) {
        this.currentTime = newCurrentTime;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof GameData gameData)) return false;

        if (Float.compare(gameData.gameVersion, gameVersion) != 0) return false;
        if (numberSessions != gameData.numberSessions) return false;
        if (startTime != gameData.startTime) return false;
        if (currentTime != gameData.currentTime) return false;
        if (!gameName.equals(gameData.gameName)) return false;
        return gameMode == gameData.gameMode;
    }

    @Override
    public String toString() {
        return "GameData{" +
                "gameName='" + gameName + '\'' +
                ", gameVersion='" + gameVersion + '\'' +
                ", gameMode='" + gameMode + '\'' +
                ", numberSessions=" + numberSessions +
                ", gameStartTime='" + startTime + '\'' +
                ", currentGameTime='" + currentTime + '\'' +
                '}';
    }
}



