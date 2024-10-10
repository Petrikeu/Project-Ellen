package sk.tuke.kpi.oop.game;

import com.sun.jdi.ShortType;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;

public class Reactor extends AbstractActor {
    private int temperature;
    private int damage;

    private Animation normalAnimation;
    private Animation hotAnimation;
    private Animation brokenAnimation;
    private Animation hotAnimation2;

    public Reactor() {
        temperature = 0;
        damage = 0;

        // create animation object
        normalAnimation = new Animation("sprites/reactor_on.png", 80, 80, 0.1f, Animation.PlayMode.LOOP_PINGPONG);
        hotAnimation = new Animation("sprites/reactor_hot.png", 80, 80, 0.1f, Animation.PlayMode.LOOP_PINGPONG);
        brokenAnimation = new Animation("sprites/reactor_broken.png", 80, 80, 0.1f, Animation.PlayMode.LOOP_PINGPONG);

        hotAnimation2 = new Animation("sprites/reactor_hot.png", 80, 80, 0.05f, Animation.PlayMode.LOOP_PINGPONG);

        setAnimation(normalAnimation);
    }

    /*public void repairWith(Hammer hammer){
        if(hammer != null && hammer.getUses() > 0) {
            decreaseTemperature(decrement:200);
            hammer.use();
        }
    }*/
    public int getTemperature(){
        return temperature;
    }
    public int getDamage(){
        return damage;
    }
    public void updateAnimation(){
        if(this.temperature > 4000){
            setAnimation(hotAnimation);
        }
        if(this.temperature >= 6000) {
            setAnimation(brokenAnimation);
        }
        if(this.temperature <=4000){
            setAnimation(normalAnimation);
        }
        if(this.damage > 50) setAnimation(hotAnimation2);
    }
    public void increaseTemperature(int increment){

        if(increment < 0) return;

        if (this.damage>66) this.temperature += increment * 2;
        else if(this.damage >=33) this.temperature += (int)(increment*1.5);
        else this.temperature += increment;


        if(this.damage < (((this.temperature-2000)*100)/4000) && this.temperature > 2000){
                this.damage = ((this.temperature-2000)*100)/4000;
        }
        if(this.temperature >= 6000){
            this.damage = 100;
        }
        updateAnimation();
    }
    public void decreaseTemperature(int decrement){

        if(decrement < 0) return;

        if(this.damage >= 50 && this.damage <100) this.temperature -= decrement/2;
        else if(this.damage < 50) this.temperature -= decrement;

        updateAnimation();
    }
}
//pri svetle nezabudnut na electricity flow
