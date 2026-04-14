package commands;

import controller.Command;
import model.Player;
import model.Room;

public class MoveCommand extends Command {
    private final String direction;
    private final Room room;
    private final Player player;
    private String previousRoom;

    public MoveCommand( String direction, Player player ) {
        this.direction = direction;
        this.room = player.getCurrentRoom();
        this.player = player;
    }

    public String execute() {

        // check if valid direction
        if( room.getRoomExits().containsKey( direction ) ) {
            player.setCurrentRoom( room.getRoomExits().get( direction ) );
            return "You moved " + direction + ".";
        } else {
            return "You can't move " + direction + " from here.";
        }
    }

    @Override
    public void undo() {
        // check if we can undo
        if (previousRoom != null) {
            player.setCurrentRoom(previousRoom);
        }
    }

    @Override
    public boolean isUndoable() {
        // undo checks
        return true;
    }

}
