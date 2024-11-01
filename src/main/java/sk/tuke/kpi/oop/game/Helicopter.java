package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.framework.Player;
import sk.tuke.kpi.gamelib.framework.actions.Loop;
import sk.tuke.kpi.gamelib.graphics.Animation;

public class Helicopter extends AbstractActor {
    private boolean isFollowing;

    public Helicopter(){
        Animation normalHelicopter = new Animation("sprites/heli.png",64,64,.2f);
        setAnimation(normalHelicopter);
    }
    public void searchAndDestroy() {
        isFollowing = true;
        Scene scene = getScene();

        Player player = scene.getFirstActorByType(Player.class);

        if (player != null) {
            new Loop<>(new Invoke<>(() -> followPlayer(player))).scheduleFor(this);
        }
    }
    private void followPlayer(Player player) {
        if (!isFollowing) return;

        int playerX = player.getPosX();
        int playerY = player.getPosY();
        int heliX = getPosX();
        int heliY = getPosY();
        int speed = 2;
        int energy = player.getEnergy();

        if (heliX < playerX) {
            setPosition(heliX + speed, heliY);
        } else if (heliX > playerX) {
            setPosition(heliX - speed, heliY);
        }
        if (heliY < playerY) {
            setPosition(heliX, heliY + speed);
        } else if (heliY > playerY) {
            setPosition(heliX, heliY - speed);
        }
        if (intersects(player)) {
            player.setEnergy(energy--);
        }
    }
}

