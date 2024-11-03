package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.Scene;

import java.awt.geom.Ellipse2D;
import java.awt.geom.Rectangle2D;

public class ChainBomb extends TimeBomb {
    private float range;
    private boolean isInRange;
    public ChainBomb(float time){
        super(time);
        range = 50;
        isInRange = false;
    }
    public void detonateBombs(){
        Scene scene = getScene();
        if(scene==null) return;
        if(isInRange) return;
        Ellipse2D.Float mainBomb = new Ellipse2D.Float(getPosX()-range, getPosY()-range, range*2, range*2);
        for(Actor actor : scene.getActors()){
            if(actor instanceof ChainBomb && !((ChainBomb) actor).isActivated()){
                Rectangle2D.Float otherBomb = new Rectangle2D.Float(actor.getPosX()-8,actor.getPosY()-8, 16, 16);
                if(mainBomb.intersects(otherBomb)){
                    ((ChainBomb) actor).activate();
                }
            }
        }
    }
    @Override
    public void detonate() {
        super.detonate();
        detonateBombs();
    }
}
