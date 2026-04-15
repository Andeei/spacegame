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

    public MoveCommand( String direction, Player player ) {
        this.direction = direction;
        this.room = player.getCurrentRoom();
        this.player = player;
    }

    public void execute() {
            this.executed = this.player.getPlayerState().tryMove(player, this.direction);
            // update room again to be able to undo later
            this.room = player.getCurrentRoom();
    }

    public String undo(){

        if(this.executed) {
            String goBack = swapDirection(direction);
            System.out.println("Room: " + room.getRoomName());

            System.out.println("Room contains opposite dir: " + room.getRoomExits().containsKey(goBack));
            // System.out.println("goBack: " + goBack);

            if (room.getRoomExits().containsKey(goBack)) {
                player.setCurrentRoom(player.getRoomNameTo(goBack));
                return "You moved back to the " + goBack + " room.";
            }

            return "You walked into a wall and hit your head.";
        }
        return "You didn't move in the first place.";
    }

    // used to undo a move command by swapping directions
    private String swapDirection(String dir){
        return switch ( dir ) {
            case "north" -> "south";
            case "south" -> "north";
            case "east" -> "west";
            case "west" -> "east";
            default -> dir;
        };

    }

}
