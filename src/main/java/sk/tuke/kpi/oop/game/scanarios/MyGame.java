package sk.tuke.kpi.oop.game.scanarios;

import org.jetbrains.annotations.Nullable;
import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.ActorFactory;
import sk.tuke.kpi.gamelib.SceneListener;
import sk.tuke.kpi.oop.game.*;
import sk.tuke.kpi.oop.game.behaviours.RandomlyMoving;
import sk.tuke.kpi.oop.game.characters.*;
import sk.tuke.kpi.oop.game.items.AccessCard;
import sk.tuke.kpi.oop.game.items.Ammo;
import sk.tuke.kpi.oop.game.items.Brick;
import sk.tuke.kpi.oop.game.items.Energy;
import sk.tuke.kpi.oop.game.openables.Door;
import sk.tuke.kpi.oop.game.openables.DoorOnButton;
import sk.tuke.kpi.oop.game.openables.LockedDoor;

public class MyGame implements SceneListener {
    public static class Factory implements ActorFactory {
        private DoorOnButton secondDoor;
        private DoorOnButton door1;
        private DoorOnButton door2;
        private DoorOnButton door3;
        private DoorOnButton door4;
        private DoorOnButton exitDoor;

        @Override
        public @Nullable Actor create(@Nullable String type, @Nullable String name) {
            if(name==null) return null;
            switch(name){
                case "ellen": return new Ripley();
                case "energy": return new Energy();
                case "ammo": return new Ammo();
                //cast 1
                case "locker": return new Locker();
                case "casual horizontal door": return new Door("casual horizontal door", Door.Orientation.HORIZONTAL);
                case "locked door": return new LockedDoor("door1", Door.Orientation.VERTICAL);
                case "card": return new AccessCard();
                case "second door": return secondDoor = new DoorOnButton("second door", Door.Orientation.HORIZONTAL);
                case "door switch": return new DoorSwitch(secondDoor);
                case "brick": return new Brick();
                case "door button": return new DoorButton(secondDoor);
                //2. cast
                case "south shooter": return new Shooter(Direction.SOUTH);
                case "north shooter": return new Shooter(Direction.NORTH);
                case "west shooter": return new Shooter(Direction.WEST);
                case "east shooter": return new Shooter(Direction.EAST);
                case "button door 1": return door1 = new DoorOnButton("door1", Door.Orientation.VERTICAL);
                case "button door 2": return door2 = new DoorOnButton("door2", Door.Orientation.VERTICAL);
                case "button door 3": return door3 = new DoorOnButton("door3", Door.Orientation.VERTICAL);
                case "button 1": return new DoorButton(door1);
                case "button 2": return new DoorButton(door2);
                case "button 3": return new DoorButton(door3);
                //3. cast
                case "casual vertical": return new Door("casual vertical door", Door.Orientation.VERTICAL);
                case "button door 4": return door4 = new DoorOnButton("door4", Door.Orientation.HORIZONTAL);
                case "button 4": return new DoorButton(door4);
                case "alien": return new Alien(100, new RandomlyMoving());
                case "motherAlien" : return new MotherAlien(500, new RandomlyMoving());
                //4. cast
                case "hot door":
                    return new Door("hot door", Door.Orientation.HORIZONTAL);
                case "ventilator":
                    return new Ventilator();
                //5. cast
                case "laserWeapon":
                    return new LaserWeapon(Direction.EAST);
                case "exit door":
                    return exitDoor = new DoorOnButton("exit door", Door.Orientation.VERTICAL);
                case "exit button":
                    return new DoorButton(exitDoor);
                default:
                    return null;
            }
        }
    }
}
