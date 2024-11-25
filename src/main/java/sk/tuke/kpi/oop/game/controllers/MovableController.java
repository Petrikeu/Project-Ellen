package sk.tuke.kpi.oop.game.controllers;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.Input;
import sk.tuke.kpi.gamelib.KeyboardListener;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.oop.game.Direction;
import sk.tuke.kpi.oop.game.Movable;
import sk.tuke.kpi.oop.game.actions.Move;

import java.util.*;

public class MovableController implements KeyboardListener {
    private Movable ripley;
    private Move<Movable> move;
    private Map<Input.Key, Direction> keyDirectionMap;
    private Stack<Input.Key> keyStack;
    private Animation frontAnimation;
    private Animation downAnimaton;

    public MovableController(Movable player){
        this.ripley = player;
        this.keyStack = new Stack<>();

        keyDirectionMap = Map.ofEntries(
            Map.entry(Input.Key.UP, Direction.NORTH),
            Map.entry(Input.Key.DOWN, Direction.SOUTH),
            Map.entry(Input.Key.LEFT, Direction.WEST),
            Map.entry(Input.Key.RIGHT, Direction.EAST)
        );
    }
    @Override
    public void keyPressed(Input.@NotNull Key key) {
        if(keyDirectionMap.containsKey(key)){
            if (move != null) {
                move.stop();
                move = null;
            }
            if(keyStack.isEmpty()) {
                keyStack.add(key);
                Direction direction = keyDirectionMap.get(key);
                move = new Move<>(direction, Float.MAX_VALUE);
                move.scheduleFor(ripley);
                ripley.startedMoving(direction);
            } else{
                Direction direction = keyDirectionMap.get(key);
                //
                /*Scene scene = ripley.getScene();
                assert scene != null;*/
                /*int newX = ripley.getPosX() + direction.getDx() * ripley.getSpeed();
                int newY = ripley.getPosY() + direction.getDy() * ripley.getSpeed();
                if(scene.getMap().intersectsWithWall(ripley)){
                    System.out.println("WOWOWOWO");
                    return;
                }*/
                //
                //zyskanie directionu zo setu
                Direction secondDirection = keyDirectionMap.get(keyStack.peek());
                Direction diagonalDirection = direction.combine(secondDirection);
                //if(scene.getMap().intersectsWithWall(ripley)) diagonalDirection = secondDirection;
                move = new Move<>(diagonalDirection, Float.MAX_VALUE);
                move.scheduleFor(ripley);
                if (!keyStack.contains(key)) {
                    keyStack.add(key);
                }
            }
        }
    }
    @Override
    public void keyReleased(Input.@NotNull Key key) {
        if(keyDirectionMap.containsKey(key)){
            keyStack.remove(key);
            if(move!=null){
                move.stop();
                move = null;
            }
            if(!keyStack.isEmpty()){
                Input.Key key2 = keyStack.peek();
                Direction direction = keyDirectionMap.get(key2);
                move = new Move<>(direction, Float.MAX_VALUE);
                move.scheduleFor(ripley);
            }
        }
    }
}
