package model.entities.enemy;




/**
 * STILL IN PROGRESS...IF YOU KNOW HOW TO DO THIS PLEASE HELP LOL
 */
// Observer for enemies that chase the player.
public record ChaseEnemy(String name, String roomId) implements EnemyObserver
{
    // I was going to delete this entire class but left this observer sub class here in case..-Drew
    // Proposed deletion:
    @Override
    public String getDescription() {
        return "";
    }

    @Override
    public int getAttack() {
        return 0;
    }

    @Override
    public void onPlayerMoved(String newRoomId)
    {
        if (newRoomId.equals(roomId))
        {
            System.out.println("\n" + name + " spots you and gives chase!");
        }
    }
}
