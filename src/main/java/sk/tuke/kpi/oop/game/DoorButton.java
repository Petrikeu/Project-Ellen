package sk.tuke.kpi.oop.game;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.framework.actions.Loop;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.oop.game.characters.Ripley;
import sk.tuke.kpi.oop.game.items.Brick;
import sk.tuke.kpi.oop.game.openables.DoorOnButton;

public class DoorButton extends AbstractActor {
    private DoorOnButton door;
    private boolean isOpened;
    public DoorButton(DoorOnButton door){
        this.door = door;
        isOpened = false;
        setAnimation(new Animation("sprites/button.png", 16, 16));
    }
    public void checkIfPushed(){
        if(getScene()==null) return;
        boolean actorPushing = false;
        for(Actor otherActor : getScene().getActors()){
            if((otherActor instanceof Ripley || otherActor instanceof Brick) && otherActor.intersects(this)){
                actorPushing = true;
                break;
            }
        }
        if(actorPushing && !isOpened){
            System.out.println("Pushed");
            door.unlock();
            //door.open();
            isOpened = true;
        }else if(!actorPushing && isOpened){
            System.out.println("Released");
            door.lock();
            //door.close();
            isOpened = false;
        }
    }
    @Override
    public void addedToScene(@NotNull Scene scene) {
        super.addedToScene(scene);
        new Loop<>(
            new Invoke<>(this::checkIfPushed)
        ).scheduleFor(this);
    }
}
