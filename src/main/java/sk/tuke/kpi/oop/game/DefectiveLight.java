package sk.tuke.kpi.oop.game;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.actions.ActionSequence;
import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.gamelib.actions.Wait;
import sk.tuke.kpi.gamelib.framework.actions.Loop;

public class DefectiveLight extends Light implements Repairable{
    private boolean isRepairing = false;

    @Override
    public void addedToScene(@NotNull Scene scene) {
        super.addedToScene(scene);
        new Loop<>(new Invoke<>(this::updateAnimation)).scheduleFor(this);
    }
    @Override
    public void updateAnimation() {
        if(isRepairing){
            setAnimation(getLighton());
        }else {
            if (Math.random() < 0.2 && isLightPowered()) {
                //turnOn()
                setOn(true);
                setAnimation(getLighton());
            } else {
                setOn(false);
                //turnOff();
                setAnimation(getLightoff());
            }
        }
    }
    public boolean repair(){
        if(isRepairing) return false;
        isRepairing = true;
        setOn(true);
        new ActionSequence<>(
            new Wait<>(10),
            new Invoke<>(() ->{
                isRepairing = false;
                updateAnimation();
            })
        ).scheduleFor(this);
        return true;
    }
}
