package sk.tuke.kpi.oop.game.tools;
import sk.tuke.kpi.gamelib.framework.AbstractActor;

public class BreakableTool extends AbstractActor {
    public int remainingUses;

    public void use(){
        this.remainingUses--;
        if(this.remainingUses <= 0 && getScene() != null) {
            getScene().removeActor(this);
        }
    }
    public int getRemainingUses(){
        return this.remainingUses;
    }
}
