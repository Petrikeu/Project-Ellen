package sk.tuke.kpi.oop.game;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.oop.game.Actions.PerpetualReactorHeating;
import sk.tuke.kpi.oop.tools.FireExtinguisher;
import sk.tuke.kpi.oop.tools.Hammer;

public class Reactor extends AbstractActor {
    private int temperature;
    private int damage;
    private boolean stav;
    private Light light;

    private Animation normalAnimation;
    private Animation hotAnimation;
    private Animation brokenAnimation;
    private Animation hotAnimation2;
    private Animation reactor;
    private Animation reactor_extinguished;


    @Override
    public void addedToScene(@NotNull Scene scene) {
        super.addedToScene(scene); //super ma referenciu rodica
        //1
        scene.scheduleAction(new PerpetualReactorHeating(), this);
        //2
        new PerpetualReactorHeating().scheduleFor(this);
    }

    public Reactor() {
        temperature = 0;
        damage = 0;
        stav = false;

        // create animation object
        normalAnimation = new Animation("sprites/reactor_on.png", 80, 80, 0.1f, Animation.PlayMode.LOOP_PINGPONG);
        hotAnimation = new Animation("sprites/reactor_hot.png", 80, 80, 0.1f, Animation.PlayMode.LOOP_PINGPONG);
        brokenAnimation = new Animation("sprites/reactor_broken.png", 80, 80, 0.1f, Animation.PlayMode.LOOP_PINGPONG);
        hotAnimation2 = new Animation("sprites/reactor_hot.png", 80, 80, 0.05f, Animation.PlayMode.LOOP_PINGPONG);
        reactor = new Animation("sprites/reactor.png");
        reactor_extinguished = new Animation("sprites/reactor_extinguished.png");

        updateAnimation();
    }
    public void extinguishWith(FireExtinguisher fire){
        if(fire != null && this.damage == 100) {
            fire.use();
            this.temperature = 4000;
            setAnimation(reactor_extinguished);
        }
    }
    public void repairWith(Hammer hammer){
        if(hammer != null && this.damage > 0 && this.damage <100) {
            int originalDamage = this.damage;

            if(this.damage > 0) hammer.use();
            if(this.damage > 0 && this.damage < 100) this.damage -= 50;
            if(this.damage < 0) this.damage = 0;

            int newTemperature = 2000 + ((originalDamage-50)*4000/100);
            if(newTemperature < this.temperature) this.temperature = newTemperature;
            updateAnimation();
        }
    }
    public void addLight(Light light){
        removeLight();
        this.light = light;
        if(stav) this.light.setElectricityFlow(true);
    }
    public void removeLight(){
        if(light == null) return;
        this.light.setElectricityFlow(false);
        this.light = null;
    }
    public void turnOn(){
        stav = true;
        if(light!=null) light.setElectricityFlow(true);
        updateAnimation();
    }
    public void turnOff(){
        stav = false;
        if(light!=null) light.setElectricityFlow(false);
        updateAnimation();
    }
    public boolean isRunning(){
        return this.stav; //nemusi byt this
    }

    public int getTemperature(){
        return temperature;
    }
    public int getDamage(){
        return damage;
    }
    public void updateAnimation(){
        if(this.temperature > 4000) setAnimation(hotAnimation);
        if(this.temperature >= 6000) {
            setAnimation(brokenAnimation);
            this.stav = false;
            return;
        }
        if(this.temperature <=4000) setAnimation(normalAnimation);
        if(this.damage > 50) setAnimation(hotAnimation2);
        //if(this.stav == true) setAnimation(normalAnimation);
        if(!this.stav) setAnimation(reactor);
    }
    public void increaseTemperature(int increment){
        if(!this.stav) return;
        if(increment < 0) return;

        if (this.damage>66) this.temperature += increment * 2;
        else if(this.damage >=33) this.temperature += (int)(increment*1.5);
        else this.temperature += increment;


        if(this.damage < (((this.temperature-2000)*100)/4000) && this.temperature > 2000){
                this.damage = ((this.temperature-2000)*100)/4000;
        }
        if(this.temperature >= 6000){
            this.damage = 100;
            this.stav = false;
        }
        updateAnimation();
    }
    public void decreaseTemperature(int decrement){
        if(!this.stav) return;
        if(decrement < 0) return;

        if(this.temperature < 0) this.temperature = 0;
        if(this.damage >= 50 && this.damage <100) this.temperature -= decrement/2;
        else if(this.damage < 50) this.temperature -= decrement;
        updateAnimation();
    }

}
//pri svetle nezabudnut na electricity flow
