package model.puzzles;

import java.util.ArrayList;
import java.util.List;

// Subject in the observer pattern.
// Commands notify this manager, and the manager passes the event to each puzzle.
public class PuzzleManager {
    private final List<PuzzleObserver> observers = new ArrayList<>();

    // Register a core item puzzle once so it can listen for future game events.
    public void addObserver(PuzzleObserver observer) {
        if (observer != null && !observers.contains(observer)) {
            observers.add(observer);
        }
    }

    // Remove a puzzle if it should no longer receive game events.
    public void removeObserver(PuzzleObserver observer) {
        observers.remove(observer);
    }

    // Notify puzzles in order. A cancelled event stops later puzzles and default command behavior.
    public void notifyObservers(PuzzleEvent event) {
        for (PuzzleObserver observer : new ArrayList<>(observers)) {
            observer.onPuzzleEvent(event);

            if (event.isCancelled()) {
                break;
            }
        }
    }
}
