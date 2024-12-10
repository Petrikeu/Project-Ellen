package sk.tuke.kpi.oop.game.weapons;

import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.oop.game.Direction;
import sk.tuke.kpi.oop.game.actions.Move;
import sk.tuke.kpi.oop.game.characters.Alive;
import sk.tuke.kpi.oop.game.characters.Ripley;

public class Bullet extends AbstractActor implements Fireable {
    private int speed;
    private int damage = 50;

    public Bullet(){
        this.speed = 6;
        setAnimation(new Animation("sprites/bullet.png", 16, 16));
    }
    @Override
    public int getSpeed() {
        return speed;
    }
    @Override
    public void startedMoving(Direction direction) {
        if(getScene()==null) return;
        getAnimation().setRotation(direction.getAngle());
        new Move<>(direction).scheduleFor(this);
    }
    @Override
    public void collidedWithWall() {
        if(getScene()!=null){
            getScene().removeActor(this);
        }
    }
    public void collidedWithActor(){
        if(getScene()==null) return;
        for(Actor actor : getScene().getActors()){
            if(actor instanceof Alive && this.intersects(actor) && !(actor instanceof Ripley)){
                ((Alive) actor).getHealth().drain(damage);
                getScene().removeActor(this);
                /*if(((Alive) actor).getHealth().getValue()<=0){
                    getScene().removeActor(actor);
                }*/
                break;
            }
        }
    }
}
