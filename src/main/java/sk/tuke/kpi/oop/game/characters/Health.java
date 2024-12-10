package sk.tuke.kpi.oop.game.characters;

import java.util.Stack;

public class Health {
    private int actualHealth;
    private int maxHealth;
    private Stack<FatigueEffect> effects;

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
        if(actualHealth + amount >= maxHealth){
            actualHealth = maxHealth;
            return;
        }
        actualHealth += amount;
    }
    public void restore(){
        actualHealth = maxHealth;
    }
    public void drain(int amount){
        if(actualHealth - amount <= 0){
            System.out.println("ZOMREL SI");
            actualHealth = 0;
            if(effects==null) return;
            for(FatigueEffect otherEffect : effects){
                otherEffect.apply();
                //MOZNO TREBA ODSTRANIT AJ ZO STACKU
            }
            return;
        }
        actualHealth -= amount;
    }
    public void exhaust(){
        actualHealth = 0;
        drain(100); //ODPOCITAT MAXIMUM ABY ZOMREL AJ TAK
    }

    public void setActualHealth(int actualHealth){
        this.actualHealth = actualHealth;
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
