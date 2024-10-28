package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.framework.Player;
import sk.tuke.kpi.gamelib.framework.actions.Loop;
import sk.tuke.kpi.gamelib.graphics.Animation;

public class Helicopter extends AbstractActor {
    private Animation normalHelicopter;
    private boolean isFollowing;


    public Helicopter(){
        normalHelicopter = new Animation("sprites/heli.png");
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

        int helicopterX = getPosX();
        int helicopterY = getPosY();

        int speed = 1;

        if (helicopterX < playerX) {
            setPosition(helicopterX + speed, helicopterY);
        } else if (helicopterX > playerX) {
            setPosition(helicopterX - speed, helicopterY);
        }

        if (helicopterY < playerY) {
            setPosition(helicopterX, helicopterY + speed);
        } else if (helicopterY > playerY) {
            setPosition(helicopterX, helicopterY - speed);
        }

        if (intersects(player)) {
            player.setEnergy(1);
        }
    }
}

