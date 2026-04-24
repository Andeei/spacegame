package spacegame;

import commands.Command;
import commands.HelpCommand;
import commands.LookCommand;
import controller.GameController;
import model.*;
import model.items.Item;
import model.playerstate.ExploringState;
import model.playerstate.ShoppingState;
import model.puzzles.StartRoomLampPuzzle;
import model.puzzles.HallRoomSwordPuzzle;
import view.GameView;

import java.io.IOException;
import java.util.Objects;
import java.util.Set;

public enum GameEngine {

    INSTANCE;

    private final GameModel model;
    private final GameController controller;
    private final GameView view;
    private Player player;


    GameEngine() {
        this.view = new GameView();
        this.model = new GameModel( view );
        this.player = new Player( model);
        this.controller = new GameController( player );
    }

    public void run() throws IOException {
        System.out.println("Game engine is running");

        model.loadFromJSON();
        model.testPrint();
        player.setCurrentRoom("start");

        // Register puzzle observers once after rooms/items have loaded.
        model.getPuzzleManager().addObserver(new StartRoomLampPuzzle());
        model.getPuzzleManager().addObserver(new HallRoomSwordPuzzle());

        // testing loading
        view.welcomeMessage("New Game", "Load Save");

        String inpt = controller.getInput();

        if (inpt.equals("load")) {
            this.player = player.deserializeState(model);
            this.controller.setPlayer(this.player);


        }
        // sparkling message after game start
        view.showSparkleMessage("Would you like instructions? (Please type 'help' or 'h' now or anytime during the game) or type 'start' to begin");

        String input1;
        do {
            view.showPrompt();
            input1 = controller.getInput();

            if (isHelpCommand(input1)) {
                new HelpCommand(view).execute();
            } else if (!input1.equals("start")) {
                view.showMessage("Please type 'help', 'h', or 'start' to begin the game");
            }
        } while (!input1.equals("start"));

        view.printMessage("-".repeat(50));
        renderCurrentScreen();
        // int turns = 0;

        while (!model.isGameOver()) {

            // turns++;

            view.showPrompt();
            // get input:
            String input = controller.getInput();
            boolean shouldRenderCurrentScreen = true;

            if (isHelpCommand(input)) {
                new HelpCommand(view).execute();
            } else if (input.equals("undo")) {
                view.render(controller.undo());
            } else {


                // execute command & show output
                Command cmd = controller.parseInput(input);

                // print result of command
                controller.invokeCommand(cmd);
                shouldRenderCurrentScreen = !(cmd instanceof LookCommand);

            }
            if (Set.of("exit", "quit", "esc").contains(input)) {
                model.setQuitRequested(true);
            }
            // Do not render another room screen after a puzzle ends the game.
            if (shouldRenderCurrentScreen && !model.isGameOver()) {
                renderCurrentScreen();
            }

        }
    }
           // print description of current room




            // Added to print out the current room
            private void renderCurrentScreen() {
            if(player.getPlayerState() instanceof ExploringState) {
                 Room currentRoom = player.getCurrentRoom();
                 // comment out if u wanna skip cutscene for testing
                 //printCutScene(currentRoom);
                 view.welcomeMessage(
                         currentRoom.getRoomDescription(),
                         colorItemDescriptions(currentRoom) + "\n"
+ currentRoom.printEnemyDescriptions());
                 view.printMessage( "-".repeat(50) );
            } else if(player.getPlayerState() instanceof ShoppingState) {
                view.printMessage("=== TERMINAL ===");
                view.printMessage("Use your terminal shop commands here.");
                view.printMessage("Type 'buy <item>' to buy an item.");
                view.printMessage("Available items: " + view.colorItem("plasma-cutter"));
                // TODO show items. Dynamically.
                view.printMessage("Type 'use power' to turn off and leave the terminal.");
                view.printMessage("-".repeat(50));
            }
        }

        private boolean isHelpCommand(String input) {
            return input.equals("help") || input.equals("h");
        }

        private String colorItemDescriptions(Room room) {
            String out = "";
            for (Item item : room.getRoomItems()) {
                out += view.colorItemDescription(item.getName(), item.getDescription()) + "\n";
            }
            return out;
        }

        private void printCutScene(Room currentRoom){
            // print cutscene lines if room has one
            String line = currentRoom.getNextCutSceneLine();
            while(!Objects.equals(line, "")){
                view.printMessage(line + "\n");
                // wait one second in between each cutscene line
                try {
                    // wait time calculated based on num of characters
                    long waitTime = ((line.length() / 24) + 2) * 1000L;
                    Thread.sleep(waitTime);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                line = currentRoom.getNextCutSceneLine();

            }
        }

    }



