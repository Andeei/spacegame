package model.playerstate;

import model.enemy.Enemy;
import model.*;
import model.puzzles.PuzzleEvent;

/*
    ExploringState indicates that the player is not in
    a specific menu that requires menu-specific inputs. This
    is a sort of "default state" for the player.

    Fighting, taking items, and moving are available inputs
    while the player is in this state.
 */
public class ExploringState extends PlayerState{

    // Attempt to initiate a fight with enemies in a room.
    @Override
    public boolean tryFight(Player player)  {
        Room currentRoom = player.getCurrentRoom();
        if(currentRoom == null){
            player.getModel().getView().printMessage("You are nowhere. This is awkward.");
            return false;
        }

        // Give puzzles a chance to block or replace normal combat.
        PuzzleEvent fightEvent = PuzzleEvent.beforeFight(player);
        player.getModel().getPuzzleManager().notifyObservers(fightEvent);
        if (fightEvent.isCancelled()) {
            return fightEvent.isHandled();
        }

        // Check to ensure the room has an enemy to fight.
        Enemy enemy = currentRoom.getFirstAliveEnemy();
        if (enemy == null) {
            player.getModel().getView().printMessage("There is nothing alive to fight here.");
            return false;
        }

        // Change player state to being in an encounter before initiating fight
        player.setPlayerState(new EncounterState());

        CombatSystem.fight(player, enemy);
        String result = "";

        // Player wins
        if (!enemy.isAlive()) {
            currentRoom.getRoomEnemies().remove(enemy);
            result += "\n" + enemy.getName() + " is unalived!";
        }

        // Player loses
        if (!player.isAlive()) {
            result += "\nGame Over!";
        }
        // take player out of EncounterState
        player.setPlayerState(new ExploringState());
        player.getModel().getView().printMessage(result);
        return true;
    }

    // Attempt to move in a given direction
    // String dir - the direction to move towards
    @Override
    public boolean tryMove(Player player,  String dir) {
        Room room = player.getCurrentRoom();
        // check if valid direction
        if (room.getRoomExits().containsKey(dir)) {

            // Give puzzles a chance to block movement before the room changes.
            PuzzleEvent moveEvent = PuzzleEvent.beforeMove(player, dir);
            player.getModel().getPuzzleManager().notifyObservers(moveEvent);

            if (moveEvent.isCancelled()) {
                return moveEvent.isHandled();
            }

            player.setCurrentRoom(room.getRoomExits().get(dir).getTarget());
            player.getCurrentRoom().notifyEnemiesPlayerMoved();
            player.getModel().getView().printMessage("You moved " + dir + "." + "\n" +
                    "Current room: " + player.getCurrentRoom().getRoomName());
            return true;

        } else {
            player.getModel().getView().printMessage("You can't move " + dir + " from here.\n");
            return false;
        }
    }

    // Attempt to take an item and add to inventory
    // String input - the item to try taking
    @Override
    public boolean tryTake(Player player, String input) {
        int takenCount = player.takeItems(input);
        if( takenCount > 0 ) {
            // Adds color to the item name
            String coloredItem = player.getModel().getView().colorItem(input);

            if (takenCount == 1) {
                player.getModel().getView().printMessage(coloredItem + " added to your inventory.\n\n");
            } else {
                player.getModel().getView().printMessage(takenCount + " " + coloredItem + " added to your inventory.");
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

        // Give puzzles a first chance to handle the item use before default use logic.
        PuzzleEvent useEvent = PuzzleEvent.useItem(player, target);
        player.getModel().getPuzzleManager().notifyObservers(useEvent);

        if (useEvent.isHandled()) {
            return !useEvent.isCancelled();
        }

        if (target.equalsIgnoreCase("terminal")) {
            if (player.getCurrentRoom().hasTerminal()) {
                player.setPlayerState(new ShoppingState());
                player.getModel().getView().printMessage("Connecting to terminal....[Access Granted].");
                player.getModel().getView().printMessage("Type 'use switch' to power the terminal off.");
                return true;
            } else {
                player.getModel().getView().printMessage("You can't do that here. There is no terminal access.");
                return false;
            }
        }
        // Handle other use items like vials.
        player.getModel().getView().printMessage("You can't use " + target + " right now.");
        return false;
    }

    // Look functional enabled for exploring state.
    @Override
    public boolean tryLook(Player player) {
      Room currentRoom = player.getCurrentRoom();
      // Check if the player is in a room.
      if(currentRoom == null) {
          player.getModel().getView().printMessage("You are nowhere. This is awkward.");
          return false;
      }
      // Output room description and item descriptions.
      player.getModel().getView().welcomeMessage(
              currentRoom.getRoomDescription(),
              currentRoom.printItemDescriptions() + "\n" +currentRoom.printEnemyDescriptions()
      );
      return true;
    }
}
