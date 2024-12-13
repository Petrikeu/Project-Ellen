package sk.tuke.kpi.oop.game.openables;

public class LockedDoor extends Door {
    private boolean isLockedDoor;
    public LockedDoor(String name, Orientation orientation){
        super(name,orientation);
        isLockedDoor = true;
        updateAnimation();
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
