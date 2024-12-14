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

public class LaserWeapon extends AbstractActor implements Armed {
    private static final float rotationStep = 15;
    private float currentRotation;
    private Direction direction;
    private Animation laserAnimation;
    private Laser laser;
    private Firearm weapon;

    public LaserWeapon(Direction direction){
        this.direction = direction;
        laserAnimation = new Animation("sprites/laserWeapon2copy.png", 16, 32);
        setAnimation(laserAnimation);
        currentRotation = direction.getAngle();
        getAnimation().setRotation(currentRotation);
        laser = null;
        weapon = new Gun(1000, 1000);
    }
    public void updateRotation(){
        currentRotation += rotationStep;
        if(currentRotation >= 360){
            currentRotation -= 360;
        }
        getAnimation().setRotation(currentRotation);
    }
    @Override
    public void addedToScene(@NotNull Scene scene) {
        super.addedToScene(scene);
        new Loop<>(
            new ActionSequence<Actor>(
                new Invoke<>(this::updateRotation),
                //new Invoke<>(this::fireLaser),
                new Wait<>(0.1F)
            )
        ).scheduleFor(this);

        new Loop<>(
            new ActionSequence<Actor>(
                new Invoke<>(() ->{
                    new Fire<>().scheduleFor(this);
                }),
                new Wait<>(0.01F)
            )
        ).scheduleFor(this);
    }
    public Fireable fireLaser(){
        return new Laser(this);
    }
    @Override
    public Firearm getFirearm() {
        return this.weapon;
    }
    @Override
    public void setFirearm(Firearm weapon) {
        this.weapon = weapon;
    }
}

