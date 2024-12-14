package sk.tuke.kpi.oop.game.items;

import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.oop.game.characters.Ripley;
import sk.tuke.kpi.oop.game.openables.LockedDoor;
import sk.tuke.kpi.oop.game.openables.DoorOnButton;

public class AccessCard extends AbstractActor implements Collectible, Usable<Ripley> {
    public AccessCard(){
        setAnimation(new Animation("sprites/key.png", 16, 16));
    }
    @Override
    public void useWith(Ripley actor) {
        if(actor==null || getScene()==null) return;
        for(Actor otherActor : getScene().getActors()){
            if(otherActor instanceof LockedDoor && actor.intersects(otherActor) && !(otherActor instanceof DoorOnButton)){
                LockedDoor lockedDoor = (LockedDoor) otherActor;
                if(lockedDoor.isLocked()){
                    lockedDoor.unlock();
                }
                return;
            }
        }
    }
    @Override
    public Class<Ripley> getUsingActorClass() {
        return Ripley.class;
    }
}
