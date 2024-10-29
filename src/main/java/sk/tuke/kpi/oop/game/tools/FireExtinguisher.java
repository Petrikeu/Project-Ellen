package sk.tuke.kpi.oop.game.tools;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.oop.game.Reactor;

public class FireExtinguisher extends BreakableTool<Reactor> {
    //private int uses;

    public FireExtinguisher(){
        super(1);
        // setRemainingUses(1);
        setAnimation(new Animation("sprites/extinguisher.png"));
    }

    @Override
    public void useWith(Reactor reactor) {
        if(reactor==null) return;
        if(reactor.extinguish()){
            super.use();
        }
    }
}

