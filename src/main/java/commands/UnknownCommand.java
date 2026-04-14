package commands;

import controller.Command;
import view.GameView;

// For printing "I don't know what that means" if the user types a command that doesn't exist
public class UnknownCommand extends Command {

    private final GameView view;
    private final String input;

    public UnknownCommand(GameView view, String input) {

        this.view = view;
        this.input = input;
    }

    @Override
    public String execute() {

        view.showMessage("I don't know what that means: " + input + "\nType 'help' or 'h' for a list of commands.");
        return "";
    }

//    @Override
//    public void undo() {
//        System.out.println("You cannot undo command.");
//    }

}
