package sk.tuke.kpi.oop.game.characters;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.actions.ActionSequence;
import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.gamelib.actions.Wait;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.framework.actions.Loop;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.oop.game.behaviours.Behaviour;
import sk.tuke.kpi.oop.game.Direction;
import sk.tuke.kpi.oop.game.Movable;
import sk.tuke.kpi.oop.game.actions.Move;

public class Alien extends AbstractActor implements Movable, Enemy, Alive {
    private int speed = 1;
    private boolean isMoving;
    private Move<?> currentMove;
    private final Health health;
    private final Behaviour<? super Alien> behaviour;
    //public static final Topic<Alien> ALIEN_DIED = Topic.create("ALIEN_DIED", Alien.class);
    public Alien(){
        this(100, null);
    }
    public Alien(int healthValue, Behaviour<? super Alien> behaviour){
        setAnimation(new Animation("sprites/alien.png", 32, 32, 0.1f));
        isMoving = false;
        getAnimation().stop();
        health = new Health(healthValue, healthValue);
        /*health.onFatigued(() -> {
            if(getScene()!=null){
                getScene().getMessageBus().publish(Alien.ALIEN_DIED, this);
            }
        });*/
        this.behaviour = behaviour;
    }
    public void setCurrentMove(Move<?> move){
        if(currentMove!=null && !currentMove.isDone()){
            currentMove.stop();
        }
        currentMove = move;
    }
    @Override
    public int getSpeed() {
        return speed;
    }
    public void setSpeed(int speed){
        this.speed = speed;
    }
    public void startedMoving(Direction direction){
        if(!isMoving){
            getAnimation().play();
            getAnimation().setRotation(direction.getAngle());
            isMoving = true;
        }
    }
    public void stoppedMoving(){
        if(isMoving){
            if(currentMove!=null){
                currentMove.stop();
            }
            getAnimation().stop();
            isMoving = false;
        }
    }
    @Override
    public Health getHealth() {
        return health;
    }

    @Override
    public void addedToScene(@NotNull Scene scene) {
        super.addedToScene(scene);
        //planovanie random pohybu pre aliena
        if(behaviour!=null) behaviour.setUp(this);
        //planovanie uberanie hp ripley
        new Loop<>(
            new ActionSequence<Actor>(
                new Invoke<Actor>(() -> {
                    for(Actor otherActor : scene.getActors()){
                        if(otherActor instanceof Alive && !(otherActor instanceof Enemy)&&(otherActor.intersects(this))){
                            if(this instanceof MotherAlien) {
                                ((Alive) otherActor).getHealth().drain(20);
                                System.out.println("VELKE AU!"+ ((Alive) otherActor).getHealth().getValue());
                            }else {
                                ((Alive) otherActor).getHealth().drain(1);
                                System.out.println("AU!"+ ((Alive) otherActor).getHealth().getValue());
                            }
                        }
                    }
                }),
                new Wait<>(1)
            )
        ).scheduleFor(this);
    }
    public void checkHealth(){
        if(health.getValue()<=0){
            if(getScene()==null) return;
            health.exhaust();
            getScene().removeActor(this);
        }
    }
}
