package commands;

import model.Player;
import model.items.Item;

import java.util.Iterator;

public class ReadCommand implements Command {
        private final Player player;
        private final String input;
        private boolean executed = false;

        public ReadCommand(String input, Player player) {
            this.input = input;
            this.player = player;
        }

        // print held description of an item (only used for logs in log room)
        public void execute() {
            if (player.getCurrentRoom() == null || input == null) {
                player.getModel().getView().printMessage("You don't feel like reading that, actually");
                return;
            }

            for (Item item : player.getCurrentRoom().getRoomItems()) {
                if (item.getName().equalsIgnoreCase(input.trim())) {
                    player.getModel().getView().printMessage(item.getHeldDescription());
                    break;
                }
            }
        }

        public String undo() {
            return "Can't take back what was printed to the console.";
        }

    }

