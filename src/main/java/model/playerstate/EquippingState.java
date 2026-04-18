package model.playerstate;

import model.CommandExe;
import model.Player;
import model.Room;
import model.TerminalRecipe;
import model.items.Item;

/*
    EquippingState is for when the player is in the
    menu asking if they want to equip or salvage a weapon
 */
public class EquippingState extends PlayerState{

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

    @Override
    public boolean tryBuy(Player player, String target) {
        return false;
    }

    // TODO
    @Override
    public boolean tryEquip(Player player) {
        return false;
    }

    // TODO
    @Override
    public boolean trySalvage(Player player) {
        return false;
    }

    @Override
    public boolean tryUse(Player player, String input) {return false;}

    @Override
    public boolean tryLook(Player player) {
        player.getModel().getView().printMessage("You're too busy looking at your stuff to notice anything else.");
        return false;
    }
}
