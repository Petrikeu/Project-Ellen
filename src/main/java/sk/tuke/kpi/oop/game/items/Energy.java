package sk.tuke.kpi.oop.game.items;

import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.oop.game.characters.Ripley;

public class Energy extends AbstractActor implements Usable<Actor>{
    public Energy(){
        setAnimation(new Animation("sprites/energy.png", 16, 16));
    }
    @Override
    public void useWith(Actor actor){
        if(actor instanceof Ripley){ //ci ide o Ripley
            Ripley ripley = (Ripley) actor;
            if (ripley.getEnergy() == 100) return;
            ripley.setEnergy(100);
            getScene().removeActor(this);
        }
    }

}
