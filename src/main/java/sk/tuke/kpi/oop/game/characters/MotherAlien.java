package sk.tuke.kpi.oop.game.characters;

import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.oop.game.behaviours.Behaviour;

public class MotherAlien extends Alien {
    private int actualHealth;
    private Health health;
    private Behaviour<? super Alien> behaviour;

    public MotherAlien(int healthValue, Behaviour<? super Alien> behaviour){
        super(healthValue, behaviour);
        setAnimation(new Animation("sprites/mother.png", 112, 162, 0.2f));
        getAnimation().stop();
        actualHealth = 200;
        health = new Health(actualHealth, 200);
        this.behaviour = behaviour;
    }
}
