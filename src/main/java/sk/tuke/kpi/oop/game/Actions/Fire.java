package sk.tuke.kpi.oop.game.actions;

import org.jetbrains.annotations.Nullable;
import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.framework.actions.AbstractAction;
import sk.tuke.kpi.oop.game.characters.Armed;
import sk.tuke.kpi.oop.game.characters.Ripley;
import sk.tuke.kpi.oop.game.weapons.Fireable;

public class Fire<A extends Armed> extends AbstractAction<A> {
    private A armed;
    @Override
    public void setActor(@Nullable A actor) {
        super.setActor(actor);
        this.armed = actor;
    }
    @Override
    public void execute(float deltaTime) {
        if(armed==null || armed.getFirearm() == null) return;
        Fireable fireable = armed.getFirearm().fire();
        if(fireable==null){
            setDone(true);
            return;
        }
        Actor actor = getActor();
        if(actor!=null && actor.getScene()!=null){
            int centerX = actor.getPosX() + actor.getWidth()/4;
            int centerY = actor.getPosY() + actor.getHeight()/4;
            actor.getScene().addActor(fireable, centerX, centerY);
            new Move<>(((Ripley) armed).getDirection(), Float.MAX_VALUE).scheduleFor(fireable);
            fireable.startedMoving(((Ripley) armed).getDirection());
        }
        setDone(true);
    }
}
