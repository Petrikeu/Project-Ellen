package sk.tuke.kpi.oop.game.actions;

import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.framework.actions.AbstractAction;
import sk.tuke.kpi.oop.game.items.Usable;

public class Use<U extends Usable<A>, A extends Actor> extends AbstractAction<A> {
    private final U usableActor;
    public Use(U usableActor){
        this.usableActor = usableActor;
    }

    @Override
    public void execute(float deltaTime) {
        if(getActor()!=null && usableActor!=null){
            usableActor.useWith(getActor());
        }
        setDone(true);
    }
}
