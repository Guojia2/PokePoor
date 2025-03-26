package ca.uwo.group69.pokepoor.data;

import ca.uwo.group69.pokepoor.data.enums.GameModes;
import java.time.LocalDateTime;


public class GameData {
    private String gameName;
    private float gameVersion = 0.1f;
    private GameModes gameMode;
    private int numberSessions = 0;
    private LocalDateTime startTime;
    private LocalDateTime currentTime;

    public GameData(String gameName, GameModes gameMode, LocalDateTime startTime) {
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

    public LocalDateTime getGameStartTime() {
        return startTime;
    }

    public void setGameStartTime(LocalDateTime newStartTime) {
        this.startTime = newStartTime;
    }

    public LocalDateTime getCurrentTime() {
        return currentTime;
    }

    public void setCurrentTime(LocalDateTime newCurrentTime) {
        this.currentTime = newCurrentTime;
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



