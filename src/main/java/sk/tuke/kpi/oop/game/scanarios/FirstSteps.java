package sk.tuke.kpi.oop.game.scanarios;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.*;
import sk.tuke.kpi.gamelib.actions.ActionSequence;
import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.gamelib.actions.Wait;
import sk.tuke.kpi.gamelib.framework.actions.Loop;
import sk.tuke.kpi.oop.game.Ventilator;
import sk.tuke.kpi.oop.game.characters.Alien;
import sk.tuke.kpi.oop.game.characters.Ripley;
import sk.tuke.kpi.oop.game.controllers.KeeperController;
import sk.tuke.kpi.oop.game.controllers.MovableController;
import sk.tuke.kpi.oop.game.controllers.ShooterController;
import sk.tuke.kpi.oop.game.items.*;
import sk.tuke.kpi.oop.game.openables.Door;
import sk.tuke.kpi.oop.game.openables.DoorOnButton;

import java.util.Objects;

import static sk.tuke.kpi.oop.game.characters.Ripley.RIPLEY_DIED;
import static sk.tuke.kpi.oop.game.Ventilator.VENTILATOR_REPAIRED;
import static sk.tuke.kpi.oop.game.openables.Door.HOT_DOOR_OPENED;


public class FirstSteps implements SceneListener {
    private Disposable energyDecreaseLoop;
    @Override
    public void sceneInitialized(@NotNull Scene scene) {
        SceneListener.super.sceneInitialized(scene);
        Ripley ripley = scene.getFirstActorByType(Ripley.class);
        if(ripley==null){
            System.out.println("Ripley not found in the scene.");
            return;
        }
        MovableController movableController = new MovableController(ripley);
        KeeperController keepercontroller = new KeeperController(ripley);
        ShooterController shooterController = new ShooterController(ripley);
        scene.getInput().registerListener(shooterController);

        Backpack backpack = ripley.getBackpack();
        ripley.getBackpack().add(new Brick());

        scene.getGame().pushActorContainer(backpack);

        //ked otvori dvere, zacnu jej uberat hp
        scene.getMessageBus().subscribe(HOT_DOOR_OPENED, door ->{
            if (door==null) return;
            energyDecreaseLoop = new Loop<>(
                new ActionSequence<>(
                    new Invoke<Ripley>(() ->{
                            ripley.getHealth().drain(1);
                            System.out.println("HEALTH: "+ripley.getHealth().getValue());
                    }),
                    new Wait<>(0.5F)
                )
            ).scheduleFor(ripley);
        });

        Disposable movableListener = scene.getInput().registerListener(movableController);
        Disposable keeperListener = scene.getInput().registerListener(keepercontroller);

        scene.follow(ripley);

        scene.getMessageBus().subscribe(RIPLEY_DIED, deadRipley ->{
            movableListener.dispose();
            keeperListener.dispose();
        });

        scene.getMessageBus().subscribe(HOT_DOOR_OPENED, door ->{
            scene.getMessageBus().subscribe(VENTILATOR_REPAIRED, (Ventilator ventilator) ->{
                energyDecreaseLoop.dispose();
            });
        });

    }
    @Override
    public void sceneUpdating(@NotNull Scene scene) {
        Ripley ripley = scene.getFirstActorByType(Ripley.class);
        if(ripley!=null){
            ripley.showRipleyState();
        }
        for(Actor otherActor : scene.getActors()){
            if(Objects.equals(otherActor.getName(), "exit door")){
                if(((DoorOnButton) otherActor).isOpen()){
                    scene.getGame().getOverlay().drawText("Well done!", 100, 100);
                }
            }
            if(otherActor instanceof Alien){
                ((Alien) otherActor).checkHealth();
            }
        }
    }
}
