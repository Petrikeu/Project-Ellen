package sk.tuke.kpi.oop.game;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.framework.actions.Loop;
import sk.tuke.kpi.gamelib.graphics.Animation;

public class Cooler extends AbstractActor {
    public Reactor reactor;
    public boolean CoolerisOn;

    public Animation normalCooler;

    public Cooler(Reactor reactor){
        CoolerisOn = false;
        this.reactor = reactor;
        normalCooler = new Animation("sprites/fan.png", 32,32,0.2f);
        setAnimation(normalCooler);
        normalCooler.pause();
    }
     public void coolReactor(){
        if(CoolerisOn && reactor != null) this.reactor.decreaseTemperature(1);
    }

    @Override
    public void addedToScene(@NotNull Scene scene) {
        super.addedToScene(scene);
        new Loop<>(new Invoke<>(this::coolReactor)).scheduleFor(this);
    }
    public void turnOn(){
        CoolerisOn = true;
        updateAnimation();
    }
    public void turnOff(){
        CoolerisOn = false;
        updateAnimation();
    }

    public void updateAnimation(){
        if(CoolerisOn) normalCooler.play();
        else normalCooler.pause();
    }
}
