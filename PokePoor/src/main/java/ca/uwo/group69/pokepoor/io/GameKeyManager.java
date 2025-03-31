/**
 * @author Michael Quick
 * @version v1.0
 * The manager class for all key inputs in the game
 */

package ca.uwo.group69.pokepoor.io;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;

public class GameKeyManager implements KeyListener {
    ArrayList<GameKeyListener> listeners;
    private final GameKeys[] keyMapping;

    public GameKeyManager() {
        listeners = new ArrayList<>();

        // We need to map the keys to the 256 possible inputs (even though we only use a small handful)
        this.keyMapping = new GameKeys[256];
        for (GameKeys gameKeys : GameKeys.values()) {
            for (int code : gameKeys.keyCode) {
                keyMapping[code] = gameKeys;
            }
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Nothing to do here
    }

    @Override
    public void keyPressed(KeyEvent e) {
        // Trigger an event for all listeners
        if (keyMapping[e.getKeyCode()] != null) {
            for (int i = 0; i < listeners.size(); i++) {
                GameKeyListener l = listeners.get(i);
                l.keyDown(this, keyMapping[e.getKeyCode()]);
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        // Trigger an event for all listeners
        if (keyMapping[e.getKeyCode()] != null) {
            for (int i = 0; i < listeners.size(); i++) {
                GameKeyListener l = listeners.get(i);
                l.keyUp(this, keyMapping[e.getKeyCode()]);
            }
        }
    }

    /**
     * Adds a new listener to the manager's list
     *
     * @param listener the listener which will now be handled by this manager
     */
    public void addListener(GameKeyListener listener) {
        listeners.add(listener);
    }

    public void removeListener(GameKeyListener listener) {
        listeners.remove(listener);
    }
}
