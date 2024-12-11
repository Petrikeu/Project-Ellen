package sk.tuke.kpi.oop.game.behaviours;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.messages.Topic;

import java.util.function.Predicate;

public class Observing<A extends Actor, T> implements Behaviour<A> {
    private Topic<T> topic;
    private Predicate<T> predicate;
    private Behaviour<A> delegate;
    private boolean activated = false;
    public Observing(@NotNull Topic<T> topic,@NotNull Predicate<T> predicate,@NotNull Behaviour<A> delegate){
        this.topic = topic;
        this.predicate = predicate;
        this.delegate = delegate;
    }
    @Override
    public void setUp(A actor) {
        if(actor==null) return;
        if(actor.getScene()==null) return;

        actor.getScene().getMessageBus().subscribe(topic, message -> {
            //System.out.println("Message received: " + message);
            if(!activated && predicate.test(message)){
                activated = true;
                delegate.setUp(actor);
            }
        });
    }
}
