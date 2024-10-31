package sk.tuke.kpi.oop.game;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.framework.actions.Loop;
import sk.tuke.kpi.gamelib.graphics.Animation;

public class Cooler extends AbstractActor implements Switchable{
    private Reactor reactor;
    private boolean isOn;
    private Animation normalCooler;

    public Cooler(Reactor reactor){
        isOn = false;
        this.reactor = reactor;
        normalCooler = new Animation("sprites/fan.png", 32,32,0.2f);
        setAnimation(normalCooler);
        normalCooler.pause();
    }
     public void coolReactor(){
        if(reactor != null) {
            if (getReactor().getDamage() == 100) isOn = false;
        }
        if(isOn && reactor != null) this.reactor.decreaseTemperature(1);
        updateAnimation();
    }
    @Override
    public void addedToScene(@NotNull Scene scene) {
        super.addedToScene(scene);
        new Loop<>(new Invoke<>(this::coolReactor)).scheduleFor(this);
    }
    public void turnOn(){
        isOn = true;
        updateAnimation();
    }
    public void turnOff(){
        isOn = false;
        updateAnimation();
    }
    @Override
    public boolean isOn() {
        return isOn;
    }
    public void updateAnimation(){
        if(isOn) normalCooler.play();
        else normalCooler.pause();
    }
    public boolean coolerIsOn() {
        return isOn;
    }
    public Reactor getReactor() {
        return reactor;
    }
    public Animation getNormalCooler() {
        return normalCooler;
    }
}
