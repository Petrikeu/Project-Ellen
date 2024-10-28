package sk.tuke.kpi.oop.game.tools;
import sk.tuke.kpi.gamelib.framework.AbstractActor;

public class BreakableTool extends AbstractActor {
    private int remainingUses;

    public void use(){
        this.remainingUses--;
        if(this.remainingUses <= 0 && getScene() != null) {
            getScene().removeActor(this);
        }
    }
    public int getRemainingUses(){
        return this.remainingUses;
    }
    public void setRemainingUses(int uses){
        this.remainingUses = uses;
    }
}
