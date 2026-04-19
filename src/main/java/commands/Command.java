package commands;


public interface Command {

    /*
    implementations of execute() within concrete command
    objects are different based on whether the command is only
    callable within a state. Generally, if the output of a command
    will not interfere or interrupt the current gameplay, it is
    not a command that needs to be within a state.

    If it is a command that can be invoked any time, implementation
    of command behaviors should be done within execute(), and
    player.getModel().getView().printMessage(String) is called at the end
    of execution. If it has one, the command's boolean execute attribute is
    also set.

    If it is a command that should only execute within a certain state,
    the execute() method only has a call to the state's implementation
    of command behaviors via player.getPlayerState().actionMethod(Player, ...).
    Additionally, the command's boolean execute attribute is set to the
    outcome of this call.
     */
    public void execute();

    public String undo();


}
