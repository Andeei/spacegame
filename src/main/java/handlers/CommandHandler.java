package model.handlers;

import model.commands.Command;

public abstract class CommandHandler {

    private CommandHandler next;


    public void setNext( CommandHandler next ) {
        this.next = next;
    }

    public Command tryParse( String input ) {
        return null;
    }

    public String[] splitInput( String input ) {
        return input.split( "\\s+" );
    }

    protected Command passToNext( String input ) {
        return this.next.tryParse( input );
    }


}
