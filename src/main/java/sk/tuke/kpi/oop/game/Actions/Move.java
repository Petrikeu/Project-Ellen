package sk.tuke.kpi.oop.game.actions;

import org.jetbrains.annotations.Nullable;
import sk.tuke.kpi.gamelib.actions.Action;
import sk.tuke.kpi.oop.game.Direction;
import sk.tuke.kpi.oop.game.Movable;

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
        /*if(duration<=0) return true;
        else return false;*/
        return this.done;
    }

    @Override
    public void execute(float deltaTime) {
        if(isDone()) return;
        if(!isStarted){
            actor.startedMoving(direction);
            isStarted = true;
        }
        totalTime += deltaTime;
        if(Math.abs(totalTime-duration) <1e-5){
            /*actor.stoppedMoving();
            duration = 0;*/
            stop();
            return;
        }
        int dx = direction.getDx()*actor.getSpeed();
        int dy = direction.getDy()* actor.getSpeed();
        actor.setPosition(actor.getPosX()+dx, actor.getPosY()+dy);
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
