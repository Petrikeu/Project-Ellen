package sk.tuke.kpi.oop.game.characters;

import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.oop.game.Movable;

public class Ripley extends AbstractActor implements Movable {

    public int speed = 2;

    private Animation normalAnimation;

    public Ripley() {
        super("Ellen");
        normalAnimation = new Animation("sprites/player.png", 32,32,0.1f, Animation.PlayMode.LOOP_PINGPONG);
        setAnimation(normalAnimation);
    }

    @Override
    public int getSpeed() {
        return speed;
    }
}
