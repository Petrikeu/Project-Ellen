package sk.tuke.kpi.oop.game.weapons;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.gamelib.framework.actions.Loop;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.oop.game.characters.Alive;
import sk.tuke.kpi.oop.game.characters.Armed;

public class Laser extends Bullet {
    private int speed;
    private Armed laserWeapon;

    public Laser(Armed laserWeapon){
        this.speed = 12;
        this.laserWeapon = laserWeapon;
        setAnimation(new Animation("sprites/laser.png", 16, 16));
        getAnimation().setRotation(laserWeapon.getAnimation().getRotation());
    }

    @Override
    public int getSpeed() {
        return speed;
    }
    public void setSpeed(int speed){
        this.speed = speed;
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
