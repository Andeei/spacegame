package handlers;

import commands.UnknownCommand;
import controller.Command;
import view.GameView;

public class UnknownHandler extends CommandHandler {

    private final GameView view;

    public UnknownHandler( GameView view ) {
        this.view = view;
    }

    @Override
    public Command tryParse( String input ) {
        return new UnknownCommand(view, input);
    }

}
