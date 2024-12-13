package sk.tuke.kpi.oop.game.weapons;
import sk.tuke.kpi.oop.game.characters.Armed;

public abstract class Firearm {
    private int actualAmmo;
    private final int maxAmmo;
    private Armed owner;

    public Firearm(int initAmmo, int maxAmmo){
        this.actualAmmo = initAmmo;
        this.maxAmmo = maxAmmo;
    }
    public Firearm(int initAmmo){
        this.actualAmmo = initAmmo;
        this.maxAmmo = initAmmo;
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
        /*if(owner==null || owner.getScene()==null) {
            return null;
        }*/
        if(actualAmmo > 0){
            actualAmmo--;
            return createBullet();
        } else return null;
    }
    protected abstract Fireable createBullet();
}
