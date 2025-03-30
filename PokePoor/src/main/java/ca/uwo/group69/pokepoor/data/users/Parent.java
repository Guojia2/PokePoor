package ca.uwo.group69.pokepoor.data.users;

import java.util.List;

public class Parent {
    private String accessPassword;
    private boolean limitSet;
    private int timeLimit;
    private int playerCount;
    private final List<Player> players;
    private long totalTimePlayed;

    /**
     * Constructor to initialize parent class.
     * @param accessPassword - password to access the parental controls
     */
    public Parent(String accessPassword) {
        this.accessPassword = accessPassword;
        this.limitSet = false;
        this.timeLimit = -1;
        this.totalTimePlayed = 0;
        this.playerCount = 0;
        players = new java.util.ArrayList<>();
    }

    /**
     * Get the access password.
     * @return access password
     */
    public String getAccessPassword() {
        return accessPassword;
    }

    /**
     * Set the access password.
     * @param accessPassword - new access password
     */
    public void setAccessPassword(String accessPassword) {
        this.accessPassword = accessPassword;
    }

    /**
     * Get the time limit.
     * @return time limit
     */
    public int getTimeLimit() throws IllegalStateException {
        if (limitSet) {
            return timeLimit;
        } else {
            throw new IllegalStateException("Time limit not set.");
        }
    }

    /**
     * Set the time limit.
     * @param timeLimit - new time limit
     */
    public void setTimeLimit(int timeLimit) {
        this.timeLimit = timeLimit;
        this.limitSet = true;
    }

    /**
     * Get the total time played.
     * @return total time played
     */
    public long getTotalTimePlayed() {
        return totalTimePlayed;
    }

    /**
     * Update the total time played
     * Iterate through all player instances and sum their time played
     */
    public void updateTotalTimePlayed() {
        totalTimePlayed = 0;
        for (Player player : players) {
            totalTimePlayed += player.calculateTimePlayed();
        }
    }

    /**
     * Get the player count.
     * @return player count
     */
    public int getPlayerCount() {
        return playerCount;
    }

    /**
     * Set the player count.
     */
    public void updatePlayerCount() {
        playerCount = players.size();
    }

    /**
     * Add a player to the list of players.
     * @param player - player to be added
     */
    public void addPlayer(Player player) {
        players.add(player);
        updatePlayerCount();
        updateTotalTimePlayed();
    }

    /**
     * Remove a player from the list of players.
     * @param player - player to be removed
     */
    public void removePlayer(Player player) {
        if (players.remove(player)) {
            updatePlayerCount();
            updateTotalTimePlayed();
            System.out.println("Player removed successfully.");
        }
        else {
            System.out.println("Player not found.");
        }
    }

    /**
     * Get a specified player from the list of players.
     * @param player - player to be retrieved
     */
    public Player getPlayer(Player player) {
        for (Player p : players) {
            if (p.equals(player)) {
                return p;
            }
        }
        return null;
    }

    /**
     * Get the list of players.
     * @return list of players
     */
    public List<Player> getPlayers() {
        return players;
    }
}