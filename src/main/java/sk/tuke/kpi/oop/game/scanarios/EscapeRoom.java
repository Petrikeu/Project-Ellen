package sk.tuke.kpi.oop.game.scanarios;

import org.jetbrains.annotations.Nullable;
import sk.tuke.kpi.gamelib.*;
import sk.tuke.kpi.oop.game.behaviours.Observing;
import sk.tuke.kpi.oop.game.behaviours.RandomlyMoving;
import sk.tuke.kpi.oop.game.characters.Alien;
import sk.tuke.kpi.oop.game.characters.MotherAlien;
import sk.tuke.kpi.oop.game.characters.Ripley;
import sk.tuke.kpi.oop.game.items.Ammo;
import sk.tuke.kpi.oop.game.items.Energy;
import sk.tuke.kpi.oop.game.openables.Door;

import java.util.Objects;

public class EscapeRoom implements SceneListener {

    public static class Factory implements ActorFactory {
        @Override
        public @Nullable Actor create(@Nullable String type, @Nullable String name) {
            if (name == null) return null;
            switch(name){
                case "ellen":
                    return new Ripley();
                case "energy":
                    return new Energy();
                case "ammo":
                    return new Ammo();
                case "front door":
                    return new Door("front door", Door.Orientation.VERTICAL);
                case "back door":
                    return new Door("back door", Door.Orientation.HORIZONTAL);
                case "exit door":
                    return new Door("exit door", Door.Orientation.VERTICAL);
                 case "alien":
                    if(Objects.equals(type, "running")) return new Alien(100, new RandomlyMoving());
                    else if(Objects.equals(type, "waiting1")) {
                        return new Alien(100,
                            new Observing<>(
                                Door.DOOR_OPENED,
                                door -> door != null && Objects.equals(door.getName(), "front door"),
                                new RandomlyMoving()
                            )
                        );
                    }else if(Objects.equals(type, "waiting2")){
                        return new Alien(100,
                            new Observing<>(
                                Door.DOOR_OPENED,
                                door -> door != null && Objects.equals(door.getName(), "back door"),
                                new RandomlyMoving()
                            )
                        );
                    }
                    else return new Alien();
                case "alien mother":
                    if(Objects.equals(type, "running")) return new MotherAlien(200, new RandomlyMoving());
                    else if(Objects.equals(type, "waiting2")){
                        return new MotherAlien(200,
                            new Observing<>(
                                Door.DOOR_OPENED,
                                door -> door != null && Objects.equals(door.getName(), "back door"),
                                new RandomlyMoving()
                            )
                        );
                    }
                    else return new MotherAlien(200,null);
                default:
                    return null;
            }
        }
    }
    /*@Override
    public void sceneCreated(@NotNull Scene scene) {
    }*/
}
