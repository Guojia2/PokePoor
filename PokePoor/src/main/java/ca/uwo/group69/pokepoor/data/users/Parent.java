package ca.uwo.group69.pokepoor.data.users;

import java.util.Calendar;
import java.util.List;

public class Parent {
    private String accessPassword;
    private boolean limitSet;
    private int[] timeLimit = new int[2];
    private int playerCount;
    private final Player[] players;
    private long totalTimePlayed;
    private boolean allowedPlay;


    /**
     * Constructor to initialize parent class.
     * @param accessPassword - password to access the parental controls
     */
    public Parent(String accessPassword) {
        this.accessPassword = accessPassword;
        this.limitSet = false;
        this.totalTimePlayed = 0;
        this.playerCount = 0;
        players = new Player[3];
        this.allowedPlay = true;

        // move this to MainMenu
//        Calendar now = Calendar.getInstance();
//        int hour = now.get(Calendar.HOUR_OF_DAY);
//        int minute = now.get(Calendar.MINUTE);
//        this.startTime = ((hour * 60) + minute);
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
    public int[] getTimeLimit() throws IllegalStateException {
        if (limitSet) {
            return timeLimit;
        } else {
            throw new IllegalStateException("Time limit not set.");
        }
    }

    /**
     * Set the time limit.
     * @param startTime - new time limit
     * @param endTime - new time limit
     */
    public void setTimeLimit(int startTime, int endTime) {
        this.timeLimit[0] = startTime;
        this.timeLimit[1] = endTime;
        this.limitSet = true;
    }

    /**
     * Turn off the time limit
     */
    public void setTimeLimitOff() {
        this.limitSet = false;
    }

    /**
     * Turn off the time limit
     */
    public void checkPlayAllowed(long currentTime) {
        if (currentTime < timeLimit[0] || currentTime > timeLimit[1]) {
            this.allowedPlay = false;
        }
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
            if (player == null) continue;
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
        playerCount = players.length;
    }

    /**
     * Add a player to the list of players.
     * @param player - player to be added
     */
    public void addPlayer(Player player) {
        // Check if the player already exists
        for (Player p : players) {
            if (p == null) continue;
            if (p.equals(player)) {
                System.out.println("Player already exists.");
                return;
            }
        }

        // Check if there is space for a new player
        for (int i = 0; i < players.length; i++) {
            if (players[i] == null) {
                players[i] = player;
                updatePlayerCount();
                updateTotalTimePlayed();
                System.out.println("Player added successfully.");
                return;
            }
        }
    }

    /**
     * Remove a player from the list of players.
     * @param player - player to be removed
     */
    public void removePlayer(Player player) {
        // Iterate through the players array and check if the player exists. If so, remove it.
        for (int i = 0; i < players.length; i++) {
            if (players[i] != null && players[i].equals(player)) {
                players[i] = null;
                updatePlayerCount();
                updateTotalTimePlayed();
                System.out.println("Player removed successfully.");
                return;
            }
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
    public Player[] getPlayers() {
        return players;
    }
}