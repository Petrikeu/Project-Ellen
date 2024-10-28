package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;

public class Controller extends AbstractActor {
    //public Switchable switchable;

    private Reactor reactor;
    //private Animation normalAnimation;

    public Controller(Reactor reactor){
        this.reactor = reactor;
        setAnimation(new Animation("sprites/switch.png"));
    }

    public void toggle(){
        if(reactor.isOn()) reactor.turnOff();
        else reactor.turnOn();
    }
}

