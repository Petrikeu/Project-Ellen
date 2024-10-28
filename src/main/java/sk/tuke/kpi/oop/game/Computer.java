package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;

public class Computer extends AbstractActor {


    public Computer(){ //most of the time it is public

        Animation normalAnimation = new Animation("sprites/computer.png",80, 48, 0.2f);
        setAnimation(normalAnimation);
    }

    public int add(int x, int y) { return x + y; }
    public int sub(int x, int y) { return x - y; }

    public float add(float x, float y) { return x + y; }
    public float sub(float x, float y) { return x - y; }

}
