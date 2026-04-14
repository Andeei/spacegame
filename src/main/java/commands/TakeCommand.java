package commands;

import controller.Command;
import model.Item;
import model.Player;
import model.Room;

public class TakeCommand extends Command {
    private final Player player;
    private final String input;

    private Item takenItem;
    private Room originalRoom;

    public TakeCommand( String input, Player player ) {
        this.input = input;
        this.player = player;
    }

    @Override
    public String execute() {

        Room currentRoom = player.getCurrentRoom();

        if (currentRoom == null) {
            return "How did you get here?";
        }

        Item item = currentRoom.getItem( input );

        if (item != null) {
            originalRoom = currentRoom;
            takenItem = item;
            player.getInventory().add( item );
            currentRoom.getRoomItems().remove( item );
            return "Ok.";
        } else {
            return "I don't see that here.";
        }
    }

    @Override
    public void undo() {
        if (takenItem != null && originalRoom != null) {
            player.getInventory().remove(takenItem);
            originalRoom.getRoomItems().add(takenItem);
        }
    }

    @Override
    public boolean isUndoable() {
        return true;
    }


}
