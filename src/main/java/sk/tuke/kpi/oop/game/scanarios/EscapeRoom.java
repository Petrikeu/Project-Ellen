package sk.tuke.kpi.oop.game.scanarios;

import org.jetbrains.annotations.Nullable;
import sk.tuke.kpi.gamelib.*;
import sk.tuke.kpi.oop.game.Behaviours.Observing;
import sk.tuke.kpi.oop.game.Behaviours.RandomlyMoving;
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
            if(name==null) return null;
            switch(name){
                case "ellen":
                    return new Ripley();
                case "energy":
                    return new Energy();
                case "front door":
                    return new Door(Door.Orientation.VERTICAL);
                case "back door":
                    return new Door(Door.Orientation.HORIZONTAL);
                case "alien":
                    if(Objects.equals(type, "running")) return new Alien(new RandomlyMoving());
                    else if(Objects.equals(type, "waiting1")){
                        return new Alien(
                            new Observing<>(
                                Door.DOOR_OPENED,
                                door -> door instanceof Door && Objects.equals(door.getName(), "front door"),
                                new RandomlyMoving()
                            )
                        );
                    }else if(Objects.equals(type, "waiting2")){
                        return new Alien(
                            new Observing<>(
                                Door.DOOR_OPENED,
                                door -> door instanceof Door && Objects.equals(door.getName(), "back door"),
                                new RandomlyMoving()
                            )
                        );
                    }
                    else return new Alien(null);
                case "ammo":
                    return new Ammo();
                case "alien mother":
                    if(Objects.equals(type, "running")) return new MotherAlien(new RandomlyMoving());
                    else return new MotherAlien(null);
                default:
                    return null;
            }

            /*switch(type){
                case "vertical":
                    return new Door(Door.Orientation.VERTICAL);
                case "horizontal":
                    return new Door(Door.Orientation.HORIZONTAL);
                default:
                    return null;
            }*/
        }
    }
    /*private Direction randomDirection(){
        Direction[] directions = Direction.values();
        int random = (int) (Math.random()* directions.length);
        return directions[random];
    }*/
    /*@Override
    public void sceneCreated(@NotNull Scene scene) {
    }*/
}
