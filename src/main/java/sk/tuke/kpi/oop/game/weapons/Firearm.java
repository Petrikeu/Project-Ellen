package sk.tuke.kpi.oop.game.weapons;

import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.oop.game.Direction;
import sk.tuke.kpi.oop.game.Movable;
import sk.tuke.kpi.oop.game.characters.Armed;

public abstract class Firearm {
    private int actualAmmo;
    private int maxAmmo;
    private Armed owner;
    private Fireable bullet;

    public Firearm(int actualAmmo, int maxAmmo){
        this.actualAmmo = actualAmmo;
        this.maxAmmo = maxAmmo;
    }
    public Firearm(int ammo){
        this.actualAmmo = ammo;
        this.maxAmmo = ammo;
    }
    public void setOwner(Armed owner){
        this.owner = owner;
    }
    /*public Actor getOwner(){
        return owner;
    }*/
    public int getAmmo(){
        return actualAmmo;
    }
    public void reload(int newAmmo){
        actualAmmo += newAmmo;
        if(actualAmmo > maxAmmo) actualAmmo = maxAmmo;
    }
    public void setAmmo(int ammo){
        actualAmmo = ammo;
    }

    public Fireable fire(){
        if(actualAmmo<=0) return null;
        if(owner==null || owner.getScene()==null) {
            return null;
        }
        if(actualAmmo>0) actualAmmo--;
        bullet = createBullet();
        System.out.println("CREATED BULLET: "+bullet);
        System.out.println("OWNER: "+owner);
        owner.getScene().addActor(bullet, owner.getPosX(), owner.getPosY());
        if(owner != null){
            bullet.startedMoving(owner.getDirection());
        }
        return bullet;
    }
    protected Fireable createBullet(){
        bullet = new Bullet();
        return bullet;
    }
}
