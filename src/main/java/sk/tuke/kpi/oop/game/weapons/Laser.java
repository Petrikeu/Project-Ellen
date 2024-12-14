package sk.tuke.kpi.oop.game.weapons;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.gamelib.framework.actions.Loop;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.oop.game.characters.Alive;

public class Laser extends Bullet {
    private int speed;
    private LaserWeapon laserWeapon;

    public Laser(LaserWeapon laserWeapon){
        this.speed = 6;
        this.laserWeapon = laserWeapon;
        setAnimation(new Animation("sprites/laser.png", 16, 16));
        getAnimation().setRotation(laserWeapon.getAnimation().getRotation());
    }

    @Override
    public int getSpeed() {
        return speed;
    }

    @Override
    public void addedToScene(@NotNull Scene scene) {
        super.addedToScene(scene);
        if(getScene()==null) return;
        new Loop<>(
            new Invoke<>(() -> {
                for (Actor actor : getScene().getActors()) {
                    if (actor instanceof Alive && this.intersects(actor)) {
                        ((Alive) actor).getHealth().drain(100);
                        getScene().removeActor(this);
                        return;
                    }
                }
            })
        ).scheduleFor(this);
    }
}
