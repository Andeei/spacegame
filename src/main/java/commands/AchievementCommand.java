package commands;

import model.Player;
import model.achievements.Achievement;

import java.util.List;

public class AchievementCommand implements Command {
    private final Player player;

    public AchievementCommand( Player player ) {
        this.player = player;
    }

    @Override
    public void execute() {
        List<Achievement> achieves = player.getPlayerState().getAchievementSystem().getEarnedAchievements();
        for (Achievement achievement : achieves ){
            player.getModel().getView().printMessage(achievement.toString() + "\n");
        }
    }

    @Override
    public String undo() {
        return "Sorry, can't delete what's already in the console.";
    }
}
