package sk.tuke.kpi.oop.game.actions;

import sk.tuke.kpi.gamelib.framework.actions.AbstractAction;
import sk.tuke.kpi.oop.game.Reactor;

public class PerpetualReactorHeating extends AbstractAction<Reactor> {
    private final int heatIncrement;
    public PerpetualReactorHeating(int heatIncrement){
        this.heatIncrement = heatIncrement;
    }
    @Override
    public void execute(float deltaTime) {
        if(getActor()==null) return;
        getActor().increaseTemperature(heatIncrement);
    }
}
