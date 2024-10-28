package sk.tuke.kpi.oop.game;
public class SmartCooler extends Cooler {
    private boolean Cooling;
    public SmartCooler(Reactor reactor) {
        super(reactor);
        Cooling = false;
    }
    @Override
    public void coolReactor() {
        if(isOnCooler() && getReactor() != null && (getReactor().getTemperature() > 2500 || Cooling)) {
            Cooling = true;
            this.getReactor().decreaseTemperature(2);
            updateAnimation();
        }
        if(getReactor().getTemperature() < 1500){
            Cooling = false;
            updateAnimation();
        }
    }
    @Override
    public void updateAnimation() {
        if(isOnCooler() && Cooling) getNormalCooler().play();
        else getNormalCooler().pause();
    }
}
