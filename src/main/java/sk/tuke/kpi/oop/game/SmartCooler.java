package sk.tuke.kpi.oop.game;
public class SmartCooler extends Cooler {
    private boolean Cooling;
    public SmartCooler(Reactor reactor) {
        super(reactor);
        Cooling = false;
    }
    @Override
    public void coolReactor() {
        if(CoolerIsOn && reactor != null && (reactor.getTemperature() > 2500 || Cooling)) {
            Cooling = true;
            this.reactor.decreaseTemperature(2);
            updateAnimation();
        }
        if(reactor.getTemperature() < 1500){
            Cooling = false;
            updateAnimation();
        }
    }
    @Override
    public void updateAnimation() {
        if(this.CoolerIsOn && Cooling) normalCooler.play();
        else normalCooler.pause();
    }
}
