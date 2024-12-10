package sk.tuke.kpi.oop.game.controllers;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.Input;
import sk.tuke.kpi.gamelib.KeyboardListener;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.oop.game.Direction;
import sk.tuke.kpi.oop.game.Movable;
import sk.tuke.kpi.oop.game.actions.Move;
import sk.tuke.kpi.oop.game.characters.Alien;

import java.util.*;

public class MovableController implements KeyboardListener {
    private Movable character;
    private Move<Movable> move;
    private Map<Input.Key, Direction> keyDirectionMap;
    private Stack<Input.Key> keyStack;

    public MovableController(Movable player){
        this.character = player;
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
        Scene scene = character.getScene();
        assert scene != null;
            if(keyDirectionMap.containsKey(key)){
            if (move != null) {
                move.stop();
                move = null;
            }
            Direction direction = keyDirectionMap.get(key);
                if(keyStack.isEmpty()) {
                keyStack.add(key);
                move = new Move<>(direction, Float.MAX_VALUE);
                move.scheduleFor(character);
                character.startedMoving(direction);
                character.getAnimation().setRotation(direction.getAngle());
            } else{
                    if(character instanceof Alien) return;
                    //zyskanie directionu zo stacku
                Direction secondDirection = keyDirectionMap.get(keyStack.peek());
                Direction diagonalDirection = direction.combine(secondDirection);

                if(move !=null && move.getIsNextToWall()){
                    diagonalDirection = secondDirection;
                }

                move = new Move<>(diagonalDirection, Float.MAX_VALUE);
                move.scheduleFor(character);
                character.getAnimation().setRotation(diagonalDirection.getAngle());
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
                Scene scene = character.getScene();
                assert scene != null;
                if(scene.getMap().intersectsWithWall(character)){
                    return;
                }
                Input.Key key2 = keyStack.peek();
                Direction direction = keyDirectionMap.get(key2);
                move = new Move<>(direction, Float.MAX_VALUE);
                move.scheduleFor(character);
                character.getAnimation().setRotation(direction.getAngle());
            }
        }
    }
}
