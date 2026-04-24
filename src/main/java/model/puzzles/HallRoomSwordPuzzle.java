package model.puzzles;

import model.CombatSystem;
import model.Player;
import model.Room;
import model.enemy.Enemy;
import model.items.Item;
import model.items.Weapon;
import model.playerstate.EncounterState;
import model.playerstate.ExploringState;

// Puzzle for the hall room.
// The player must pick up the sword, then use it to fight the goblin.
public class HallRoomSwordPuzzle implements PuzzleObserver {

    private static final String HALL_ROOM = "hall";
    private static final String SWORD = "sword";
    private static final String SWORD_TYPO = "sowrd";
    private static final String GOBLIN = "goblin";

    @Override
    public void onPuzzleEvent(PuzzleEvent event) {
        // The hall puzzle reacts to the plain "fight" command and to "use sword".
        if (event.getType() == PuzzleEvent.Type.BEFORE_FIGHT) {
            handleBeforeFight(event);
        }

        if (event.getType() == PuzzleEvent.Type.USE_ITEM) {
            handleUseItem(event);
        }
    }

    private void handleBeforeFight(PuzzleEvent event) {
        // Only intercept fights in the hall.
        if (!event.isInRoom(HALL_ROOM)) {
            return;
        }

        Player player = event.getPlayer();
        Room room = player.getCurrentRoom();
        Enemy goblin = findAliveEnemy(room, GOBLIN);

        if (goblin == null) {
            return;
        }

        // Fighting bare-handed is the failure path for this puzzle.
        if (!hasInventoryItem(player, SWORD)) {
            // Delay between messages so the defeat reads like a short scene.
            try {
                player.getModel().getView().printMessage("You try to fight the goblin with your bare hands!\n");
                Thread.sleep(1000);
                player.getModel().getView().printMessage("It's a struggle!\n");
                Thread.sleep(1000);
                player.getModel().getView().printMessage("The goblin overpowers you and tears you to shreds.\n");
                Thread.sleep(1000);
                player.getModel().getView().printMessage("--GAME OVER--");

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            player.setHealth(0);
            player.getModel().setGameOver(true);
            event.markHandled();
            event.cancel();
            return;
        }

        // Having the sword is not enough; the player must use it.
        player.getModel().getView().printMessage("Your conscience is telling you not to fight the goblin...\n");
        event.markHandled();
        event.cancel();
    }

    // Check whether an item with this name is in the player's inventory.
    private boolean hasInventoryItem(Player player, String itemName) {
        for (Item item : player.getInventory()) {
            if (item.getName().equalsIgnoreCase(itemName)) {
                return true;
            }
        }
        return false;
    }

    private void handleUseItem(PuzzleEvent event) {
        // Only "use sword" in the hall belongs to this puzzle.
        if (!event.isInRoom(HALL_ROOM) || !isSwordTarget(event.getTarget())) {
            return;
        }

        Player player = event.getPlayer();
        Room room = player.getCurrentRoom();

        // The player must take the sword before it can be used.
        Item item = findInventoryItem(player, SWORD);
        if (!(item instanceof Weapon sword)) {
            player.getModel().getView().printMessage("You must pick up a weapon...try looking around.\n\n");

            event.markHandled();
            event.cancel();
            return;
        }

        // If the goblin is gone, consume the use command but do not start combat.
        Enemy goblin = findAliveEnemy(room, GOBLIN);
        if (goblin == null) {
            try {
                player.getModel().getView().printMessage("You swing your sword...");
                Thread.sleep(1000);
                player.getModel().getView().printMessage("Oh how strong you are!\n\n");
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            event.markHandled();
            return;
        }

        // Equip the sword for this combat so CombatSystem uses the weapon damage.
        player.setEquippedWeapon(sword);
        player.setPlayerState(new EncounterState());

        CombatSystem.fight(player, goblin);
        String result = "";

        if (!goblin.isAlive()) {
            room.removeEnemy(goblin);
            result += "\nYou defeated the goblin! The hall looks clear.";
        }

        if (!player.isAlive()) {
            result += "\n--GAME OVER--";
            player.getModel().setGameOver(true);
        }

        player.setPlayerState(new ExploringState());
        player.getModel().getView().printMessage(result);

        // Mark handled so ExploringState does not print "You can't use sword right now."
        event.markHandled();
    }

    // Accept the intended command and the common "sowrd" typo.
    // The inventory lookup still uses the real item name.
    private boolean isSwordTarget(String target) {
        return SWORD.equals(target) || SWORD_TYPO.equals(target);
    }

    // Find an item in the inventory by name and return the actual object.
    private Item findInventoryItem(Player player, String itemName) {
        for (Item item : player.getInventory()) {
            if (item.getName().equalsIgnoreCase(itemName)) {
                return item;
            }
        }
        return null;
    }

    // Find the specific enemy this puzzle cares about.
    private Enemy findAliveEnemy(Room room, String enemyName) {
        if (room == null) {
            return null;
        }

        for (Enemy enemy : room.getRoomEnemies()) {
            if (enemy.isAlive() && enemy.getName().equalsIgnoreCase(enemyName)) {
                return enemy;
            }
        }
        return null;
    }


}
