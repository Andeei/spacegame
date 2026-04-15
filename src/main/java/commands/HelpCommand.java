package commands;

import view.GameView;

public class HelpCommand implements Command
{
    private final GameView view;

    public HelpCommand(GameView view)
    {
        this.view = view;
    }

    @Override
    public void execute()
    {
        view.showHelp();
    }

    @Override
    public String undo()
    {
        return "Sorry, can't delete what's already in the console.";
    }
}
