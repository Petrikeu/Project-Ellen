package sk.tuke.kpi.oop.game.actions;

import org.jetbrains.annotations.Nullable;
import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.actions.Action;
import sk.tuke.kpi.oop.game.Direction;
import sk.tuke.kpi.oop.game.Movable;
import sk.tuke.kpi.oop.game.characters.Alive;
import sk.tuke.kpi.oop.game.characters.Ripley;
import sk.tuke.kpi.oop.game.items.Ammo;
import sk.tuke.kpi.oop.game.items.Energy;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.oop.game.weapons.Bullet;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class Move<T extends Movable> implements Action<T> {
    private T actor;
    private Direction direction;
    private float duration;
    private boolean isStarted;
    private float totalTime;
    private boolean done;
    private boolean isNextToWall;

    public Move(Direction direction, float duration){
        this.direction = direction;
        this.duration = duration;
        this.isStarted = false;
        this.totalTime = 0;
    }
    public Move(Direction direction){
        this(direction, 0);
    }
    public boolean getIsNextToWall(){
        return isNextToWall;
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
        isNextToWall = false;
        if(isDone()) return;
        if(!isStarted){
            actor.startedMoving(direction);
            isStarted = true;
        }
        totalTime += deltaTime;
        if(Math.abs(totalTime-duration) <1e-5){
            stop();
            return;
        }
        Scene scene = actor.getScene();
        if(scene==null) return;

        for(Actor otherActor : actor.getScene().getActors()) {
            if(otherActor instanceof Alive &&!(otherActor instanceof Ripley) && otherActor.intersects(actor) && actor instanceof Bullet){
                actor.getScene().removeActor(otherActor);
            }
        }
            int dx = direction.getDx()*actor.getSpeed();
        int dy = direction.getDy()* actor.getSpeed();

        int originalX = actor.getPosX();
        int originalY = actor.getPosY();

        //actor beha pri stene
        actor.setPosition(originalX + dx, originalY + dy);
        if(scene.getMap().intersectsWithWall(actor)){
            actor.setPosition(originalX + dx, originalY);
            if(scene.getMap().intersectsWithWall(actor)){
                actor.setPosition(originalX, originalY + dy);
                if(scene.getMap().intersectsWithWall(actor)){
                    actor.setPosition(originalX, originalY);
                    isNextToWall = true;
                }
            }
        }
        Stack<Actor> toRemove = new Stack<>();

        for(Actor otherActor : actor.getScene().getActors()){
            if(otherActor==null) continue;
            if(otherActor instanceof Energy && actor.intersects(otherActor) && actor instanceof Ripley){
                Energy energy = (Energy) otherActor;
                new Use<>(energy).scheduleFor((Ripley) actor);
            }
            if(otherActor instanceof Ammo && actor.intersects(otherActor) && actor instanceof Ripley){
                Ammo ammo = (Ammo) otherActor;
                new Use<>(ammo).scheduleFor((Ripley) actor);
            }
            /*if(otherActor instanceof Alive && !(otherActor instanceof Ripley) && actor instanceof Bullet && actor.intersects(otherActor)){
                toRemove.add(otherActor);
            }*/
        }
        /*for(Actor removable : toRemove){
            if (scene.getActors().contains(removable)) {
                //scene.removeActor(removable);
            }else{
                System.out.println("NIEJE CO ODSTRANIT");
            }
        }*/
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
