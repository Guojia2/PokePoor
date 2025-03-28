package ca.uwo.group69.pokepoor.data;

import ca.uwo.group69.pokepoor.users.Player;

public class SaveData {
    private Player playerDataInstance;
    private GameData gameDataInstance;

    public SaveData(Player playerData, GameData gameData) {
        this.playerDataInstance = playerData;
        this.gameDataInstance = gameData;
    }

    // TODO: Implement the following methods
    public void resetPlayer() {}

    public void resetGame() {}

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SaveData saveData)) {
            return false;
        }
        return playerDataInstance.equals(saveData.playerDataInstance) && gameDataInstance.equals(saveData.gameDataInstance);
    }

}
