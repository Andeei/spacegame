package model.puzzles;

import model.Player;

// concrete observer puzzle for the start room.
// the player must take and use the lamp before leaving, or they fall into the hole.
public class StartRoomLampPuzzle implements PuzzleObserver {
    private static final String START_ROOM = "start";
    private static final String LAMP = "lamp";

    // once true, the player has revealed the hole and can safely leave the room.
    private boolean lampUsed = false;

    @Override
    public void onPuzzleEvent(PuzzleEvent event) {
        // The lamp puzzle cares about using the lamp and moving out of the room.
        if (event.getType() == PuzzleEvent.Type.USE_ITEM) {
            handleUseItem(event);
        }

        if (event.getType() == PuzzleEvent.Type.BEFORE_MOVE) {
            handleBeforeMove(event);
        }
    }
    // method to handle the use item event
    private void handleUseItem(PuzzleEvent event) {
        if (!event.isInRoom(START_ROOM) || !event.getTarget().equals(LAMP)) {
            return;
        }

        Player player = event.getPlayer();

        // the player has to pick up the lamp before "use lamp" can solve the puzzle.
        if (player.stringToItem(LAMP) == null) {
            player.getModel().getView().printMessage(
                    "You can't use the " + "\u001B[33m" + "lamp" + "\u001B[0m" + "...did you pick it up?\n");
            event.markHandled();
            event.cancel();
            return;
        }

        lampUsed = true;
        player.getModel().getView().printMessage(
                "You light the " + "\u001B[33m" + "lamp" + "\u001B[0m"
                        + ". The room starts to appear and reveals a massive deep hole in the floor in front of you.\n\n"
        );
        event.markHandled();
    }

    private void handleBeforeMove(PuzzleEvent event) {
        // ignore movement outside the start room or after the lamp has already been used.
        if (!event.isInRoom(START_ROOM) || lampUsed) {
            return;
        }

        Player player = event.getPlayer();

        // delay between messages so the fall feels like a short scene instead of one print.
        try {
            player.getModel().getView().printMessage("You step into the darkness and start falling...\n");
            Thread.sleep(3000);
            player.getModel().getView().printMessage("The floor swallows you into the darkness.\n");
            Thread.sleep(3000);
            player.getModel().getView().printMessage("Darkness clouds your vision.\n");
            Thread.sleep(3000);
            player.getModel().getView().printMessage("You scream for help.\n");
            Thread.sleep(3000);

            player.getModel().getView().printMessage("--GAME OVER--");

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        // kill the player.
        player.setHealth(0);
        // set game over to true, ending the game.
        player.getModel().setGameOver(true);

        // stop the original move command because the player died before changing rooms.
        event.markHandled();
        event.cancel();
    }

}
