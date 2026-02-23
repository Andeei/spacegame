package model.handlers;

import model.commands.UnknownCommand;
import model.commands.Command;

public class UnknownHandler extends CommandHandler {


    @Override
    public Command tryParse( String input ) {
        return new UnknownCommand();
    }

}
