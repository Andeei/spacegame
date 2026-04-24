package model.puzzles;

import java.util.ArrayList;
import java.util.List;

// subject/event dispatcher in the observer pattern.
// commands notify this manager, and the manager passes the event to each puzzle.
public class PuzzleManager {
    private final List<PuzzleObserver> observers = new ArrayList<>();

    // register a core item puzzle once so it can listen for future game events.
    public void addObserver(PuzzleObserver observer) {
        if (observer != null && !observers.contains(observer)) {
            observers.add(observer);
        }
    }

    // remove a puzzle if it should no longer receive game events.
    public void removeObserver(PuzzleObserver observer) {
        observers.remove(observer);
    }

    // notify puzzles in order. A cancelled event stops later puzzles and default command behavior.
    public void notifyObservers(PuzzleEvent event) {
        for (PuzzleObserver observer : new ArrayList<>(observers)) {
            observer.onPuzzleEvent(event);

            if (event.isCancelled()) {
                break;
            }
        }
    }
}
