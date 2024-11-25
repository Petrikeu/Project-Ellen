package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.gamelib.messages.Topic;
import sk.tuke.kpi.oop.game.characters.Ripley;


public class Ventilator extends AbstractActor implements Repairable {
    private boolean repaired;
    private Animation normalAnimation;
    public static final Topic<Ventilator> VENTILATOR_REPAIRED = Topic.create("VENTILATOR_REPAIRED", Ventilator.class);

    public Ventilator(){
        repaired = false;
        normalAnimation = new  Animation("sprites/ventilator.png", 32,32,0.1f);
        normalAnimation.pause();
        setAnimation(normalAnimation);
    }
    @Override
    public boolean repair() {
        normalAnimation.play();
        getScene().getMessageBus().publish(VENTILATOR_REPAIRED, this);
        return true;
    }
}
