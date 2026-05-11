package model.playerstate;

import model.*;
import model.entities.enemy.Enemy;
import model.entities.enemy.EnragedAttackStrategy;
import model.entities.enemy.RandEnemy;
import model.items.Consumable;
import model.items.Item;

import java.util.Random;

/*
    ExploringState indicates that the player is not in
    a specific menu that requires menu-specific inputs. This
    is a sort of "default state" for the player.

    Fighting, taking items, and moving are available inputs
    while the player is in this state.
 */
public class ExploringState extends PlayerState {

    // Attempt to initiate a fight with enemies in a room.
    @Override
    public boolean tryFight(Player player) {
        Room currentRoom = player.getCurrentRoom();
        if (currentRoom == null) {
            player.getModel().getView().printMessage("You are nowhere. This is awkward.");
            return false;
        }

        // Check to ensure the room has an enemy to fight.
        Enemy enemy = currentRoom.getFirstAliveEnemy();
        if (enemy == null) {
            player.getModel().getView().printMessage("There is nothing alive to fight here.");
            return false;
        }

        CombatSystem.fight(player, enemy);
        String result = "";

        // Player wins
        if (!enemy.isAlive()) {
            currentRoom.getRoomEnemies().remove(enemy);
            result += "\n" + enemy.getName() + " is unalived!";
            player.updateKills();
        }

        // Enemy context switch based on enemy count.
        int triggerCount = 1 + new Random().nextInt(3);
        if (currentRoom.getRoomEnemies().size() == triggerCount) {
            for (Enemy remainingEnemy : currentRoom.getRoomEnemies()) {
                remainingEnemy.setStrategy(new EnragedAttackStrategy());
                player.getModel().getView().printMessage(remainingEnemy.getName() + " now enraged!");
            }
        }

        // Player loses
        if (!player.isAlive()) {
            result += "\nGame Over!";
            System.exit(0);
        }

        player.getModel().getView().printMessage(result);
        return true;
    }

    // Attempt to move in a given direction
    // String dir - the direction to move towards
    // Attempt to move in a given direction
    // String dir - the direction to move towards
    @Override
    public boolean tryMove(Player player, String dir) {
        Room room = player.getCurrentRoom();
        // check if valid direction
        if (room.getRoomExits().containsKey(dir)) {
            if (room.getRoomExits().get(dir).isLocked()){
                if (!player.hasItem(player.stringToItem("ID card"))){
                    player.getModel().getView().printMessage("You are missing an item to enter.");
                    return false;
                }
            }
            if(room.getRoomTheme() == RoomTheme.MILITARY){
                if(room.hasAliveEnemies()){
                    player.getModel().getView().printMessage("You must kill all the soldiers before you can proceed!");
                    return false;
                }
            }
            player.setCurrentRoom(room.getRoomExits().get(dir).getTarget());
            player.getModel().getView().printMessage("You moved " + dir + "." + "\n" +
                    "Current room: " + player.getCurrentRoom().getRoomName());
            return true;

        } else {
            player.getModel().getView().printMessage("You can't move " + dir + " from here.");
            return false;
        }
    }

    // Attempt to take an item and add to inventory
    // String input - the item to try taking
    @Override
    public boolean tryTake(Player player, String input) {
        int takenCount = player.takeItems(input);
        if (takenCount > 0) {
            if (takenCount == 1) {
                player.getModel().getView().printMessage(input + " added to your inventory.");
            } else {
                player.getModel().getView().printMessage(takenCount + " " + input + " added to your inventory.");
            }
            return true;
        } else {
            player.getModel().getView().printMessage("I don't see that here.");
            return false;
        }
    }

    @Override
    public boolean tryBuy(Player player, String target) {
        player.getModel().getView().printMessage("You are not in a weapons terminal.");
        return false;
    }

    @Override
    public boolean tryEquip(Player player, String target) {
        player.getModel().getView().printMessage("The air does not make for a good weapon to try equipping.");
        return false;
    }

    @Override
    public boolean trySalvage(Player player) {
        player.getModel().getView().printMessage("You want to salvage your only weapon?");
        return false;
    }

    // Part of terminal functionality.
    @Override
    public boolean tryUse(Player player, String target) {
        if (target.equalsIgnoreCase("terminal")) {
            if (player.getCurrentRoom().hasTerminal()) {
                ShoppingState shoppingState = new ShoppingState();
                player.setState(shoppingState);
                player.getModel().getView().printMessage("Connecting to terminal....[Access Granted].");
                player.getModel().getView().printMessage("Type 'use switch' to power the terminal off.");
                shoppingState.tryLook(player);
                return true;
            } else {
                player.getModel().getView().printMessage("You can't do that here. There is no terminal access.");
                return false;
            }
        }
        // Handle other use items like vials.
        Item item = player.stringToItem(target);
        if (item instanceof Consumable consumable) {
            player.heal(consumable.getHealingAmount());
            player.getInventory().remove(consumable);
            player.getModel().getView().printMessage("You used " + item.getName() + " right now.");
            return true;
        }

        player.getModel().getView().printMessage("You can't use " + target + " right now.");
        return false;
    }

    // Look functional enabled for exploring state.
    @Override
    public boolean tryLook(Player player) {
        Room currentRoom = player.getCurrentRoom();
        // Check if player is in a room.
        if (currentRoom == null) {
            player.getModel().getView().printMessage("You are nowhere. This is awkward.");
            return false;
        }
        // Output room description and item descriptions.
        player.getModel().getView().welcomeMessage(
                currentRoom.getRoomDescription(),
                currentRoom.printItemDescriptions() + "\n" + currentRoom.printEnemyDescriptions()
        );
        return true;
    }

    @Override
    public boolean tryUpgrade(Player player, int choice) {
        player.getModel().getView().printMessage(choice + " what?");
        return false;
    }
}
