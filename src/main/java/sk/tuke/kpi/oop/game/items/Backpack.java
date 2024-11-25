package sk.tuke.kpi.oop.game.items;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sk.tuke.kpi.gamelib.ActorContainer;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;

public class Backpack implements ActorContainer<Collectible> {
    private int size;
    private int capacity ;
    private String name;
    private Stack<Collectible> packback;

    public Backpack(String name, int capacity){
        this.capacity = capacity;
        this.packback = new Stack<>();
        this.name = name;
    }
    @Override
    public @NotNull List<Collectible> getContent() {
        return List.copyOf(packback);
    }
    @Override
    public int getCapacity() {
        return capacity;
    }
    @Override
    public int getSize() {
        return packback.size();
    }
    @Override
    public @NotNull String getName() {
        return name;
    }

    @Override
    public void add(@NotNull Collectible actor) {
        if(size==capacity){
            throw new IllegalStateException(getName() + " is full");
        }else {
            packback.add(actor);
            size++;
        }
    }
    @Override
    public void remove(@NotNull Collectible actor) {
        packback.remove(actor);
        size--;
    }
    @Override
    public @Nullable Collectible peek() {
        if(packback.isEmpty()) return null;
        return packback.peek();
    }
    @Override
    public void shift() {
        if(packback.isEmpty() || packback.size() == 1) return;
        List<Collectible> buffer = new ArrayList<>();
        while(!packback.isEmpty()){
            buffer.add(packback.pop());
        }
        Collectible lastItem = buffer.remove(buffer.size()-1);
        for(int i=buffer.size()-1; i>=0; i--){
            packback.push(buffer.get(i));
        }
        packback.push(lastItem);
    }
    @Override
    public @NotNull Iterator<Collectible> iterator() {
        return packback.iterator();
    }
}
