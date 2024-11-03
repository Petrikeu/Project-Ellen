package sk.tuke.kpi.oop.game;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.Disposable;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.framework.Player;
import sk.tuke.kpi.gamelib.framework.actions.Loop;
import sk.tuke.kpi.gamelib.graphics.Animation;

public class Teleport extends AbstractActor {
    private Teleport destination;
    private boolean isOnTp;
    private boolean recentlyTeleported;
    Disposable CheckingPlayer;


    public Teleport(Teleport destination){
        this.destination = destination;
        setAnimation(new Animation("sprites/lift.png", 48, 48));
        isOnTp = false;
        recentlyTeleported = false;
    }
    public void setDestination(Teleport destinationTeleport){
        if(destination != this) this.destination = destination;
    }
    public Teleport getDestination(){
        return destination;
    }
    public void checkingPlayer(){
        Scene scene = getScene();
        Player player = scene.getFirstActorByType(Player.class);
        if (player != null) {
            new Loop<>(new Invoke<>(() -> teleportPlayer(player))).scheduleFor(this);
        }
    }
    @Override
    public void addedToScene(@NotNull Scene scene) {
        super.addedToScene(scene);
        CheckingPlayer = new Loop<>(new Invoke<>(this::checkingPlayer)).scheduleFor(this);
    }
    public void teleportPlayer(Player player){
        if(player==null || destination==null) return;
        if(intersects(player)){
            if(!recentlyTeleported) isOnTp = true;
            if(recentlyTeleported) recentlyTeleported = false;
            else recentlyTeleported = true;
        } else {
            isOnTp = false;
            recentlyTeleported = false;
        }
        /*if(destination.intersects(player)) destination.isOnTp = true;
        else destination.isOnTp = false;*/

        if(isOnTp && !destination.isOnTp && !recentlyTeleported) {
            int X = destination.getPosX() + destination.getWidth() / 2 - player.getWidth() / 2;
            int Y = destination.getPosY() + destination.getHeight() / 2 - player.getHeight() / 2;

            player.setPosition(X, Y);
            recentlyTeleported = true;
            destination.setOnTp(true);
        }
    }
    private void setOnTp(boolean isOnTp){
        this.isOnTp = isOnTp;
    }
}
