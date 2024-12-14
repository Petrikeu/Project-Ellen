package sk.tuke.kpi.oop.game.openables;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.gamelib.map.MapTile;
import sk.tuke.kpi.gamelib.messages.Topic;
import sk.tuke.kpi.oop.game.items.Usable;

public class Door extends AbstractActor implements Openable, Usable<Actor> {
    private boolean isOpened;
    private Animation doorAnimation;
    private boolean isHorizontal;

    public Door(String name, Orientation orientation){
        super(name);
        isOpened = false;
        if(orientation==Orientation.VERTICAL) {
            isHorizontal = false;
            doorAnimation = new Animation("sprites/vdoor.png", 16, 32, 0.1f);
        }else{
            isHorizontal = true;
            doorAnimation = new Animation("sprites/hdoor.png", 32, 16, 0.1f);
        }
        setAnimation(doorAnimation);
        updateAnimation();
    }
    public enum Orientation{
        HORIZONTAL,
        VERTICAL;
    }
    @Override
    public void useWith(Actor actor) {
        if(isOpened){
            close();
        } else{
            open();
        }
    }
    @Override
    public Class<Actor> getUsingActorClass() {
        return Actor.class;
    }
    @Override
    public void open() {
        if (getScene() == null) return;
        isOpened = true;
        int firstX = getPosX()/16;
        int firstY = getPosY()/16;
        /*int secondX = isHorizontal ? getPosX()/16+1 : getPosX()/16;
        int secondY = isHorizontal ? getPosY()/16 : getPosY()/16+1;
        getScene().getMap().getTile(firstX, firstY).setType(MapTile.Type.CLEAR);
        getScene().getMap().getTile(secondX, secondY).setType(MapTile.Type.CLEAR);*/
        int tileCount = isHorizontal ? doorAnimation.getWidth()/16 : doorAnimation.getHeight()/16;
        for(int i=0; i<tileCount; i++){
            if(isHorizontal){
                getScene().getMap().getTile(firstX+i, firstY).setType(MapTile.Type.CLEAR);
            }else{
                getScene().getMap().getTile(firstX, firstY+i).setType(MapTile.Type.CLEAR);
            }
        }
        updateAnimation();
        getScene().getMessageBus().publish(DOOR_OPENED, this);
    }
    @Override
    public void close() {
        if(getScene()==null) return;
        isOpened = false;
        int firstX = getPosX()/16;
        int firstY = getPosY()/16;
        /*int secondX = isHorizontal ? getPosX()/16+1 : getPosX()/16;
        int secondY = isHorizontal ? getPosY()/16 : getPosY()/16+1;
        getScene().getMap().getTile(firstX, firstY).setType(MapTile.Type.WALL);
        getScene().getMap().getTile(secondX, secondY).setType(MapTile.Type.WALL);*/
        int tileCount = isHorizontal ? doorAnimation.getWidth()/16 : doorAnimation.getHeight()/16;
        for(int i=0; i<tileCount; i++){
        if(isHorizontal){
            getScene().getMap().getTile(firstX+i, firstY).setType(MapTile.Type.WALL);
        }else{
            getScene().getMap().getTile(firstX, firstY+i).setType(MapTile.Type.WALL);
            }
        }
        updateAnimation();
        getScene().getMessageBus().publish(DOOR_CLOSED, this);
    }
    @Override
    public boolean isOpen() {
        return isOpened;
    }
    public void setIsOpened(boolean isOpened){
        this.isOpened = isOpened;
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
    public void setTiles(){
        if(getScene()==null) return;
        int firstX = getPosX()/16;
        int firstY = getPosY()/16;
        int tileCount = isHorizontal ? doorAnimation.getWidth()/16 : doorAnimation.getHeight()/16;
        for(int i=0; i<tileCount; i++){
            if(isHorizontal){
                getScene().getMap().getTile(firstX+i, firstY).setType(MapTile.Type.WALL);
            }else{
                getScene().getMap().getTile(firstX, firstY+i).setType(MapTile.Type.WALL);
            }
        }
    }
    @Override
    public void addedToScene(@NotNull Scene scene) {
        super.addedToScene(scene);
        for(Actor otherActor : scene.getActors()){
            if(otherActor instanceof Door){
                ((Door) otherActor).setTiles();
            }
        }
    }
    public static final Topic<Door> DOOR_OPENED = Topic.create("door opened", Door.class);
    public static final Topic<Door> DOOR_CLOSED = Topic.create("door closed", Door.class);
}
