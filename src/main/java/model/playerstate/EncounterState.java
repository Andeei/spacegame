package model.playerstate;

import model.CommandExe;
import model.Player;

/*
    EncounterState reflects the player being in an active fight
    with an enemy.
 */
public class EncounterState extends PlayerState{

    @Override
    public boolean tryFight(Player player) {
        player.getModel().getView().printMessage("You're already in a fight. One at a time.");
        return false;
    }

    @Override
    public boolean tryMove(Player player,  String dir) {
        player.getModel().getView().printMessage("You try escaping the area, but you trip and fall.");
        return false;
    }

    @Override
    public boolean tryTake(Player player, String input) {
        player.getModel().getView().printMessage("If you try looting the area now, you'll get killed.");
        return false;
    }

    @Override
    public boolean tryBuy(Player player, String target) {
        player.getModel().getView().printMessage("There's nothing to buy here.");
        return false;
    }

    @Override
    public boolean tryEquip(Player player) {
        player.getModel().getView().printMessage("It's faster to switch to your secondary weapon than to reload," + "\n" +
                "but you don't have a secondary weapon.");
        return false;
    }

    @Override
    public boolean trySalvage(Player player) {
        player.getModel().getView().printMessage("Right now?");
        return false;
    }

    @Override
    public boolean tryUse(Player player, String target) {
        player.getModel().getView().printMessage("You don't really have the time for the " + target + " you'll need to finish the fight.");
        return false;
    }

    @Override
    public boolean tryLook(Player player) {
        player.getModel().getView().printMessage("You can't look around while in a fight.");
        return false;
    }
}
