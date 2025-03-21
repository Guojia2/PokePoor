/**
 * Class for Pet of a Player. Stores and manipulates pet statistics and state.
 * @author Eunsung Kim
 * @version 1.0
 * @see "Player class"
 */
package ca.uwo.group69.pokepoor.users;

public class Pet {

    enum State{
        NORMAL,
        SLEEPING,
        HUNGRY,
        ANGRY,
        DEAD
    }

    enum Type {
        BULBASAUR,
        SQUIRTLE,
        CHARMANDER
    }

    private State petState = State.NORMAL;
    private Type petType;
    private int health;
    private int happiness;
    private int hunger;
    private int sleep;
    private Player player;

}