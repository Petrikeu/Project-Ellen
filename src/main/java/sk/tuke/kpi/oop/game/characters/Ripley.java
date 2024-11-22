package sk.tuke.kpi.oop.game.characters;

import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.oop.game.Keeper;
import sk.tuke.kpi.oop.game.Movable;
import sk.tuke.kpi.oop.game.items.Backpack;

public class Ripley extends AbstractActor implements Movable, Keeper {
    private int energy = 99;
    public int speed = 2;
    private int ammo = 490;
    private final Backpack backpack;

    public Ripley() {
        super("Ellen");
        Animation normalAnimation = new Animation("sprites/player.png", 32, 32, 0.1f, Animation.PlayMode.LOOP_PINGPONG);
        setAnimation(normalAnimation);
        this.backpack = new Backpack("HUHUHUHUHUH", 10);
    }
    @Override
    public int getSpeed() {
        return speed;
    }
    public int getEnergy(){
        return energy;
    }
    public void setEnergy(int energy){
        this.energy = energy;
    }
    public void setAmmo(int ammo){
        this.ammo = ammo;
    }
    public int getAmmo(){
        return ammo;
    }
    @Override
    public Backpack getBackpack() {
        return this.backpack;
    }
}
