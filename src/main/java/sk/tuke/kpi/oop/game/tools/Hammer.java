package sk.tuke.kpi.oop.game.tools;
import sk.tuke.kpi.gamelib.graphics.Animation;

public class Hammer extends BreakableTool {
    //private int uses;

    public Hammer() {
        this.remainingUses = 1;
        setAnimation(new Animation("sprites/hammer.png"));

    }

}
    /*public Hammer(int uses) {
        this.uses = uses;
        setAnimation(new Animation("sprites/hammer.png"));
    }

    public void use() {
        this.uses--;
        if (this.uses == 0) {
            if (getScene() != null) {
                getScene().removeActor(this);
            }
        }
        if (this.uses < 0) this.uses = 0;
    }

    public int getUses() {
        return this.uses;
    }
}*/
