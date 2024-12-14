package sk.tuke.kpi.oop.game.actions;

  import sk.tuke.kpi.gamelib.framework.actions.AbstractAction;
import sk.tuke.kpi.oop.game.Direction;
import sk.tuke.kpi.oop.game.characters.Armed;
import sk.tuke.kpi.oop.game.characters.Ripley;
  import sk.tuke.kpi.oop.game.weapons.Fireable;

public class Fire<A extends Armed> extends AbstractAction<A> {
    @Override
    public void execute(float deltaTime) {
        A armed = getActor();
        if(armed==null || armed.getFirearm()==null || armed.getScene()==null) {
            setDone(true);
            return;
        }
        Fireable fireable = armed.getFirearm().fire();
        if(fireable==null){
            setDone(true);
            return;
        }
        int centerX = armed.getPosX() + armed.getWidth()/4;
        int centerY = armed.getPosY() + armed.getHeight()/4;
        armed.getScene().addActor(fireable, centerX, centerY);

        //new Move<>(((Ripley) armed).getDirection(), Float.MAX_VALUE).scheduleFor(fireable);
        //Movable move = (Movable) new Move<>(direction, Float.MAX_VALUE);
        //new Move<>(direction, Float.MAX_VALUE).scheduleFor(fireable);
        //if(armed instanceof Shooter) Direction direction

        //TOTO BUDE PROBLEM, TREBA TO DAT PRE HOCIJAKEHO ARMED - NEPOUZIT VLASTNU FUNKCIU GETDIRECTION
        Direction direction = ((Ripley) armed).getDirection();

        Move<Fireable> move = new Move<>(direction, Float.MAX_VALUE);
        armed.getScene().scheduleAction(move, fireable);
        fireable.startedMoving(((Ripley) armed).getDirection());
        setDone(true);
    }
}
