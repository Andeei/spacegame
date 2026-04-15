package model.enemy;

// Observer interface for enemy notifications.
public interface EnemyObserver {
    void onPlayerMoved(String newRoomId);
}
