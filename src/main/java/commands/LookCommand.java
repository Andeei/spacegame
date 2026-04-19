package commands;

import model.Player;
import model.Room;
import model.items.Item;
import view.GameView;

// Displays the player's current room and items when they look
public class LookCommand implements Command {
    private final Player player;
    private boolean executed = false;

    public LookCommand(Player player) {
        this.player = player;
    }

    @Override
    public void execute() {
        Room currentRoom = player.getCurrentRoom();
        GameView view = player.getModel().getView();

        StringBuilder output = new StringBuilder();
        output.append(view.colorRoomDescription(currentRoom.getRoomDescription())).append("\n");

        for (Item item : currentRoom.getRoomItems()) {
            output.append(view.colorItemDescription(item.getName(), item.getDescription())).append("\n");
        }
        this.executed = player.getPlayerState().tryLook(player);
        view.printMessage(output.toString());
    }

    @Override
    public String undo() {
        return "Sorry, can't delete what's already in the console.";
    }
}
