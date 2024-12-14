package sk.tuke.kpi.oop.game.openables;

public class DoorOnButton extends LockedDoor implements Openable {
    private boolean isLockedDoor;
    public DoorOnButton(String name, Orientation orientation) {
        super(name, orientation);
        isLockedDoor = true;
    }
    public void unlock(){
        isLockedDoor = false;
        super.open();
        updateAnimation();
    }
}
