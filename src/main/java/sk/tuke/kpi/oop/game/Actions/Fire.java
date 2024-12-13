package sk.tuke.kpi.oop.game.actions;

import org.jetbrains.annotations.Nullable;
import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.framework.actions.AbstractAction;
import sk.tuke.kpi.oop.game.Direction;
import sk.tuke.kpi.oop.game.characters.Armed;
import sk.tuke.kpi.oop.game.characters.Ripley;
import sk.tuke.kpi.oop.game.weapons.Fireable;

public class Fire<A extends Armed> extends AbstractAction<A> {
    //@Override
    /*public void setActor(@Nullable A actor) {
        super.setActor(actor);
        this.armed = actor;
    }*/
    @Override
    public void execute(float deltaTime) {
        A armed = getActor();
        if(armed==null || armed.getFirearm()==null) {
            setDone(true);
            return;
        }
        Fireable fireable = armed.getFirearm().fire();
        if(fireable==null){
            setDone(true);
            return;
        }
        if(armed==null || armed.getScene()==null){
            setDone(true);
            return;
        }
        int centerX = armed.getPosX() + armed.getWidth()/4;
        int centerY = armed.getPosY() + armed.getHeight()/4;
        armed.getScene().addActor(fireable, centerX, centerY);
        /*new Move<>(((Ripley) armed).getDirection(), Float.MAX_VALUE).scheduleFor(fireable);
        fireable.startedMoving(((Ripley) armed).getDirection());*/
        Direction direction = armed instanceof Ripley ? ((Ripley) armed).getDirection() : Direction.NONE;
        new Move<>(direction, Float.MAX_VALUE).scheduleFor(fireable);
        fireable.startedMoving(direction);
        //MOZNO TREBA POUZIT SCHEDULEACTION
        setDone(true);
    }
}
