package ca.uwo.group69.pokepoor.io;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public interface GameKeyListener {
    public void keyUp(GameKeyManager manager, GameKeys key);
    public void keyDown(GameKeyManager manager, GameKeys key);
}
