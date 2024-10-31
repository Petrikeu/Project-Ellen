package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.actions.ActionSequence;
import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.gamelib.actions.Wait;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;

public class Timebomb extends AbstractActor {
    private boolean isActivated;
    private float time;

    private Animation explosion;
    private Animation deactivated;
    private Animation activated;

    public Timebomb(float time){
        this.time = time;
        this.isActivated = false;
        deactivated = new Animation("sprites/bomb.png");
        activated = new Animation("sprites/bomb_activated.png");
        explosion = new Animation("sprites/small_explosion.png");
        setAnimation(deactivated);
    }
    public void activate(){
        if(isActivated) return;
        isActivated = true;
        setAnimation(activated);

        new ActionSequence<>(
            new Wait<>(time),
            new Invoke<>(this::detonate)
        ).scheduleFor(this);
    }
    private void detonate(){
        if(isActivated) {
            setAnimation(explosion);
            new Invoke<>(() -> {
                if (getScene() != null && explosion.getCurrentFrameIndex() == explosion.getFrameCount() - 1) {
                    getScene().removeActor(this);
                }
            }).scheduleFor(this);
        }
    }
}
