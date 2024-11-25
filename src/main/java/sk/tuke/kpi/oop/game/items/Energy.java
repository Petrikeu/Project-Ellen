package sk.tuke.kpi.oop.game.items;

import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.oop.game.characters.Ripley;

public class Energy extends AbstractActor implements Usable<Ripley> {
    public Energy(){
        setAnimation(new Animation("sprites/energy.png", 16, 16));
    }
    @Override
    public void useWith(Ripley actor){
        if(actor instanceof Ripley){ //ci ide o Ripley
            Ripley ripley = (Ripley) actor;
            if (ripley.getEnergy() == 100) return;
            ripley.setEnergy(100);
            getScene().removeActor(this);
        }
    }

    @Override
    public Class<Ripley> getUsingActorClass() {
        return Ripley.class;
    }

}
