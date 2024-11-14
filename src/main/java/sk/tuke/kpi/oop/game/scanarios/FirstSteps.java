package sk.tuke.kpi.oop.game.scanarios;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.SceneListener;
import sk.tuke.kpi.oop.game.characters.Ripley;
import sk.tuke.kpi.oop.game.controllers.MovableController;

public class FirstSteps implements SceneListener {

    @Override
    public void sceneInitialized(@NotNull Scene scene) {
        SceneListener.super.sceneInitialized(scene);
        Ripley player = new Ripley();
        MovableController movableController = new MovableController(player);

        scene.addActor(player, 0, 0);
        scene.getInput().registerListener(movableController);

    }
}
