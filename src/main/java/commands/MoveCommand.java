package commands;

import controller.Command;
import model.Player;
import model.Room;

public class MoveCommand extends Command {
    private final String direction;
    private final Room room;
    private final Player player;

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

    public String undo(){
        String goBack = swapDirection(direction);
        player.setCurrentRoom( room.getRoomExits().get( goBack ) );
        return "You moved back to the " + goBack + " room.";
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
