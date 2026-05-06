package handlers;

import commands.Command;
import commands.BuyCommand;
import model.Player;

public class BuyHandler extends CommandHandler {
    private final Player player;

    public BuyHandler(Player player) {
        this.player = player;
    }

    @Override
    public Command tryParse(String input) {
        String[] s = splitInput(input);

        if (s.length >= 2 && s[0].equalsIgnoreCase("buy")) {
            String target = input.substring(s[0].length()).trim();
            return new BuyCommand(player, target);
        }

        return passToNext(input);
    }
}
