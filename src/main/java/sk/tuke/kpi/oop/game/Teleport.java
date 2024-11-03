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
    private boolean recentlyTeleported;

    public Teleport(Teleport destination) {
        this.destination = destination;
        setAnimation(new Animation("sprites/lift.png", 48, 48));
        recentlyTeleported = false;
    }

    public void setDestination(Teleport destinationTeleport) {
        if (destinationTeleport != null && destinationTeleport != this) this.destination = destinationTeleport;
    }
    public Teleport getDestination() {
        return destination;
    }
    public void checkingPlayer() {
        Scene scene = getScene();
        Player player = scene.getFirstActorByType(Player.class);
        if (player != null) {
            new Loop<>(new Invoke<>(() -> teleportPlayer(player))).scheduleFor(this);
        }
    }

    @Override
    public void addedToScene(@NotNull Scene scene) {
        super.addedToScene(scene);
        Disposable checkingPlayer = new Loop<>(new Invoke<>(this::checkingPlayer)).scheduleFor(this);
        checkingPlayer.hashCode();
    }

    private boolean isPlayerCenterOnTp(Player player) {
        int playerCenterX = player.getPosX() + player.getWidth() / 2;
        int playerCenterY = player.getPosY() + player.getHeight() / 2;

        int teleportLeftX = getPosX();
        int teleportRightX = getPosX() + getWidth();
        int teleportTopY = getPosY();
        int teleportBottomY = getPosY() + getHeight();

        return playerCenterX >= teleportLeftX && playerCenterX <= teleportRightX && playerCenterY >= teleportTopY && playerCenterY <= teleportBottomY;
    }

    public void teleportPlayer(Player player) {
        if (player == null || destination == null) return;

        boolean playerIsOnTp = isPlayerCenterOnTp(player);
        boolean playerIsOnDestination = destination.isPlayerCenterOnTp(player);

        if (!playerIsOnTp) {
            recentlyTeleported = false;
        }
        if (playerIsOnTp && !playerIsOnDestination && !recentlyTeleported) {
            int X = destination.getPosX() + destination.getWidth() / 2 - player.getWidth() / 2;
            int Y = destination.getPosY() + destination.getHeight() / 2 - player.getHeight() / 2;

            player.setPosition(X, Y);
            recentlyTeleported = true;
            destination.recentlyTeleported = true;
        }
    }
}
