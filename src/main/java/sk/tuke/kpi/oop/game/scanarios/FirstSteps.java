package sk.tuke.kpi.oop.game.scanarios;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.GameApplication;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.SceneListener;
import sk.tuke.kpi.oop.game.characters.Ripley;
import sk.tuke.kpi.oop.game.controllers.KeeperController;
import sk.tuke.kpi.oop.game.controllers.MovableController;
import sk.tuke.kpi.oop.game.items.*;

public class FirstSteps implements SceneListener {

    @Override
    public void sceneInitialized(@NotNull Scene scene) {
        SceneListener.super.sceneInitialized(scene);
        Ripley ripley = new Ripley();
        MovableController movableController = new MovableController(ripley);
        KeeperController keepercontroller = new KeeperController(ripley);
        Energy energy = new Energy();
        Ammo ammo = new Ammo();
        Hammer hammer = new Hammer();
        Backpack backpack = ripley.getBackpack();
        //backpack.add(new Hammer());
        System.out.println("Backpack content: " + ripley.getBackpack().getContent());

        backpack.add(new Wrench());
        scene.getGame().pushActorContainer(backpack);
        backpack.add(new FireExtinguisher());
        //backpack.shift();

        scene.addActor(ripley, 0, 0);
        scene.getInput().registerListener(movableController);
        scene.getInput().registerListener(keepercontroller);
        scene.addActor(energy, 100,100);
        scene.addActor(ammo, 50, 50);
        scene.addActor(hammer, 150, 150);

    }
    @Override
    public void sceneUpdating(@NotNull Scene scene) {
        Ripley ripley = scene.getFirstActorByType(Ripley.class); //vrati ripley
        int windowHeight = scene.getGame().getWindowSetup().getHeight();
        int yTextPos = windowHeight - GameApplication.STATUS_LINE_OFFSET;
        scene.getGame().getOverlay().drawText("Energy: " + ripley.getEnergy(), 120, yTextPos);
        scene.getGame().getOverlay().drawText("Ammo: " + ripley.getAmmo(), 250, yTextPos);
    }
}
