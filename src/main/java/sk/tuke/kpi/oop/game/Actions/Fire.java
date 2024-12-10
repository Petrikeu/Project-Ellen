package sk.tuke.kpi.oop.game.actions;

import org.jetbrains.annotations.Nullable;
import sk.tuke.kpi.gamelib.framework.actions.AbstractAction;
import sk.tuke.kpi.oop.game.characters.Armed;

public class Fire<A extends Armed> extends AbstractAction<A> {
    private A armed;
    @Override
    public void setActor(@Nullable A actor) {
        super.setActor(actor);
        this.armed = actor;
    }
    @Override
    public void execute(float deltaTime) {
        if(armed==null || armed.getFirearm() == null) return;
        armed.getFirearm().fire();
        setDone(true);
    }
}
