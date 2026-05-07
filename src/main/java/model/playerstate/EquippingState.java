package model.playerstate;

import model.*;
import model.items.Armor;
import model.items.Item;
import model.items.Weapon;

/*
    EquippingState is for when the player is in the
    menu asking if they want to equip or salvage a weapon
 */
public class EquippingState extends PlayerState {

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
    public boolean tryEquip(Player player, String target) {
        Item item = player.stringToItem(target);
        // If item is null, then the item is not available.
        if (item == null) {
            player.getModel().getView().printMessage("That item is not available.");
            return false;
        }

        if (item instanceof Weapon weapon) {
            player.setEquippedWeapon(weapon);
            player.getModel().getView().printMessage("You equipped " + weapon.getName() + ".");
            return true;
        }

        if (item instanceof Armor armor) {
            if (armor.isNull()) {
                player.getModel().getView().printMessage("That item is not armor.");
                return false;
            }

            switch (armor.getArmorSlot()) {
                case HELMET -> {
                    player.setEquippedHelmet(armor);
                    player.getModel().getView().printMessage("You equipped " + armor.getName() + ".");
                    player.updateArmorFromEquipment();
                    return true;
                }
                case SUIT -> {
                    player.setEquippedSuit(armor);
                    player.getModel().getView().printMessage("You equipped " + armor.getName() + ".");
                    player.updateArmorFromEquipment();
                    return true;
                }
            }
        }
        player.getModel().getView().printMessage("That item is not available. For some reason.");
        return false;
    }

    // TODO
    @Override
    public boolean trySalvage(Player player) {
        return false;
    }

    @Override
    public boolean tryUse(Player player, String input) {
        if (input.equalsIgnoreCase("close")) {
            player.getModel().getView().printMessage("You closed your inventory.");
            player.setState(new ExploringState());
            return true;
        }
        return false;
    }

    @Override
    public boolean tryLook(Player player) {
        player.getModel().getView().printMessage("You're too busy looking at your stuff to notice anything else.");
        return false;
    }

    @Override
    public boolean tryUpgrade(Player player, int choice) {
        player.getModel().getView().printMessage(choice + " what?");
        return false;
    }
}
