package handlers;

import commands.Command;
import commands.FightCommand;
import model.Player;

public class FightHandler extends CommandHandler {
    private final Player player;

    public FightHandler(Player player) {
        this.player = player;
    }

    @Override
    public Command tryParse(String input) {
        String[] s = splitInput(input);

        if (s.length == 1 && s[0].equals("fight") || s[0].equals("attack")) {
            return new FightCommand(player);
        }

        return passToNext(input);
    }
}
