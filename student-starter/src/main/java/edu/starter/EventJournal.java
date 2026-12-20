package edu.starter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class EventJournal<E extends AdventureEvent> implements Iterable<E>{
    private final List<E> events = new ArrayList<>();

    public void append(E item) {
        if(item != null) {
            events.add(item);
        }
    }
    public int size() {
        return events.size();
    }

    public List<E> inspect() {
        return List.copyOf(events);
    }

    @Override
    public Iterator<E> iterator() {
        return List.copyOf(events).iterator();
    }
}
