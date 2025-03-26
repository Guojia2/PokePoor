package ca.uwo.group69.pokepoor.data;

import ca.uwo.group69.pokepoor.users.Player;

public class SaveData {
    private Player playerDataInstance;
    private GameData gameDataInstance;

    public SaveData(Player playerData, GameData gameData) {
        this.playerDataInstance = playerData;
        this.gameDataInstance = gameData;
    }

    public void resetPlayer() {}

    public void resetGame() {}
}
