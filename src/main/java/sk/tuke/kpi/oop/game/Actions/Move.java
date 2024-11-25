package sk.tuke.kpi.oop.game.actions;

import org.jetbrains.annotations.Nullable;
import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.actions.Action;
import sk.tuke.kpi.oop.game.Direction;
import sk.tuke.kpi.oop.game.Movable;
import sk.tuke.kpi.oop.game.characters.Ripley;
import sk.tuke.kpi.oop.game.items.Ammo;
import sk.tuke.kpi.oop.game.items.Energy;
import sk.tuke.kpi.gamelib.Scene;

public class Move<T extends Movable> implements Action<T> {
    private T actor;
    private Direction direction;
    private float duration;
    private boolean isStarted;
    private float totalTime;
    private boolean done;

    public Move(Direction direction, float duration){
        this.direction = direction;
        this.duration = duration;
        this.isStarted = false;
        this.totalTime = 0;
    }
    public Move(Direction direction){
        this(direction, 0);
    }
    @Override
    public @Nullable T getActor() {
        return actor;
    }

    @Override
    public void setActor(T actor) {
        this.actor = actor;
    }

    @Override
    public boolean isDone() {
        return this.done;
    }

    @Override
    public void execute(float deltaTime) {
        if(isDone()) return;
        if(!isStarted){
            actor.startedMoving(direction);
            if(getActor() instanceof Ripley){

            }
            isStarted = true;
        }
        totalTime += deltaTime;
        if(Math.abs(totalTime-duration) <1e-5){
            stop();
            return;
        }
        int dx = direction.getDx()*actor.getSpeed();
        int dy = direction.getDy()* actor.getSpeed();

        int originalX = actor.getPosX();
        int originalY = actor.getPosY();

        //walls, teraz sa neda stlacit 2 naraz pri stene
        Scene scene = actor.getScene();
        assert scene != null;
        actor.setPosition(actor.getPosX() + dx, actor.getPosY() + dy);
         if(scene.getMap().intersectsWithWall(actor)){
            actor.setPosition(originalX, originalY);
        }

        for(Actor otherActor : actor.getScene().getActors()){
            if(otherActor instanceof Energy && actor.intersects(otherActor)){
                Energy energy = (Energy) otherActor;
                new Use<>(energy).scheduleFor((Ripley) actor);
            }
            if(otherActor instanceof Ammo && actor.intersects(otherActor)){
                Ammo ammo = (Ammo) otherActor;
                new Use<>(ammo).scheduleFor((Ripley) actor);
            }
        }
    }

    @Override
    public void reset() {
        totalTime = 0;
        isStarted = false;
        done = false;
    }

    public void stop(){
        if(!isDone()){
            duration = 0;
            done = true;
            if(actor!=null){
                actor.stoppedMoving();
            }
        }
    }
}
