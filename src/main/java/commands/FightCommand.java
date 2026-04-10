package commands;
import model.*;
import model.playerstate.EncounterState;
import model.playerstate.PlayerState;

public class FightCommand implements Command {
    private final Player player;
    private boolean executed = false;

    public FightCommand(Player player) {
        this.player = player;
    }

    @Override
    public String execute(){
        CommandExe exec =  new CommandExe();
        String result = player.tryFight(exec);
        this.executed = exec.isExecuted();
        return result;

    }
    @Override
    public String undo() {
        return "You can't really do that right now. You got a fight on hand.";
    }
}
