package sk.tuke.kpi.oop.game.openables;

public class DoorOnButton extends Door {
    private boolean isLockedDoor;
    public DoorOnButton(String name, Orientation orientation) {
        super(name, orientation);
        isLockedDoor = true;
        lock();
    }
    public void lock(){
        isLockedDoor = true;
        super.close();
        updateAnimation();
    }
    public void unlock(){
        isLockedDoor = false;
        super.open();
        updateAnimation();
    }
    public boolean isLocked(){
        return isLockedDoor;
    }

    @Override
    public void open() {
        if(!isLockedDoor) super.open();
    }
    @Override
    public void close() {
        super.close();
    }
}
