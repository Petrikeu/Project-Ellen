package sk.tuke.kpi.oop.game;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.oop.game.actions.PerpetualReactorHeating;

import java.util.HashSet;
import java.util.Set;

public class Reactor extends AbstractActor implements Switchable, Repairable{
    private int temperature;
    private int damage;
    private boolean stav;
    private Set<EnergyConsumer> devices;

    private Animation normalAnimation;
    private Animation hotAnimation;
    private Animation brokenAnimation;
    private Animation hotAnimation2;
    private Animation reactorNormal;
    private Animation reactor_extinguished;

    //private EnergyConsumer connectedDevice;

    @Override
    public void addedToScene(@NotNull Scene scene) {
        super.addedToScene(scene); //super ma referenciu rodica
        //1
        scene.scheduleAction(new PerpetualReactorHeating(1), this);
        //2
        //new PerpetualReactorHeating().scheduleFor(this);
    }

    public Reactor() {
        temperature = 0;
        damage = 0;
        stav = false;
        devices = new HashSet<>();


        // create animation object
        normalAnimation = new Animation("sprites/reactor_on.png", 80, 80, 0.1f, Animation.PlayMode.LOOP_PINGPONG);
        hotAnimation = new Animation("sprites/reactor_hot.png", 80, 80, 0.1f, Animation.PlayMode.LOOP_PINGPONG);
        brokenAnimation = new Animation("sprites/reactor_broken.png", 80, 80, 0.1f, Animation.PlayMode.LOOP_PINGPONG);
        hotAnimation2 = new Animation("sprites/reactor_hot.png", 80, 80, 0.05f, Animation.PlayMode.LOOP_PINGPONG);
        reactorNormal = new Animation("sprites/reactor.png");
        reactor_extinguished = new Animation("sprites/reactor_extinguished.png");
        updateAnimation();
    }
    public boolean extinguish(){
        if(damage<100) return false;
        //fire.use();
        this.temperature = 4000;
        setAnimation(reactor_extinguished);
        return true;
    }
    public boolean repair(){
        if(damage<=0 || damage>=100){
            return false;
        }
        int originalDamage = damage;

        if(damage > 0 && damage < 100) damage -= 50;
        if(damage < 0) damage = 0;

        int newTemperature = 2000 + ((originalDamage-50)*4000/100);
        if(newTemperature < this.temperature) this.temperature = newTemperature;
        updateAnimation();
        return true;
    }
    /*public void addLight(Light light){
        removeLight();
        this.light = light;
        if(stav) this.light.setElectricityFlow(true);
    }
    public void removeLight(){
        if(light == null) return;
        this.light.setElectricityFlow(false);
        this.light = null;
    }*/
    public void addDevice(EnergyConsumer device){
        if(device==null) return;
        devices.add(device);
        if(stav) device.setPowered(true);

    }
    public void removeDevice(EnergyConsumer device){
        /*if(connectedDevice==null) return;
        connectedDevice.setPowered(false);
        connectedDevice = null;*/
        devices.remove(device);
        if(device!=null) device.setPowered(false);
        //updateAnimation();
    }
    private void updatePower(boolean powerStatus){
        for(EnergyConsumer device : devices){
            device.setPowered(powerStatus);
        }
    }
    public void turnOn(){
        stav = true;
        //if(connectedDevice!=null) connectedDevice.setPowered(true);
        updatePower(true);
        updateAnimation();
    }
    public void turnOff(){
        stav = false;
        //if(connectedDevice!=null) connectedDevice.setPowered(false);
        updatePower(false);
        updateAnimation();
    }
    public boolean isOn(){
        return stav;
    }
    public int getTemperature(){
        return temperature;
    }
    public int getDamage(){
        return damage;
    }
    public void updateAnimation(){
        if(temperature > 4000) setAnimation(hotAnimation);
        if(temperature >= 6000) {
            setAnimation(brokenAnimation);
            stav = false;
            return;
        }
        if(temperature <=4000) setAnimation(normalAnimation);
        if(damage > 50) setAnimation(hotAnimation2);
        if(!stav) setAnimation(reactorNormal);
    }
    public void increaseTemperature(int increment){
        if(!stav) return;
        if(increment < 0) return;

        if (damage>66) temperature += increment * 2;
        else if(damage >=33) temperature += (int)(increment*1.5);
        else temperature += increment;


        if(damage < (((temperature-2000)*100)/4000) && temperature > 2000){
                damage = ((temperature-2000)*100)/4000; //zmena pri float
        }
        if(temperature >= 6000){
            damage = 100;
            stav = false;
            updatePower(false);
        }
        updateAnimation();
    }
    public void decreaseTemperature(int decrement){
        if(!stav) return;
        if(decrement < 0) return;

        if(temperature < 0) temperature = 0;
        if(damage >= 50 && damage <100) temperature -= decrement/2;
        else if(damage < 50) temperature -= decrement;
        updateAnimation();
    }
}
