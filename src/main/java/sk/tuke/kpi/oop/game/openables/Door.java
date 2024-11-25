package sk.tuke.kpi.oop.game.openables;

import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.gamelib.map.MapTile;
import sk.tuke.kpi.gamelib.messages.Topic;
import sk.tuke.kpi.oop.game.characters.Ripley;
import sk.tuke.kpi.oop.game.items.Usable;

public class Door extends AbstractActor implements Openable, Usable<Ripley> {
    private boolean isOpened;
    private Animation doorAnimation;

    public Door(){
        isOpened = false;
        doorAnimation = new Animation("sprites/vdoor.png", 16, 32, 0.1f);
        setAnimation(doorAnimation);
        //close();
        updateAnimation();
    }
    @Override
    public void useWith(Ripley actor) {
        if(isOpened){
            close();
        } else{
            open();
        }
    }
    @Override
    public Class<Ripley> getUsingActorClass() {
        return Ripley.class;
    }
    @Override
    public void open() {
        if (getScene() == null || getScene().getMap() == null) return;
        isOpened = true;
        int firstX = getPosX()/16;
        int firstY = getPosY()/16;
        int secondX = getPosX()/16;
        int secondY = getPosY()/16+1;
        getScene().getMap().getTile(firstX, firstY).setType(MapTile.Type.CLEAR);
        getScene().getMap().getTile(secondX, secondY).setType(MapTile.Type.CLEAR);
        updateAnimation();
        getScene().getMessageBus().publish(DOOR_OPENED, this);
    }
    @Override
    public void close() {
        isOpened = false;
        int firstX = getPosX()/16;
        int firstY = getPosY()/16;
        int secondX = getPosX()/16;
        int secondY = getPosY()/16+1;
        getScene().getMap().getTile(firstX, firstY).setType(MapTile.Type.WALL);
        getScene().getMap().getTile(secondX, secondY).setType(MapTile.Type.WALL);
        updateAnimation();
        getScene().getMessageBus().publish(DOOR_CLOSED, this);
    }
    @Override
    public boolean isOpen() {
        return isOpened;
    }
    public void updateAnimation(){
        if(isOpen()){
            doorAnimation.setPlayMode(Animation.PlayMode.ONCE);
            doorAnimation.play();
        }else{
            doorAnimation.setPlayMode(Animation.PlayMode.ONCE_REVERSED);
            doorAnimation.play();
        }
    }
    public static final Topic<Door> DOOR_OPENED = Topic.create("door opened", Door.class);
    public static final Topic<Door> DOOR_CLOSED = Topic.create("door closed", Door.class);
}
