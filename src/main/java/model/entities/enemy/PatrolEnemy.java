package model.entities.enemy;

import java.util.List;


/**
 * STILL IN PROGRESS...IF YOU KNOW HOW TO DO THIS PLEASE HELP LOL
 */
// Observer for enemies that patrol rooms.
public class PatrolEnemy implements EnemyObserver
{
    private final String name;
    private final List<String> patrolRooms;

    public PatrolEnemy(String name, List<String> patrolRooms)
    {
        this.name = name;
        this.patrolRooms = patrolRooms;
    }

    @Override
    public void onPlayerMoved(String newRoomId)
    {
        if (patrolRooms.contains(newRoomId))
        {
            System.out.println("\n" + name + " is patrolling nearby...");
        }
    }
}
