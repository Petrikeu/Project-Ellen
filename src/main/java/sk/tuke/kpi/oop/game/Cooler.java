package sk.tuke.kpi.oop.game;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.framework.actions.Loop;
import sk.tuke.kpi.gamelib.graphics.Animation;

public class Cooler extends AbstractActor {
    private Reactor reactor;

    public Cooler(Reactor reactor){
        this.reactor = reactor;
        setAnimation(new Animation("sprites/fan.png", 32,32,0.2f));
    }
     void coolReactor(){
        this.reactor.decreaseTemperature(2);
    }

    @Override
    public void addedToScene(@NotNull Scene scene) {
        super.addedToScene(scene);

        new Loop<>(new Invoke<>(this::coolReactor)).scheduleFor(this);
    }
}
