package sk.tuke.kpi.oop.game.actions;

import sk.tuke.kpi.gamelib.framework.actions.AbstractAction;
import sk.tuke.kpi.oop.game.Keeper;

public class Shift <S extends Keeper> extends AbstractAction<S> {
    @Override
    public void execute(float deltaTime) {
        S keeper = getActor();
        if(keeper==null || keeper.getBackpack()==null){
            setDone(true);
            return;
        }
        keeper.getBackpack().shift();
        setDone(true);
    }
}
