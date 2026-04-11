package model.playerstate;

import model.*;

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
    public boolean tryFight(Player player) {
        Room currentRoom = player.getCurrentRoom();
        if(currentRoom == null){
            player.getModel().getView().printMessage("You are nowhere. This is awkward.");
            return false;
        }

        // Check to ensure the room has an enemy to fight.
        Enemy enemy = currentRoom.getFirstAliveEnemy();
        if (enemy == null) {
            player.getModel().getView().printMessage("There is nothing alive to fight here.");
            return false;
        }

        // Change player state to being in an encounter before initiating fight
        player.setPlayerState(new EncounterState());

        String result = CombatSystem.fight(player, enemy);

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
        // takeItem returns true if the item is in the room
        if( player.takeItem( input ) ) {
            player.getModel().getView().printMessage(input + " added to your inventory.");
            return true;
        } else {
            player.getModel().getView().printMessage("I don't see that here.");
            return false;
        }
    }

    @Override
    public boolean tryBuy(Player player) {
        player.getModel().getView().printMessage("You are not in a weapons terminal.");
        return false;
    }

    @Override
    public boolean tryEquip(Player player) {
        player.getModel().getView().printMessage("The air does not make for a good weapon to try equipping.");
        return false;
    }

    @Override
    public boolean trySalvage(Player player) {
        player.getModel().getView().printMessage("You want to salvage your only weapon?");
        return false;
    }

}
