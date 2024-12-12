package sk.tuke.kpi.oop.game.controllers;

import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.Input;
import sk.tuke.kpi.gamelib.KeyboardListener;
import sk.tuke.kpi.oop.game.DefectiveLight;
import sk.tuke.kpi.oop.game.Keeper;
import sk.tuke.kpi.oop.game.Reactor;
import sk.tuke.kpi.oop.game.Repairable;
import sk.tuke.kpi.oop.game.actions.Drop;
import sk.tuke.kpi.oop.game.actions.Shift;
import sk.tuke.kpi.oop.game.actions.Take;
import sk.tuke.kpi.oop.game.actions.Use;
import sk.tuke.kpi.oop.game.items.*;
import sk.tuke.kpi.oop.game.openables.LockedDoor;


public class KeeperController implements KeyboardListener {
    private final Keeper keeper;
    public KeeperController(Keeper keeper) {
        this.keeper = keeper;
    }
    @Override
    public void keyPressed(Input.Key key) {
        if (keeper == null) return;
        if (key == Input.Key.ENTER) new Take<>().scheduleFor(keeper);
        if (key == Input.Key.BACKSPACE) new Drop<>().scheduleFor(keeper);
        if (key == Input.Key.S) new Shift<>().scheduleFor(keeper);
        if (key == Input.Key.U) {
            keeper.getScene().getActors().stream()
                .filter(actor -> actor instanceof Usable<?> && keeper.intersects(actor))
                .findFirst()
                .ifPresent(actor -> new Use<>((Usable<?>) actor).scheduleForIntersectingWith(keeper));
        }
        if(key== Input.Key.B &&(keeper.getBackpack().peek() instanceof Usable)) {
            whenBisPressed();
        }
            /*for(Actor otherActor : Objects.requireNonNull(keeper.getScene()).getActors()){
                if(usable instanceof AccessCard && (otherActor instanceof LockedDoor && keeper.intersects(otherActor))){
                    System.out.println("ODOMYKAM");
                    new Use<>(usable).scheduleForIntersectingWith(keeper);
                    keeper.getBackpack().remove((Collectible) usable);
                }else if(usable instanceof Hammer && otherActor instanceof Repairable && keeper.intersects(otherActor)){
                    System.out.println("OPRAVUJEM");
                    new Use<>(usable).scheduleForIntersectingWith(keeper);
                    keeper.getBackpack().remove((Collectible) usable);
                }else if(usable instanceof Wrench && otherActor instanceof DefectiveLight && keeper.intersects(otherActor)){
                    System.out.println("OPRAVUJEM DEFECTIVE LIGHT");
                    new Use<>(usable).scheduleForIntersectingWith(keeper);
                    keeper.getBackpack().remove((Collectible) usable);
                } else if(usable instanceof FireExtinguisher && otherActor instanceof Reactor && keeper.intersects(otherActor)){
                    System.out.println("OPRAVUJEM REACTOR");
                    new Use<>(usable).scheduleForIntersectingWith(keeper);
                    keeper.getBackpack().remove((Collectible) usable);
                }else{
                    new Use<>(usable).scheduleForIntersectingWith(keeper);
                    keeper.getBackpack().remove((Collectible) usable);
                }
            }*/

    }
    public void whenBisPressed() {
        if (keeper.getBackpack().peek() instanceof Usable) {
            Usable<?> usable = (Usable<?>) keeper.getBackpack().peek();
            if (usable==null) return;
            if(usable instanceof AccessCard) checkAccessCard(usable);
            else if(usable instanceof Hammer) checkHammer(usable);
            else if(usable instanceof Wrench) checkWrench(usable);
            else if(usable instanceof FireExtinguisher) checkFireExtinguesher(usable);
            else{
                new Use<>(usable).scheduleForIntersectingWith(keeper);
                keeper.getBackpack().remove((Collectible) usable);
            }
        }
    }
    public void checkAccessCard(Usable<?> usable) {
            boolean doorFound = false;
            for (Actor actor : keeper.getScene().getActors()) {
                if (actor instanceof LockedDoor && keeper.intersects(actor)) {
                    System.out.println("ODOMYKAM");
                    new Use<>(usable).scheduleForIntersectingWith(keeper);
                    keeper.getBackpack().remove((Collectible) usable);
                    doorFound = true;
                    break;
                }
            }
            if (!doorFound) System.out.println("NEEEEEODOMYKAM");
    }
    public void checkHammer(Usable<?> usable){
            boolean repairableFound = false;
            for (Actor actor : keeper.getScene().getActors()) {
                if (actor instanceof Repairable && !(actor instanceof DefectiveLight) && keeper.intersects(actor)) {
                    System.out.println("OPRAVUJEM");
                    new Use<>(usable).scheduleForIntersectingWith(keeper);
                    keeper.getBackpack().remove((Collectible) usable);
                    repairableFound = true;
                    break;
                }
            }
            if (!repairableFound) System.out.println("NEOPRAVUJEEEEEM");
    }
    public void checkWrench(Usable<?> usable) {
            for(Actor actor : keeper.getScene().getActors()){
                if(actor instanceof DefectiveLight && keeper.intersects(actor)){
                    new Use<>(usable).scheduleForIntersectingWith(keeper);
                    keeper.getBackpack().remove((Collectible) usable);
                }
            }
    }
    public void checkFireExtinguesher(Usable<?> usable){
            for(Actor actor : keeper.getScene().getActors()){
                if(actor instanceof Reactor && keeper.intersects(actor)){
                    new Use<>(usable).scheduleForIntersectingWith(keeper);
                    keeper.getBackpack().remove((Collectible) usable);
                }
            }
    }
    /*TOTO JE FUNKCNE ALE MA CYCLOMATIC COMPLEXITY 12
    public void whenBisPressed() {
        if (keeper.getBackpack().peek() instanceof Usable) {
            Usable<?> usable = (Usable<?>) keeper.getBackpack().peek();
            //Access card
            if (usable instanceof AccessCard) {
                boolean doorFound = false;
                for (Actor actor : keeper.getScene().getActors()) {
                    if (actor instanceof LockedDoor && keeper.intersects(actor)) {
                        System.out.println("ODOMYKAM");
                        new Use<>(usable).scheduleForIntersectingWith(keeper);
                        keeper.getBackpack().remove((Collectible) usable);
                        doorFound = true;
                        break;
                    }
                }
                if (!doorFound) System.out.println("NEEEEEODOMYKAM");

            } else if (usable instanceof Hammer) {
                boolean repairableFound = false;
                for (Actor actor : keeper.getScene().getActors()) {
                    if (actor instanceof Repairable && keeper.intersects(actor)) {
                        System.out.println("OPRAVUJEM");
                        new Use<>(usable).scheduleForIntersectingWith(keeper);
                        keeper.getBackpack().remove((Collectible) usable);
                        repairableFound = true;
                        break;
                    }
                }
                if (!repairableFound) System.out.println("NEOPRAVUJEEEEEM");
            } else {
                new Use<>(usable).scheduleForIntersectingWith(keeper);
                keeper.getBackpack().remove((Collectible) usable);
            }
        }
    }*/
}



