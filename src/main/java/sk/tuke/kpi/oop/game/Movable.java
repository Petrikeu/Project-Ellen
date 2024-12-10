package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.oop.game.actions.Move;

public interface Movable extends Actor {
    int getSpeed();
    default void startedMoving(Direction direction){}
    default void stoppedMoving(){}
    default void collidedWithWall(){}

    //toto treba pouzit na tom akterovi, ktory sa ma random pohybovat
    //default void setCurrentMove(Move<?> move){}
}
