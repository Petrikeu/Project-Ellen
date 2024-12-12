package sk.tuke.kpi.oop.game.items;

import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.oop.game.characters.Armed;
import sk.tuke.kpi.oop.game.weapons.Firearm;

public class Ammo extends AbstractActor implements Usable<Armed> {
    public Ammo(){
        setAnimation(new Animation("sprites/ammo.png", 16,16));
    }
    @Override
    public void useWith(Armed actor) {
        if(actor==null) return;
        Firearm firearm = actor.getFirearm();
        if(firearm==null) return;
        firearm.reload(50);
        if(getScene()!=null) getScene().removeActor(this);
    }

    @Override
    public Class<Armed> getUsingActorClass() {
        return Armed.class;
    }
}
