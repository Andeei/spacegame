package handlers;

import commands.Command;
import commands.ReadCommand;
import commands.TakeCommand;
import model.Player;

public class ReadHandler extends CommandHandler{
    private final Player player;

    public ReadHandler(Player player) {
        this.player = player;
    }

    @Override
    public Command tryParse(String input) {
        String[] s = splitInput(input);

        // check if first word is read word and an item was typed
        if (s.length >= 2 && isReadPrefix(s[0])) {
            String target = input.substring(s[0].length()).trim();
            return new ReadCommand(target, player);
        } else {
            return passToNext(input);
        }
    }


    private boolean isReadPrefix(String input) {
        return switch (input) {
            case "read", "Read" -> true;
            default -> false;
        };
    }
}
