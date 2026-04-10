package model.playerstate;

import model.CommandExe;
import model.Player;

public abstract class PlayerState {

    public abstract String tryFight(Player player, CommandExe exec);
    public abstract String tryMove(Player player,  String dir, CommandExe exec);
    public abstract String tryTake(Player player, String input, CommandExe exec);
    public abstract String tryBuy(Player player, CommandExe exec);
    public abstract String tryEquip(Player player, CommandExe exec);
    public abstract String trySalvage(Player player, CommandExe exec);

}
