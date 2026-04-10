package model.playerstate;

import model.CommandExe;
import model.Player;

// used for deciding to keep or salvage an item
public class LootingState extends PlayerState{
    @Override
    public String tryFight(Player player, CommandExe exec) {
        return "";
    }

    @Override
    public String tryMove(Player player, String dir, CommandExe exec) {
        return "";
    }

    @Override
    public String tryTake(Player player, String input, CommandExe exec) {
        return "";
    }

    @Override
    public String tryBuy(Player player, CommandExe exec) {
        return "";
    }

    @Override
    public String tryEquip(Player player, CommandExe exec) {
        return "";
    }

    @Override
    public String trySalvage(Player player, CommandExe exec) {
        return "";
    }
}
