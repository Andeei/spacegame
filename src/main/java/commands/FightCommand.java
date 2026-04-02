package commands;
import model.CombatSystem;
import model.Enemy;
import model.Player;
import model.Room;

public class FightCommand implements Command {
    private final Player player;
    private boolean executed = false;

    public FightCommand(Player player) {
        this.player = player;
    }

    @Override
    public String execute(){
        Room currentRoom = player.getCurrentRoom();
        if(currentRoom == null){
            return "You are nowhere. This is awkward.";
        }
        Enemy enemy = currentRoom.getFirstAliveEnemy();
        if (enemy == null) {
            return "There is nothing alive to fight here.";
        }
        executed = true;
        String result = CombatSystem.fight(player, enemy);

        if (!enemy.isAlive()) {
            currentRoom.getRoomEnemies().remove(enemy);
            result += "\n" + enemy.getName() + " is unalived!";
        }

        if (!player.isAlive()) {
            result += "\nGame Over!";
        }
        return result;
    }
    @Override
    public String undo() {
        return "You can't really do that right now. You got a fight on hand.";
    }
}
