package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.oop.game.characters.Ripley;
import sk.tuke.kpi.oop.game.items.Hammer;
import sk.tuke.kpi.oop.game.items.Usable;

public class Locker extends AbstractActor implements Usable<Ripley> {
    private boolean used;
    public Locker(){
        setAnimation(new Animation("sprites/locker.png", 16, 16));
        this.used = false;
    }
    @Override
    public void useWith(Ripley actor) {
        if(used) return;
        if(actor==null || getScene()==null) return;
        Hammer hammer = new Hammer();
        getScene().addActor(hammer, getPosX()+16, getPosY());
        used = true;
    }

    @Override
    public Class<Ripley> getUsingActorClass() {
        return Ripley.class;
    }
}
