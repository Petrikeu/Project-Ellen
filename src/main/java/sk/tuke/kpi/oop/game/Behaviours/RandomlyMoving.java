package sk.tuke.kpi.oop.game.Behaviours;

import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.actions.ActionSequence;
import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.gamelib.actions.Wait;
import sk.tuke.kpi.gamelib.framework.actions.Loop;
import sk.tuke.kpi.oop.game.Direction;
import sk.tuke.kpi.oop.game.Movable;
import sk.tuke.kpi.oop.game.actions.Move;
import sk.tuke.kpi.oop.game.characters.Alien;


public class RandomlyMoving implements Behaviour<Movable> {
    @Override
    public void setUp(Movable actor) {
        if(actor==null) return;
        new Loop<>(
            new ActionSequence<>(
                new Invoke<Movable>(() -> {
                    actor.stoppedMoving();
                    Direction direction = randomDirection();
                    Move<Movable> move = new Move<>(direction, Float.MAX_VALUE);
                    //toto len pre aliena, lebo zatial len on randomne sa pohybuje
                    if(actor instanceof Alien) ((Alien) actor).setCurrentMove(move);

                    move.scheduleFor(actor);
                    actor.startedMoving(direction);
                    actor.getAnimation().setRotation(direction.getAngle());
                }),
                new Wait<>((float) (Math.random()*5+1))
            )
        ).scheduleFor(actor);

    }
    private Direction randomDirection(){
        Direction[] directions = Direction.values();
        int random = (int) (Math.random()* directions.length);
        return directions[random];
    }
}
