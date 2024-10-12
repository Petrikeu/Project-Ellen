package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;

public class FireExtinguisher extends AbstractActor {
    private int uses;

    public FireExtinguisher(){
        this(1);
    }
    public FireExtinguisher(int uses){
        this.uses = uses;
        setAnimation(new Animation("sprites/extinguisher.png"));
    }
    public int getUses(){
        return this.uses;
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
}
