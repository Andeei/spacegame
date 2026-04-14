package spacegame;
import commands.HelpCommand;
import controller.Command;
import controller.GameController;
import enemy.ChaseEnemy;
import enemy.PatrolEnemy;
import model.*;
import view.GameView;

import java.io.IOException;
import java.util.Set;
import java.util.List;

public enum GameEngine {

    INSTANCE;

    private final GameModel model;
    private final GameController controller;
    private final GameView view;
    private final Player player;


    GameEngine() {
        this.view = new GameView();
        this.model = new GameModel( view );
        this.player = new Player( model );
        this.controller = new GameController( player, view );
    }

    public void run() throws IOException {
        System.out.println( "Game engine is running" );

        model.loadFromJSON();
        player.setCurrentRoom( "start" );

        // add enemies
        player.addEnemyObserver(new ChaseEnemy("Alien Guard", "start"));
        player.addEnemyObserver(new PatrolEnemy("Security Drone", List.of("hall", "treasure")));

        // int turns = 0;

        // display help menu at start
        view.showWelcome();
        view.showMessage("Would you like instructions? (Please type 'help' or 'h' now or anytime during the game) or type 'start' to begin");

        String input1;
        do {
            view.showPrompt();
            input1 = controller.getInput();

            // undo & redo commands
            if (input1.equals("undo") || input1.equals("u")) {
                view.printMessage(controller.undoLastCommand());
                continue;
            }
            if (input1.equals("redo") || input1.equals("r")) {
                view.printMessage(controller.redoLastCommand());
                continue;
            }

            if (input1.equals("help") || input1.equals("h")) {
                new HelpCommand(view).execute();
            }
            else if (!input1.equals("start")) {
                view.showMessage("Please type 'help', 'h', or 'start' to begin the game");
            }
        } while (!input1.equals("start"));

        while( !model.isGameOver() ) {

            // turns++;

            System.out.println( "-------------------------------------" );

            // System.out.println("Turn: " + turns);

            // get the current room
            Room currentRoom = player.getCurrentRoom();

            // print room description
            System.out.println( currentRoom.getRoomDescription() );

            // describe items in room
            for ( Item item : currentRoom.getRoomItems() ) {
                System.out.println( view.colorItemDescription(
                        item.getItemName(),
                        item.getItemDescription()
                ));
            }

            view.showPrompt();
            // get input:
            String input = controller.getInput();

            // undo command
            if (input.equals("undo") || input.equals("u")) {
                view.printMessage(controller.undoLastCommand());
                continue;
            }
            // redo command
            if (input.equals("redo") || input.equals("r")) {
                view.printMessage(controller.redoLastCommand());
                continue;
            }

            // help
            if (input.equals("help") || input.equals("h")) {
                new HelpCommand(view).execute();
                continue;
            }

            // execute command & show output
            Command cmd = controller.parseInput( input );

            view.printMessage( controller.invokeCommand( cmd ) );


            if( Set.of( "exit", "quit", "esc" ).contains( input ) ) {
                model.setQuitRequested( true );
            }


        }

    }

}