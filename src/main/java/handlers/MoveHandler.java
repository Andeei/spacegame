package model.handlers;


import model.commands.MoveCommand;
import model.commands.Command;
import model.Player;

public class MoveHandler extends CommandHandler {
    private final Player player;

    public MoveHandler( Player player ) {
        this.player = player;
    }


    @Override
    public Command tryParse( String input ) {
        String[] s = splitInput( input );

        switch ( s.length ) {
            case 1:
                //check if first word is a direction
                if( isDirection( s[0] ) ) {
                    return new MoveCommand( s[0], player );
                } else {
                    return passToNext( input );
                }
            case 2:
                // check if first word is move word
                if( isMovementPrefix( s[0] ) ) {
                    return new MoveCommand( s[1], player );
                } else {
                    return passToNext( input );
                }
            default:
                return passToNext( input );
        }
    }

    // convert n|e|s|w to direction words
    private String mapShortToLong( String dir ) {
        return switch ( dir ) {
            case "n" -> "north";
            case "e" -> "east";
            case "w" -> "west";
            case "s" -> "south";
            default -> dir;
        };
    }


    private boolean isMovementPrefix( String input ) {
        return switch ( input ) {
            case "move", "go", "walk", "run", "head" -> true;
            default -> false;
        };
    }


    private boolean isDirection( String input ) {
        return switch ( mapShortToLong( input ) ) {
            case "north", "south", "east", "west" -> true;
            default -> false;
        };
    }


}
