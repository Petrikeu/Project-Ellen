package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;

public class Light extends AbstractActor implements Switchable, EnergyConsumer{
    private boolean isPowered;
    private boolean isOn;

    private Animation lightoOn;
    private Animation lightOff;

    public Light() {
        isPowered = false;
        isOn = false;

        lightoOn = new Animation(("sprites/light_on.png"));
        lightOff = new Animation(("sprites/light_off.png"));

        updateAnimation();
    }
    public void updateAnimation(){
        if(isPowered && isOn) {
            setAnimation(lightoOn);
        } else {
            setAnimation(lightOff);
        }
    }
    @Override
    public void turnOff() {
        isOn = false;
        updateAnimation();
    }

    @Override
    public boolean isOn() {
        return isOn;
    }

    @Override
    public void turnOn() {
        isOn = true;
        updateAnimation();
    }
    public boolean isLightPowered() {
        return isPowered;
    }
    public boolean isLightOn() {
        return isOn;
    }
    public void setOn(boolean on) {
        isOn = on;
    }
    public Animation getLighton() {
        return lightoOn;
    }
    public Animation getLightoff() {
        return lightOff;
    }

    @Override
    public void setPowered(boolean powered) {
        this.isPowered = powered;
        updateAnimation();
    }
    public void toggle(){
        isOn = !isOn;
        updateAnimation();
    }
}
