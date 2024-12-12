package sk.tuke.kpi.oop.game.actions;

import sk.tuke.kpi.gamelib.framework.actions.AbstractAction;
import sk.tuke.kpi.oop.game.Keeper;
import sk.tuke.kpi.oop.game.items.Collectible;

public class Drop <D extends Keeper> extends AbstractAction<D> {
    @Override
    public void execute(float deltaTime) {
        D keeper = getActor();
        if(keeper==null || keeper.getBackpack()==null){
            // || keeper.getBackpack().getSize()==0 OPRAVENE KVOLI ARENE
            setDone(true);
            return;
        }
        Collectible collectible = keeper.getBackpack().peek();
        if(collectible==null){
            setDone(true);
            return;
        }
        keeper.getBackpack().remove(collectible);
        int centerX = keeper.getPosX() + keeper.getWidth() / 2;
        int centerY = keeper.getPosY() + keeper.getHeight() /2;
        keeper.getScene().addActor(collectible, centerX, centerY);
        setDone(true);
    }
}
