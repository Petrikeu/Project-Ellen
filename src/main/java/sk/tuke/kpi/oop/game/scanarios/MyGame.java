package sk.tuke.kpi.oop.game.scanarios;

import org.jetbrains.annotations.Nullable;
import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.ActorFactory;
import sk.tuke.kpi.gamelib.SceneListener;
import sk.tuke.kpi.oop.game.behaviours.RandomlyMoving;
import sk.tuke.kpi.oop.game.Locker;
import sk.tuke.kpi.oop.game.Ventilator;
import sk.tuke.kpi.oop.game.characters.Alien;
import sk.tuke.kpi.oop.game.characters.Ripley;
import sk.tuke.kpi.oop.game.items.AccessCard;
import sk.tuke.kpi.oop.game.items.Ammo;
import sk.tuke.kpi.oop.game.items.Energy;
import sk.tuke.kpi.oop.game.openables.Door;
import sk.tuke.kpi.oop.game.openables.LockedDoor;

public class MyGame implements SceneListener {
    public static class Factory implements ActorFactory {
        @Override
        public @Nullable Actor create(@Nullable String type, @Nullable String name) {
            if(name==null) return null;
            switch(name){
                case "ellen":
                    return new Ripley();
                case "energy":
                    return new Energy();
                case "ammo":
                    return new Ammo();
                case "locker":
                    return new Locker();
                case "first door":
                    LockedDoor lockedDoor = new LockedDoor(Door.Orientation.VERTICAL);
                    return lockedDoor;
                case "first card":
                    return new AccessCard();
                case "second door":
                    Door secondDoor = new Door(Door.Orientation.HORIZONTAL);
                    return secondDoor;
                case "ventilator": return new Ventilator();
                case "alien": return new Alien(100, new RandomlyMoving());
                default:
                    return null;
            }
        }
    }

    /*@Override
    public void sceneInitialized(@NotNull Scene scene) {
        SceneListener.super.sceneInitialized(scene);
        Ripley ripley = scene.getFirstActorByType(Ripley.class);
        ripley.getHealth().setActualHealth(10);
        ripley.setAmmo(10);
        Ventilator ventilator = (Ventilator) scene.getFirstActorByName("ventilator");
        Locker locker = (Locker) scene.getFirstActorByName("locker");

    }*/
}
