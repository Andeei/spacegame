package commands;

import view.GameView;
import controller.Command;

public class HelpCommand extends Command
{
    private final GameView view;

    public HelpCommand(GameView view)
    {
        this.view = view;
    }

    @Override
    public String execute()
    {
        view.showHelp();
        return "";
    }
}
