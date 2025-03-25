package ca.uwo.group69.pokepoor.io;

import java.awt.event.KeyEvent;

public enum GameKeys {
    UP(KeyEvent.VK_W, KeyEvent.VK_UP),
    DOWN(KeyEvent.VK_S, KeyEvent.VK_DOWN),
    LEFT(KeyEvent.VK_A, KeyEvent.VK_LEFT),
    RIGHT(KeyEvent.VK_D, KeyEvent.VK_RIGHT),
    SPACE(KeyEvent.VK_SPACE),
    ENTER(KeyEvent.VK_ENTER);



    final int[] keyCode;

    GameKeys(final int... keyCode) {
        this.keyCode = keyCode;
    }
}
