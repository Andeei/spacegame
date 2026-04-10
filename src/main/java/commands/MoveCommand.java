package commands;

import model.CommandExe;
import model.Player;
import model.Room;
import model.playerstate.ExploringState;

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

    public String execute() {
            CommandExe exec = new CommandExe();
            String result = this.player.tryMove(this.direction, exec);
            this.executed = exec.isExecuted();
            return result;
    }

    public String undo(){

        room = player.getCurrentRoom();
       String goBack = swapDirection(direction);
        System.out.println("Room: " + room.getRoomName());

        System.out.println("Room contains opposite dir: " + room.getRoomExits().containsKey( goBack ));
       // System.out.println("goBack: " + goBack);

       if( room.getRoomExits().containsKey( goBack ) ) {
           player.setCurrentRoom( player.getRoomNameTo( goBack ) );
           return "You moved back to the " + goBack + " room.";
       }

       return "You walked into a wall and hit your head.";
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
