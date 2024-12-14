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
import sk.tuke.kpi.oop.game.openables.LockedDoor;

import java.util.Objects;

import static sk.tuke.kpi.oop.game.openables.Door.DOOR_OPENED;
import static sk.tuke.kpi.oop.game.characters.Ripley.RIPLEY_DIED;
import static sk.tuke.kpi.oop.game.Ventilator.VENTILATOR_REPAIRED;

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
        ripley.getBackpack().add(new Hammer());
        ripley.getBackpack().add(new Wrench());
        ripley.getBackpack().add(new Hammer());

        ripley.getBackpack().add(new FireExtinguisher());

        /*if(backpack!=null){
            for(int i=0; i<backpack.getCapacity(); i++){
                backpack.add(null);
            }
        }*/
        scene.getGame().pushActorContainer(backpack);

        //zamykanie dveri
        /*for(Actor otherActor : scene.getActors()){
            if(otherActor instanceof LockedDoor) ((LockedDoor) otherActor).lock();
        }*/
        for(Actor otherActor : scene.getActors()){
            if(otherActor instanceof Door) ((Door) otherActor).close();
        }

        //ked otvori dvere, zacnu jej uberat hp
        scene.getMessageBus().subscribe(DOOR_OPENED, door ->{
            if (door==null) return;
            energyDecreaseLoop = new Loop<>(
                new ActionSequence<>(
                    new Invoke<Ripley>(() ->{
                        if (ripley.getHealth().getValue()>0){
                            ripley.getHealth().drain(1);
                            System.out.println("HEALTH: "+ripley.getHealth().getValue());
                        }
                    }),
                    new Wait<>(1)
                )
            ).scheduleFor(ripley);
        });

        Disposable movableListener = scene.getInput().registerListener(movableController);
        Disposable keeperListener = scene.getInput().registerListener(keepercontroller);
        //Disposable shooterListener = scene.getInput().registerListener(shooterController);

        scene.follow(ripley);

        scene.getMessageBus().subscribe(RIPLEY_DIED, deadRipley ->{
            movableListener.dispose();
            keeperListener.dispose();
        });
        /*scene.getMessageBus().subscribe(ALIEN_DIED, deadAlien ->{
            if(deadAlien!=null) scene.removeActor(deadAlien);
        });*/

        scene.getMessageBus().subscribe(DOOR_OPENED, door ->{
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
                if(((Door) otherActor).isOpen()){
                    scene.getGame().getOverlay().drawText("Well done!", 100, 100);
                }
            }
            if(otherActor instanceof Alien){
                ((Alien) otherActor).checkHealth();
            }
        }
    }
}
