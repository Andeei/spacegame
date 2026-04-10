package model.playerstate;

import model.CommandExe;
import model.Player;

/*
    Shopping state is when the player is in a
    terminal menu that allows them to make weapons out
    of collected plasteel.
 */
public class ShoppingState extends PlayerState{

    @Override
    public boolean tryFight(Player player) {
        return false;
    }

    @Override
    public boolean tryMove(Player player, String dir) {
        return false;
    }

    @Override
    public boolean tryTake(Player player, String input) {
        return false;
    }

    // TODO
    @Override
    public boolean tryBuy(Player player) {
        return false;
    }

    @Override
    public boolean tryEquip(Player player) {
        return false;
    }

    @Override
    public boolean trySalvage(Player player) {
        return false;
    }
}
