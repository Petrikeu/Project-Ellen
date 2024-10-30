package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;

public class PowerSwitch extends AbstractActor {
    private Switchable device;

    public PowerSwitch(Switchable device){
        this.device = device;
        setAnimation(new Animation("sprites/switch.png"));
        updateAnimation();
    }
    public Switchable getDevice(){
        return device;
    }
    public void switchOn(){
        if(device!=null) device.turnOn();
        updateAnimation();
    }
    public void switchOff(){
        if(device!=null) device.turnOff();
        updateAnimation();
    }
    private void updateAnimation(){
    }
}

