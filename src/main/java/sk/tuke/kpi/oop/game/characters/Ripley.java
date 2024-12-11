package sk.tuke.kpi.oop.game.characters;

import sk.tuke.kpi.gamelib.GameApplication;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.gamelib.messages.Topic;
import sk.tuke.kpi.oop.game.Direction;
import sk.tuke.kpi.oop.game.Keeper;
import sk.tuke.kpi.oop.game.Movable;
import sk.tuke.kpi.oop.game.items.Backpack;
import sk.tuke.kpi.oop.game.weapons.Firearm;
import sk.tuke.kpi.oop.game.weapons.Gun;

public class Ripley extends AbstractActor implements Movable, Keeper, Alive, Armed {
    private int speed = 2;
    private final Backpack backpack;
    private final Health health;
    private boolean isMoving;
    private Animation dieAnimation;
    public static final Topic<Ripley> RIPLEY_DIED = Topic.create("RIPLEY_DIED", Ripley.class);
    private int actualHealth;
    private Firearm weapon;
    private Direction direction;

    public Ripley() {
        super("ellen");
        Animation movingAnimation = new Animation("sprites/player.png", 32, 32, 0.06f, Animation.PlayMode.LOOP_PINGPONG);
        setAnimation(movingAnimation);
        movingAnimation.stop();
        dieAnimation = new Animation("sprites/player_die.png", 32,32,0.1f);
        this.backpack = new Backpack("HUHUHUHUHUH", 10);
        isMoving = false;
        this.actualHealth = 10;
        health = new Health(actualHealth, 100);
        //KED ZOMRIE
        health.onFatigued(() -> {
            if (getAnimation() != dieAnimation){
                setAnimation(dieAnimation);
                dieAnimation.setPlayMode(Animation.PlayMode.ONCE);
                dieAnimation.play();
            }
            if(getScene()!=null){
                getScene().getMessageBus().publish(Ripley.RIPLEY_DIED, this);
                //getScene().cancelActions(this);
            }
        });
        weapon = new Gun(100, 100);
        weapon.setOwner(this);

        //checkEnergy();
    }
    @Override
    public int getSpeed() {
        return speed;
    }
    public void setAmmo(int ammo){
        weapon.setAmmo(ammo);
    }
    public int getAmmo(){
        return weapon.getAmmo();
    }
    @Override
    public Backpack getBackpack() {
        return this.backpack;
    }
    public void showRipleyState(){
        int windowHeight = getScene().getGame().getWindowSetup().getHeight();
        int yTextPos = windowHeight - GameApplication.STATUS_LINE_OFFSET;
        getScene().getGame().getOverlay().drawText("Health: " + this.getHealth().getValue(), 120, yTextPos);
        getScene().getGame().getOverlay().drawText("Ammo: " + this.weapon.getAmmo(), 250, yTextPos);
        //checkEnergy();
    }
    public void decreaseHealth(int decrement){
        health.drain(decrement);
    }
    /*public void checkEnergy(){
        if(this.actualHealth<=0){
            this.actualHealth = 0;
            if (getAnimation() != dieAnimation){
                setAnimation(dieAnimation);
                dieAnimation.setPlayMode(Animation.PlayMode.ONCE);
                dieAnimation.play();
            }
            if(getScene()!=null){
                getScene().getMessageBus().publish(RIPLEY_DIED, this);
            }
        }
    }*/
    public void startedMoving(Direction direction){
        if(!isMoving){
            getAnimation().play();
            isMoving = true;
            this.direction = direction;
        }
    }
    public void stoppedMoving(){
        if(isMoving){
            getAnimation().stop();
            isMoving = false;
        }
    }
    @Override
    public Health getHealth() {
        return this.health;
    }
    @Override
    public Firearm getFirearm() {
        return this.weapon;
    }
    @Override
    public void setFirearm(Firearm weapon) {
        this.weapon = weapon;
    }
    public Direction getDirection(){
        return direction;
    }
}
