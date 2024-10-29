package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;
//import sk.tuke.kpi.gamelib.graphics.Color;

public class PowerSwitch extends AbstractActor {
    private Switchable device;
    //private Animation normalAnimation;

    public PowerSwitch(Switchable device){
        this.device = device;
        setAnimation(new Animation("sprites/switch.png"));
        //setAnimation(normalAnimation);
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
        /*if(device!=null && device.isOn()){
            getAnimation().setTint(Color.WHITE);
        } else{
            getAnimation().setTint(Color.GRAY);
        }*/
    }
}

