package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;

public class SpawnPoint extends AbstractActor {
    public SpawnPoint(int spawnAliens){
        setAnimation(new Animation("sprites/spawn.png", 32, 32));
    }
}
