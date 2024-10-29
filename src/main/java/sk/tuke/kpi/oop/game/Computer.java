package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;

public class Computer extends AbstractActor implements EnergyConsumer{
    private boolean isPowered;
    private Animation normalAnimation;

    public Computer(){ //most of the time it is public
        isPowered = false;
        normalAnimation = new Animation("sprites/computer.png",80, 48, 0.2f);
        setAnimation(normalAnimation);
        updateAnimation();
    }
    public int add(int x, int y) {
        if(!isPowered) return 0;
        return x + y;
    }
    public int sub(int x, int y) {
        if(!isPowered) return 0;
        return x - y;
    }
    public float add(float x, float y) {
        if(!isPowered) return 0;
        return x + y;
    }
    public float sub(float x, float y) {
        if(!isPowered) return 0;
        return x - y;
    }
    @Override
    public void setPowered(boolean powered) {
        this.isPowered = powered;
        updateAnimation();
    }
    public void updateAnimation() {
        if (isPowered) normalAnimation.play();
        else normalAnimation.pause();
    }
}
