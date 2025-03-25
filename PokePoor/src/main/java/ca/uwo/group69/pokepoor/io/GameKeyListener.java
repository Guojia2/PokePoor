/**
 * @author Michael Quick
 * @version v1.0
 * An interface for key listeners to handle input events from the manager
 */
package ca.uwo.group69.pokepoor.io;

public interface GameKeyListener {
    /**
     * A method for handling triggered key released (up) events
     *
     * @param manager the manager of this listener which triggered the event
     * @param key     the key which was released
     */
    public void keyUp(GameKeyManager manager, GameKeys key);

    /**
     * A method for handling triggered key pressed (down) events
     *
     * @param manager the manager of this listener which triggered the event
     * @param key     the key which was released
     */
    public void keyDown(GameKeyManager manager, GameKeys key);
}
