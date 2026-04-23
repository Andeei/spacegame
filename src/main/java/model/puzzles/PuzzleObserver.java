package model.puzzles;

// Observer interface for all the puzzle classes.
// Each Core Item puzzle receives game events and decides whether to react.
public interface PuzzleObserver {
    void onPuzzleEvent(PuzzleEvent event);
}
