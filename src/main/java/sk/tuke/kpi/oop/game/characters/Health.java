package sk.tuke.kpi.oop.game.characters;

import java.util.Stack;

public class Health {
    private int actualHealth;
    private int maxHealth;
    private Stack<FatigueEffect> effects;
    private boolean fatigued;

    public Health(int actualHealth, int maxHealth) {
        this.actualHealth = actualHealth;
        this.maxHealth = maxHealth;
        effects = new Stack<>();
    }
    public Health(int health){
        this.actualHealth = health;
    }
    public int getValue(){
        return actualHealth;
    }
    public void refill(int amount){
        if(actualHealth==maxHealth) return;
        if(actualHealth + amount >= maxHealth){
            actualHealth = maxHealth;
            return;
        }
        actualHealth += amount;
    }
    public void restore(){
        if(actualHealth==maxHealth) return;
        actualHealth = maxHealth;
    }
    public void drain(int amount){
        if(amount<0) return;
        if(actualHealth>0) actualHealth -= amount;
        if(effects==null) return;
        if(actualHealth<=0 && !fatigued){
            actualHealth = 0;
            fatigued = true;
            for (FatigueEffect otherEffect : effects){
                otherEffect.apply();
            }
        }
    }
    public void exhaust(){
        if(actualHealth>0) actualHealth = 0;
        drain(0);
    }
    @FunctionalInterface
    public interface FatigueEffect{
        void apply();
    }
    public void onFatigued(FatigueEffect effect){
        if(effect!=null){
            effects.add(effect);
        }
    }
}
