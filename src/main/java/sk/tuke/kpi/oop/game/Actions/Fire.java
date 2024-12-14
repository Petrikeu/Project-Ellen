package sk.tuke.kpi.oop.game.actions;

  import sk.tuke.kpi.gamelib.framework.actions.AbstractAction;
import sk.tuke.kpi.oop.game.Direction;
import sk.tuke.kpi.oop.game.characters.Armed;
  import sk.tuke.kpi.oop.game.characters.Shooter;
  import sk.tuke.kpi.oop.game.weapons.Fireable;
  import sk.tuke.kpi.oop.game.characters.LaserWeapon;

public class Fire<A extends Armed> extends AbstractAction<A> {
    @Override
    public void execute(float deltaTime) {
        A armed = getActor();
        if(armed==null || armed.getFirearm()==null || armed.getScene()==null) {
            setDone(true);
            return;
        }
        Fireable fireable = armed.getFirearm().fire();
        //AK IDE O LASER
        if(armed instanceof LaserWeapon){
            fireable = ((LaserWeapon) armed).fireLaser();
        } else if( armed instanceof Shooter){
            fireable = ((Shooter) armed).fireLaser();
        }
        if(fireable==null){
            setDone(true);
            return;
        }
        int centerX = armed.getPosX() + armed.getWidth()/4;
        int centerY = armed.getPosY() + armed.getHeight()/4;
        armed.getScene().addActor(fireable, centerX, centerY);

        //TOTO BUDE PROBLEM, TREBA TO DAT PRE HOCIJAKEHO ARMED - NEPOUZIT VLASTNU FUNKCIU GETDIRECTION
        Direction DIRECTION = Direction.fromAngle(armed.getAnimation().getRotation());
        Move<Fireable> move = new Move<>(DIRECTION, Float.MAX_VALUE);
        armed.getScene().scheduleAction(move, fireable);
        fireable.startedMoving(DIRECTION);
        setDone(true);
    }
}
