package sk.tuke.kpi.oop.game;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.gamelib.framework.actions.Loop;

public class DefectiveLight extends Light {
    @Override
    public void addedToScene(@NotNull Scene scene) {
        super.addedToScene(scene);
        new Loop<>(new Invoke<>(this::updateAnimation)).scheduleFor(this);

    }
    @Override
    public void updateAnimation() {
        if(Math.random() < 0.02 && isLightOn() && isLightPowered()) {
                setAnimation(getLight_on());
        } else {
                setAnimation(getLight_off());
        }
    }
}
