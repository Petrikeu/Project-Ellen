package sk.tuke.kpi.oop.game.controllers;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.Input;
import sk.tuke.kpi.gamelib.KeyboardListener;
import sk.tuke.kpi.oop.game.Direction;
import sk.tuke.kpi.oop.game.Movable;
import sk.tuke.kpi.oop.game.actions.Move;
import java.util.Map;
import java.util.Stack;

public class MovableController implements KeyboardListener {

    private Movable player;
    private Move<Movable> move;
    private Map<Input.Key, Direction> keyDirectionMap;

    private Stack<Input.Key> keyStack;

    public MovableController(Movable player){
        this.player = player;
        this.keyStack = new Stack<>();

        keyDirectionMap = Map.ofEntries(
            Map.entry(Input.Key.UP, Direction.NORTH),
            Map.entry(Input.Key.DOWN, Direction.SOUTH),
            Map.entry(Input.Key.LEFT, Direction.WEST),
            Map.entry(Input.Key.RIGHT, Direction.EAST)
        );
    }
    @Override
    public void keyPressed(Input.@NotNull Key key){
        if(keyDirectionMap.containsKey(key)){
            if(!keyStack.contains(key)){
                keyStack.push(key);
            }
            if(move != null){
                move.stop();
                move = null;
            }
            if(!keyStack.isEmpty()){
                Input.Key key2 = keyStack.peek();
                Direction direction = keyDirectionMap.get(key2);
                move = new Move<>(direction, Float.MAX_VALUE);
                move.scheduleFor(player);
            }
        }
    }

    @Override
    public void keyReleased(Input.@NotNull Key key){
        if(keyDirectionMap.containsKey(key)){
            keyStack.remove(key);
            if(move != null){
                move.stop();
                move = null;
            }
            if(!keyStack.isEmpty()){
                Input.Key key2 = keyStack.peek();
                Direction direction = keyDirectionMap.get(key2);
                move = new Move<>(direction, Float.MAX_VALUE);
                move.scheduleFor(player);
            }
        }
    }
}
