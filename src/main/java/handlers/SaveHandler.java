package handlers;

import commands.Command;
import commands.SaveCommand;
import model.Player;

public class SaveHandler extends CommandHandler {
    private final Player player;

    public SaveHandler(Player player) {
        this.player = player;
    }

    @Override
    public Command tryParse(String input) {
        String[] s = splitInput(input);

        if (s.length == 1) {
            if (s[0].equals("save")) {
                return new SaveCommand(player);
            } else {
                return passToNext(input);
            }
        }
        return passToNext(input);
    }
}
