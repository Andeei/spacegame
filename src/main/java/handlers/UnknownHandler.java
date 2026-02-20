package handlers;

import commands.UnknownCommand;
import controller.Command;

public class UnknownHandler extends CommandHandler {


    @Override
    public Command tryParse( String input ) {
        return new UnknownCommand();
    }

}
