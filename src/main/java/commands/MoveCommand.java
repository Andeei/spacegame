package commands;

import model.CommandExe;
import model.Player;
import model.Room;
import model.playerstate.ExploringState;

/*
    Attempt to move player to a different room or section of a room
    according to direction.
 */
public class MoveCommand implements Command {
    private String direction;
    private Room room;
    private final Player player;
    private boolean executed = false;

    public MoveCommand(String direction, Player player) {
        this.direction = direction;
        this.room = player.getCurrentRoom();
        this.player = player;
    }

    public void execute() {
            Room beforeMove = this.room;
            this.executed = this.player.getState().tryMove(player, this.direction);
            // update room again to be able to undo later
            if (this.executed) this.room =  beforeMove;
    }

    public String undo() {

        if (this.executed) {
            String goBack = swapDirection(direction);
            player.setCurrentRoom(room.getRoomName());
            return "You moved back to the " + goBack + " room.";
            }
        return "You didn't move in the first place.";
    }

    // used to undo a move command by swapping directions
    private String swapDirection(String dir) {
        return switch (dir) {
            case "north" -> "south";
            case "south" -> "north";
            case "east" -> "west";
            case "west" -> "east";
            default -> dir;
        };

    }

}
