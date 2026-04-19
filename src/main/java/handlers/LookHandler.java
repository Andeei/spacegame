package handlers;

import commands.Command;
import commands.LookCommand;
import model.Player;

public class LookHandler extends CommandHandler {
    private final Player player;

    public LookHandler(Player player) {
        this.player = player;
    }

    @Override
    public Command tryParse(String input) {
        String[] s = splitInput(input);
        // check if the word is look
        if (s.length == 1 && (s[0].equals("look") || s[0].equals("l"))) {
            return new LookCommand(player);
        }

        return passToNext(input);
    }
}
