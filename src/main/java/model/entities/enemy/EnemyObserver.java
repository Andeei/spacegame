package model.entities.enemy;



/**
 * STILL IN PROGRESS...IF YOU KNOW HOW TO DO THIS PLEASE HELP LOL
 */
// Observer interface for enemy notifications.
public interface EnemyObserver {
    String getDescription();

    int getAttack();

    void onPlayerMoved(String newRoomId);
}
