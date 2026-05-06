package model.playerstate;

import model.CommandExe;
import model.Player;
import model.Room;
import model.TerminalRecipe;
import model.items.Item;

/*
    Shopping state is when the player is in a
    terminal menu that allows them to make weapons out
    of collected plasteel.
 */
public class ShoppingState extends PlayerState {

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
    public boolean tryBuy(Player player, String target) {
        Room room = player.getCurrentRoom();
        if (room == null || room.getTerminalRecipes() == null || room.getTerminalRecipes().isEmpty()) {
            player.getModel().getView().printMessage("There are no recipes to buy.");
            return false;
        }
        for (TerminalRecipe recipe : room.getTerminalRecipes()) {
            Item item = recipe.getItem();

            if (item != null && item.getName() != null && item.getName().equalsIgnoreCase(target)) {
                int cost = recipe.getCost();
                int available = player.countPlastasteel();

                if (available < cost) {
                    player.getModel().getView().printMessage("You need " + cost + " plastasteel to make "
                            + item.getName() + "\n You have " + available + " plastasteel.");
                    return false;
                }
                player.consumePlastasteel(cost);
                player.getInventory().add(item);
                player.getModel().getView().printMessage("You have crafted " + item.getName() + " for " + cost + " plastasteel.");
                player.getData().currencySpent += cost;
                notifyChanges(player.getData());
                return true;
            }
        }
        player.getModel().getView().printMessage("For whatever reason, that item is not available.");
        return false;
    }

    // Equipping are not available in the terminal.
    @Override
    public boolean tryEquip(Player player, String target) {
        player.getModel().getView().printMessage("You can't equip anything while in a terminal.");
        return false;
    }

    @Override
    public boolean tryUpgrade(Player player, int choice) {
        player.getModel().getView().printMessage(choice + " what?");
        return false;
    }

    @Override
    public boolean trySalvage(Player player) {
        return false;
    }

    @Override
    public boolean tryUse(Player player, String target) {
        // Power off command
        if (target.equalsIgnoreCase("power")) {
            player.getModel().getView().printMessage("The terminal powers off and hums a soft 'meow'.");
            player.setPlayerState(new ExploringState());
            return true;
        }
        // Connect to terminal command
        if (target.equalsIgnoreCase("terminal")) {
            player.getModel().getView().printMessage("Connecting to terminal....[Access Granted].");
            return true;
        }
        // All else Invalid command
        player.getModel().getView().printMessage("Invalid terminal command.");
        return false;
    }

    @Override
    public boolean tryLook(Player player) {
        Room room = player.getCurrentRoom();
        if (room == null) {
            player.getModel().getView().printMessage("The terminal flickers.");
            return false;
        }

        player.getModel().getView().printMessage("=== TERMINAL ===");

        if (room.getTerminalRecipes() == null || room.getTerminalRecipes().isEmpty()) {
            player.getModel().getView().printMessage("There are no recipes to buy.");
            return true;
        }
        StringBuilder out = new StringBuilder("Available recipes: \n");
        for (TerminalRecipe recipe : room.getTerminalRecipes()) {
            Item item = recipe.getItem();
            if (item != null) {
                out.append("- ")
                        .append(item.getName())
                        .append(" : ")
                        .append("[")
                        .append(item.getDescription())
                        .append("] : ")
                        .append(recipe.getCost())
                        .append(" plastasteel\n");

            }
        }
        player.getModel().getView().printMessage(out.toString());
        return true;
    }


}
