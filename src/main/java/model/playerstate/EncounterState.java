package model.playerstate;

import model.CommandExe;
import model.Player;

public class EncounterState extends PlayerState{


    @Override
    public String tryFight(Player player, CommandExe exec) {
        return "You're already in a fight. One at a time.";
    }

    @Override
    public String tryMove(Player player,  String dir, CommandExe exec) {
        return "You try escaping the area, but you trip and fall.";
    }

    @Override
    public String tryTake(Player player, String input, CommandExe exec) {
        return "If you try looting the area now, you'll get killed.";
    }

    @Override
    public String tryBuy(Player player, CommandExe exec) {
        return "There's nothing to buy here.";
    }

    @Override
    public String tryEquip(Player player, CommandExe exec) {
        return "It's faster to switch to your secondary weapon than to reload," + "\n" +
                "but you don't have a secondary weapon.";
    }

    @Override
    public String trySalvage(Player player, CommandExe exec) {
        return "Right now?";
    }
}
