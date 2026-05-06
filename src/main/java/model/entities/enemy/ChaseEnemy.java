package model.entities.enemy;




/**
 * STILL IN PROGRESS...IF YOU KNOW HOW TO DO THIS PLEASE HELP LOL
 */
// Observer for enemies that chase the player.
public record ChaseEnemy(String name, String roomId) implements EnemyObserver
{
    @Override
    public void onPlayerMoved(String newRoomId)
    {
        if (newRoomId.equals(roomId))
        {
            System.out.println("\n" + name + " spots you and gives chase!");
        }
    }
}
