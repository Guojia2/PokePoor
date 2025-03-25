package ca.uwo.group69.pokepoor.io;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;

public class GameKeyManager implements KeyListener {
    ArrayList<GameKeyListener> listeners;
    private final GameKeys[] keyMapping;

    public GameKeyManager() {
        listeners = new ArrayList<>();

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

        System.out.println("Key Pressed: " + keyMapping[e.getKeyCode()]);
        for (GameKeyListener l : listeners) {
            l.keyDown(this, keyMapping[e.getKeyCode()]);
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        System.out.println("Key Released: " + keyMapping[e.getKeyCode()]);
    }
}
