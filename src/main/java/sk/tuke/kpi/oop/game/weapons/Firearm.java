package sk.tuke.kpi.oop.game.weapons;
import sk.tuke.kpi.oop.game.characters.Armed;

public abstract class Firearm {
    private int actualAmmo;
    private final int maxAmmo;
    private Armed owner;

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
        Fireable bullet = createBullet();
        System.out.println("BULLET CREATED: "+bullet);
        if(bullet==null){
            return null;
        }
        System.out.println("ACTUALAMMO--");
        actualAmmo--;
        //owner.getScene().addActor(bullet, owner.getPosX(), owner.getPosY());
        //bullet.startedMoving(((Ripley) owner).getDirection());
        return bullet;
    }
    protected abstract Fireable createBullet();
}
