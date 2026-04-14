package enemy;

// Observer for enemies that will chase the player
public record ChaseEnemy(String name, String roomId) implements EnemyObserver
{
    @Override
    public void onPlayerMoved(String newRoomId)
    {
        if (newRoomId.equals(roomId))
        {
            System.out.println("\n⚠ " + name + " spots you and gives chase!");
        }
    }
}
