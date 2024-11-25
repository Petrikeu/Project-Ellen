package sk.tuke.kpi.oop.game.characters;

import sk.tuke.kpi.gamelib.GameApplication;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.gamelib.messages.Topic;
import sk.tuke.kpi.oop.game.Direction;
import sk.tuke.kpi.oop.game.Keeper;
import sk.tuke.kpi.oop.game.Movable;
import sk.tuke.kpi.oop.game.items.Backpack;

public class Ripley extends AbstractActor implements Movable, Keeper {
    private int energy = 99;
    public int speed = 1;
    private int ammo = 490;
    private final Backpack backpack;
    private Animation movingAnimation;
    //private Animation notMovingAnimation;
    private boolean isMoving;
    private Animation dieAnimation;
    public static final Topic<Ripley> RIPLEY_DIED = Topic.create("RIPLEY_DIED", Ripley.class);

    public Ripley() {
        super("ellen");
        movingAnimation = new Animation("sprites/player.png", 32, 32, 0.06f, Animation.PlayMode.LOOP_PINGPONG);
        setAnimation(movingAnimation);
        movingAnimation.stop();
        dieAnimation = new Animation("sprites/player_die.png", 32,32,0.1f);
        this.backpack = new Backpack("HUHUHUHUHUH", 10);
        isMoving = false;
        checkEnergy();
    }
    @Override
    public int getSpeed() {
        return speed;
    }
    public int getEnergy(){
        return energy;
    }
    public void setEnergy(int energy) {
        this.energy = energy;
        checkEnergy();
    }
    public void setAmmo(int ammo){
        this.ammo = ammo;
    }
    public int getAmmo(){
        return ammo;
    }
    @Override
    public Backpack getBackpack() {
        return this.backpack;
    }
    public void showRipleyState(){
        int windowHeight = getScene().getGame().getWindowSetup().getHeight();
        int yTextPos = windowHeight - GameApplication.STATUS_LINE_OFFSET;
        getScene().getGame().getOverlay().drawText("Energy: " + energy, 120, yTextPos);
        getScene().getGame().getOverlay().drawText("Ammo: " + ammo, 250, yTextPos);
        checkEnergy();
    }
    public void decreaseEnergy(int decrement){
        if(decrement<0) return;
        energy = energy-decrement;
    }
    public void checkEnergy(){
        if(energy<=0){
            energy = 0;
            if (getAnimation() != dieAnimation){
                setAnimation(dieAnimation);
                dieAnimation.setPlayMode(Animation.PlayMode.ONCE);
                dieAnimation.play();
            }
            if(getScene()!=null){
                getScene().getMessageBus().publish(RIPLEY_DIED, this);
            }
        }
    }
    public void startedMoving(Direction direction){
        if(!isMoving){
            getAnimation().play();
            getAnimation().setRotation(direction.getAngle());
            isMoving = true;
        }
    }
    public void stoppedMoving(){
        if(isMoving){
            getAnimation().stop();
            isMoving = false;
        }
    }
}
