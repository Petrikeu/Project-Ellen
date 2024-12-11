package sk.tuke.kpi.oop.game.items;

import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.oop.game.characters.Ripley;

public class Ammo extends AbstractActor implements Usable<Actor> {
    public Ammo(){
        setAnimation(new Animation("sprites/ammo.png", 16,16));
    }
    @Override
    public void useWith(Actor actor) {
        if(actor==null) return;
        if(actor instanceof Ripley){
            Ripley ripley = (Ripley) actor;
            if (ripley.getAmmo() == 500) return;
            ripley.setAmmo(ripley.getAmmo()+50);
            if(ripley.getAmmo() > 500) ripley.setAmmo(500);
            getScene().removeActor(this);
        }
    }

    @Override
    public Class<Actor> getUsingActorClass() {
        return Actor.class;
    }
}
