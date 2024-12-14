package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.oop.game.characters.Ripley;
import sk.tuke.kpi.oop.game.items.Usable;
import sk.tuke.kpi.oop.game.openables.Door;

public class DoorSwitch extends AbstractActor implements Usable<Ripley> {
    private final Door door;
    public DoorSwitch(Door door){
        this.door = door;
        setAnimation(new Animation("sprites/switch.png", 16, 16));
    }
    public Door getDoor(){
        return this.door;
    }
    public void toggle(){
        if(door.isOpen()) door.close();
        else door.open();
    }
    @Override
    public void useWith(Ripley actor) {
        toggle();
    }
    @Override
    public Class<Ripley> getUsingActorClass() {
        return Ripley.class;
    }
}
