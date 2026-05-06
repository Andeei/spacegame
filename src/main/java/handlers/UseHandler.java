package handlers;

import commands.UseCommand;
import commands.Command;
import model.Player;

public class UseHandler extends CommandHandler {
    private final Player player;

    public UseHandler(Player player) {
        this.player = player;
    }

    @Override
    public Command tryParse(String input) {
        String[] s = splitInput(input);
        if (s.length >= 2 && s[0].equalsIgnoreCase("use")) {
            // Join the rest of the words with multi-words.
            String target = input.substring(s[0].length()).trim();
            return new UseCommand(target, player);
        }
        return passToNext(input);
    }
}
