package handlers;

import commands.AchievementCommand;
import commands.Command;
import model.Player;

public class AchievementHandler extends CommandHandler{
    private final Player player;

    public AchievementHandler(Player player) {
        this.player = player;
    }

    @Override
    public Command tryParse(String input) {
        String[] s = splitInput(input);

        if (s.length == 1) {
            if (s[0].equals("achievements")) {
                return new AchievementCommand(player);
            } else {
                return passToNext(input);
            }
        }
        return passToNext(input);
    }
}
