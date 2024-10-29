package sk.tuke.kpi.oop.game.tools;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.oop.game.Reactor;

public class Hammer extends BreakableTool<Reactor> {
    //private int uses;

    public Hammer() {
        super(1);
        setAnimation(new Animation("sprites/hammer.png"));
    }

    @Override
    public void useWith(Reactor reactor) {
        if(reactor==null) return;
        if(reactor.repair()){
            super.use();
        }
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
