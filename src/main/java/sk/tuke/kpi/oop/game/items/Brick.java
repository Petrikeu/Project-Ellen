package sk.tuke.kpi.oop.game.items;

import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;

public class Brick extends AbstractActor implements Collectible {
    public Brick(){
        setAnimation(new Animation("sprites/brick.png", 16, 16));
    }
}
