package sk.tuke.kpi.oop.game.tools;
import sk.tuke.kpi.gamelib.framework.AbstractActor;

public class BreakableTool extends AbstractActor {
    public int remainingUses;

    public void use(){
        this.remainingUses--;
        if(this.remainingUses <= 0){
            if(getScene() != null) {
                getScene().removeActor(this);
            }
        }
        //if(this.remainingUses < 0) this.remainingUses = 0;
    }
    public int getRemainingUses(){
        return this.remainingUses;
    }
}
