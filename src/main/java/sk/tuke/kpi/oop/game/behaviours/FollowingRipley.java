package sk.tuke.kpi.oop.game.behaviours;

import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.gamelib.framework.actions.Loop;
import sk.tuke.kpi.oop.game.Movable;
import sk.tuke.kpi.oop.game.characters.Ripley;

import java.util.Objects;

public class FollowingRipley implements Behaviour<Movable>{
    @Override
    public void setUp(Movable actor) {
        if(actor==null) return;
        Ripley ripley = Objects.requireNonNull(actor.getScene()).getFirstActorByType(Ripley.class);
        assert ripley != null;
        new Loop<>(
            new Invoke<>(() ->{
                int ripleyX = ripley.getPosX();
                int ripleyY = ripley.getPosY();
                int alienX = actor.getPosX();
                int alienY = actor.getPosY();
                int speed = actor.getSpeed();

                if (alienX < ripleyX) {
                    actor.setPosition(alienX + speed, alienY);
                } else if (alienX > ripleyX) {
                    actor.setPosition(alienX - speed, alienY);
                }
                if (alienY < ripleyY) {
                    actor.setPosition(alienX, alienY + speed);
                } else if (alienY > ripleyY) {
                    actor.setPosition(alienX, alienY - speed);
                }
            })
        ).scheduleFor(actor);
    }
}
