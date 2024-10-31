package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.actions.ActionSequence;
import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.gamelib.actions.Wait;
import sk.tuke.kpi.gamelib.actions.When;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;

public class Timebomb extends AbstractActor {
    private boolean isActivated;
    private float time;

    private Animation explosion;
    //private Animation deactivated;
    private Animation activated;

    public Timebomb(float time){
        this.time = time;
        this.isActivated = false;
        Animation deactivated = new Animation("sprites/bomb.png");
        activated = new Animation("sprites/bomb_activated.png", 16,16,0.2f);
        explosion = new Animation("sprites/small_explosion.png", 16, 16, 0.1f);
        setAnimation(deactivated);
    }
    public boolean isActivated(){
        return isActivated;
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
    protected void detonate(){
        if(isActivated) {
            setAnimation(explosion);
            /*float explosionDuration = explosion.getFrameCount() * explosion.getFrameDuration(); //vypocet dlzky vybuchu
            new ActionSequence<>(
                new Wait<>(explosionDuration),*/
            new When<>(
                //lambda vyraz -> presun na posledny snimok animacie
                () -> explosion.getCurrentFrameIndex()==explosion.getFrameCount()-1,
                new Invoke<>(() -> {
                    if (getScene() != null) {
                        getScene().removeActor(this);
                    }
                })
            ).scheduleFor(this);
        }
    }
}
