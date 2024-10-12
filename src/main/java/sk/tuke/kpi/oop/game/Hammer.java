package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;

public class Hammer extends AbstractActor {
    private int uses;

    public Hammer(){
        this(3);
    }
    public Hammer(int uses){
        this.uses = uses;
        setAnimation(new Animation("sprites/hammer.png"));
    }
    public void use(){
        this.uses--;
        if(this.uses == 0){
            if(getScene() != null) {
                getScene().removeActor(this);
            }
        }
        if(this.uses < 0) this.uses = 0;
    }

    public int getUses() {
        return this.uses;
    }
}
