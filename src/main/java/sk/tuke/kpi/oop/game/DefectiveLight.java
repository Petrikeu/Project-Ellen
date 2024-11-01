package sk.tuke.kpi.oop.game;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.Disposable;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.actions.ActionSequence;
import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.gamelib.actions.Wait;
import sk.tuke.kpi.gamelib.framework.actions.Loop;

public class DefectiveLight extends Light implements Repairable{
    private boolean isRepairing = false;
    private Disposable flickerCyklus;

    @Override
    public void addedToScene(@NotNull Scene scene) {
        super.addedToScene(scene);
        flickerCyklus = new Loop<>(new Invoke<>(this::flicking)).scheduleFor(this);
    }
    public void flicking(){
        if(Math.random() < 0.2) setOn(true);
        else setOn(false);
        updateAnimation();
    }
    public boolean repair(){
        if(flickerCyklus ==null) return false;
        if(isRepairing) return false;
        flickerCyklus.dispose();
        flickerCyklus =null;

        isRepairing = true;
        setOn(true);
        new ActionSequence<>(
            new Wait<>(10),
            new Invoke<>(() ->{
                //isRepairing = false;
                flickerCyklus = new Loop<>(new Invoke<>(this::flicking)).scheduleFor(this);
                //updateAnimation();
            })
        ).scheduleFor(this);
        return true;
    }
}
