package commands;
import model.*;
import model.playerstate.EncounterState;
import model.playerstate.PlayerState;

/*
    Attempt to enter combat with an enemy.
 */
public class FightCommand implements Command {
    private final Player player;
    private boolean executed = false;

    public FightCommand(Player player) {
        this.player = player;
    }

    @Override
    public void execute() {
        this.executed = player.getPlayerState().tryFight(player);
    }

    @Override
    public String undo() {
        if(executed){
            // TODO find a way to bring enemy back
            return "The fight is ";
        }
        return "The fight never started.";
    }
}
