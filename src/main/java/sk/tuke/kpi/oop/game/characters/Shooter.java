package sk.tuke.kpi.oop.game.characters;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.actions.ActionSequence;
import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.gamelib.actions.Wait;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.framework.actions.Loop;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.oop.game.Direction;
import sk.tuke.kpi.oop.game.actions.Fire;
import sk.tuke.kpi.oop.game.weapons.Fireable;
import sk.tuke.kpi.oop.game.weapons.Firearm;
import sk.tuke.kpi.oop.game.weapons.Gun;
import sk.tuke.kpi.oop.game.weapons.Laser;

public class Shooter extends AbstractActor implements Armed {
    private Firearm weapon;
    private Direction direction;

    public Shooter(Direction direction){
        this.direction = direction;
        setAnimation(new Animation("sprites/shooter.png", 16, 16));
        getAnimation().setRotation(direction.getAngle());
        weapon = new Gun(1000, 1000);
    }
    @Override
    public Firearm getFirearm() {
        return this.weapon;
    }
    @Override
    public void setFirearm(Firearm weapon) {
        this.weapon = weapon;
    }
    @Override
    public void addedToScene(@NotNull Scene scene) {
        super.addedToScene(scene);
        new Loop<>(
            new ActionSequence<Actor>(
                new Invoke<>(() ->{
                    new Fire<>().scheduleFor(this);
                }),
                new Wait<>(2)
            )
        ).scheduleFor(this);
    }
    public Fireable fireLaser(){
        Laser laser = new Laser(this);
        laser.setSpeed(3);
        return laser;
    }
}
