package spacegame;

import commands.Command;
import controller.GameController;
import model.*;
import model.playerstate.ExploringState;
import model.playerstate.ShoppingState;
import view.GameView;

import java.io.IOException;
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


        // testing loading
        view.welcomeMessage("New Game", "Load Save");

        String inpt = controller.getInput();

        if (inpt.equals("load")) {
            this.player = player.deserializeState(model);
            this.controller.setPlayer(this.player);


        }

        view.printMessage("-".repeat(50));
        renderCurrentScreen();
        // int turns = 0;

        while (!model.isGameOver()) {

            // turns++;

            view.showPrompt();
            // get input:
            String input = controller.getInput();

            if (input.equals("undo")) {
                view.render(controller.undo());
            } else {


                // execute command & show output
                Command cmd = controller.parseInput(input);

                // print result of command
                controller.invokeCommand(cmd);

            }
            if (Set.of("exit", "quit", "esc").contains(input)) {
                model.setQuitRequested(true);
            }
            // update current room
            renderCurrentScreen();

        }
    }
           // print description of current room




            // Added to print out the current room
            private void renderCurrentScreen() {
            if(player.getPlayerState() instanceof ExploringState) {
                 Room currentRoom = player.getCurrentRoom();
                 view.welcomeMessage(
                         currentRoom.getRoomDescription(),
                         currentRoom.printItemDescriptions() + "\n"
+ currentRoom.printEnemyDescriptions());
                 view.printMessage( "-".repeat(50) );
            } else if(player.getPlayerState() instanceof ShoppingState) {
                view.printMessage("=== TERMINAL ===");
                view.printMessage("Use your terminal shop commands here.");
                view.printMessage("Type 'buy <item>' to buy an item.");
                view.printMessage("Available items: plasma-cutter ");
                // TODO show items. Dynamically.
                view.printMessage("Type 'use power' to turn off and leave the terminal.");
                view.printMessage("-".repeat(50));
            }
        }

    }



