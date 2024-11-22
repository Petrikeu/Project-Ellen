package sk.tuke.kpi.oop.game.actions;

import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.Game;
import sk.tuke.kpi.gamelib.framework.actions.AbstractAction;
import sk.tuke.kpi.gamelib.graphics.Overlay;
import sk.tuke.kpi.oop.game.Keeper;
import sk.tuke.kpi.oop.game.items.Collectible;

public class Take <K extends Keeper> extends AbstractAction<K> {
    @Override
    public void execute(float deltaTime) {
        K keeper = getActor();
        if(keeper==null || keeper.getBackpack()==null){
            setDone(true);
            return;
        }
        Collectible collectible = null;
        for (Actor otherActor : keeper.getScene().getActors()){
            if(otherActor instanceof Collectible && otherActor.intersects(keeper)){
                collectible = (Collectible) otherActor;
                break;
            }
        }
        if(collectible!=null){
            try{
                keeper.getBackpack().add(collectible);
                System.out.println("Added to backpack");
                keeper.getScene().removeActor(collectible);
            } catch(Exception ex){
                System.out.println("Backpack is full: " + ex.getMessage());
                Game game = keeper.getScene().getGame();
                Overlay overlay = game.getOverlay();
                overlay.drawText(ex.getMessage(), 100, 100).showFor(2);
            }
        }
        setDone(true);
    }
}
