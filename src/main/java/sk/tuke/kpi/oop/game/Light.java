package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;

public class Light extends AbstractActor {
    private boolean isPowered;
    private boolean isOn;

    private Animation light_on;
    private Animation light_off;

    public Light() {
        isPowered = false;
        isOn = false;

        light_on = new Animation(("sprites/light_on.png"));
        light_off = new Animation(("sprites/light_off.png"));

        updateAnimation();
    }
    public void updateAnimation(){
        if(isPowered && isOn) {
            setAnimation(light_on);
        } else {
            setAnimation(light_off);
        }
    }
    public void toggle(){
        isOn = !isOn;
        updateAnimation();
    }
    public void setElectricityFlow(boolean electricity){
        this.isPowered = electricity;
        updateAnimation();
    }

    public boolean isLightPowered() {
        return isPowered;
    }

    public boolean isLightOn() {
        return isOn;
    }

    public Animation getLight_on() {
        return light_on;
    }
    public Animation getLight_off() {
        return light_off;
    }
}
