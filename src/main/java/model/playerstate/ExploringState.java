package model.playerstate;

import model.*;

public class ExploringState extends PlayerState{

    @Override
    public String tryFight(Player player, CommandExe exec) {
        Room currentRoom = player.getCurrentRoom();
        if(currentRoom == null){
            return "You are nowhere. This is awkward.";
        }
        Enemy enemy = currentRoom.getFirstAliveEnemy();
        if (enemy == null) {
            return "There is nothing alive to fight here.";
        }

        player.setPlayerState(new EncounterState());
        exec.setExecuted();

        String result = CombatSystem.fight(player, enemy);

        if (!enemy.isAlive()) {
            currentRoom.getRoomEnemies().remove(enemy);
            result += "\n" + enemy.getName() + " is unalived!";
        }

        if (!player.isAlive()) {
            result += "\nGame Over!";
        }
        return result;
    }

    @Override
    public String tryMove(Player player,  String dir, CommandExe exec) {
        Room room = player.getCurrentRoom();
        // check if valid direction
        if (room.getRoomExits().containsKey(dir)) {
            player.setCurrentRoom(room.getRoomExits().get(dir).getTarget());
            exec.setExecuted();
            return "You moved " + dir + "." + "\n" +
                    "Current room: " + player.getCurrentRoom().getRoomName();

        } else {
            return "You can't move " + dir + " from here.";
        }
    }

    @Override
    public String tryTake(Player player, String input, CommandExe exec) {
        // takeItem returns true if the item is in the room
        if( player.takeItem( input ) ) {
            // we took an item from the room
            exec.setExecuted();
            return input + " added to your inventory.";
        } else {
            return "I don't see that here.";
        }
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
