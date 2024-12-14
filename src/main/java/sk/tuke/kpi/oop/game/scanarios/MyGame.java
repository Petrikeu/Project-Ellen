package sk.tuke.kpi.oop.game.scanarios;

import org.jetbrains.annotations.Nullable;
import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.ActorFactory;
import sk.tuke.kpi.gamelib.SceneListener;
import sk.tuke.kpi.oop.game.*;
import sk.tuke.kpi.oop.game.behaviours.FollowingRipley;
import sk.tuke.kpi.oop.game.behaviours.RandomlyMoving;
import sk.tuke.kpi.oop.game.characters.Alien;
import sk.tuke.kpi.oop.game.characters.MotherAlien;
import sk.tuke.kpi.oop.game.characters.Ripley;
import sk.tuke.kpi.oop.game.characters.Shooter;
import sk.tuke.kpi.oop.game.items.AccessCard;
import sk.tuke.kpi.oop.game.items.Ammo;
import sk.tuke.kpi.oop.game.items.Brick;
import sk.tuke.kpi.oop.game.items.Energy;
import sk.tuke.kpi.oop.game.openables.Door;
import sk.tuke.kpi.oop.game.openables.DoorOnButton;
import sk.tuke.kpi.oop.game.openables.LockedDoor;
import sk.tuke.kpi.oop.game.weapons.LaserWeapon;

public class MyGame implements SceneListener {
    public static class Factory implements ActorFactory {
        private DoorOnButton secondDoor;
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
                case "casual horizontal door": return new Door("casueal horizontal door", Door.Orientation.HORIZONTAL);
                case "locked door":
                    return new LockedDoor("door1", Door.Orientation.VERTICAL);
                case "card":
                    return new AccessCard();
                case "second door":
                    return secondDoor = new DoorOnButton("second door", Door.Orientation.HORIZONTAL);
                case "ventilator": return new Ventilator();
                case "alien": return new Alien(100, new RandomlyMoving());
                case "motherAlien":
                    return new MotherAlien(200, new RandomlyMoving());
                case "shooter":
                    return new Shooter(Direction.SOUTH);
                case "shooter2":
                    return new Shooter(Direction.EAST);
                case "door switch":
                    return new DoorSwitch(secondDoor);
                case "brick":
                    return new Brick();
                case "door button":
                    return new DoorButton(secondDoor);
                /*case "laserWeapon":
                    return new LaserWeapon(Direction.EAST);*/
                default:
                    return null;
            }
        }
    }
}
