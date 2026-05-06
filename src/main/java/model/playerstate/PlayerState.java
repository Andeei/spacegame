package model.playerstate;

import model.AchievementSystem;
import model.CommandExe;
import model.Player;
import model.PlayerActivity;

/*
    If a method is not valid within a certain concrete state,
    that concrete state should call
    player.getModel().getView().printMessage(String) to let the
    user know, and then return false.

    Otherwise, it fully implements the intended behavior and returns
    true.

    Changes to state may happen within some commands. If relevant,
    after the player's state is changed from ExploringState,
    it should be returned to ExploringState at the appropriate time.
 */
public abstract class PlayerState {

    private final AchievementSystem achievementSystem = new AchievementSystem();

    public abstract boolean tryFight(Player player);

    public abstract boolean tryMove(Player player, String dir);

    public abstract boolean tryTake(Player player, String input);

    public abstract boolean tryBuy(Player player, String target);

    public abstract boolean tryEquip(Player player, String target);

    public abstract boolean trySalvage(Player player);

    public abstract boolean tryUse(Player player, String input);

    public abstract boolean tryLook(Player player);

    public abstract boolean tryUpgrade(Player player, int choice);

    public void notifyChanges(PlayerActivity data){
        this.achievementSystem.notify(data);
    }

    public AchievementSystem getAchievementSystem() {
        return achievementSystem;
    }
}
