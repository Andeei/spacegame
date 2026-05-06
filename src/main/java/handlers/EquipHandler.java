package handlers;

import commands.Command;
import model.Player;
import commands.EquipCommand;

public class EquipHandler extends CommandHandler {
    private final Player player;

    public EquipHandler(Player player) {
        this.player = player;
    }

    @Override
    public Command tryParse(String input) {
        String[] s = splitInput(input);

        if (s.length >= 2 && s[0].equalsIgnoreCase("equip")) {
            String target = input.substring(s[0].length()).trim();
            return new EquipCommand(player, target);
        }

        return passToNext(input);
    }
}
