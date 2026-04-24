package model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import view.GameView;
import model.puzzles.PuzzleManager;

import java.io.File;
import java.util.List;
import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;


public class GameModel {
    @JsonIgnore
    private GameView view;

    private boolean quitRequested = false;
    private final boolean victory = false;

    @JsonProperty( "rooms" )
    private List<Room> rooms;     //<- basically the whole game

    public final List<Room> getRooms() {
        return rooms;
    }

    public GameView getView() { return this.view; }

    // default constructor i think the json needs this
    public GameModel() {
    }

    // other, cooler constructor
    public GameModel( GameView view ) {
        this.view = view;
    }


    /*********************************************************************************
     *  loadFromJSON() - loads the JSON file into GameModel
     *  this is kind of complicated. Basically we need to keep a 1:1 mirror between
     *  the "GameModel" object and the JSON file.
     *  This also includes the Room + Item classes and their attributes.
     *  So the data structure of the GameModel (and the JSON file) is:
     *  -------------------------------------------------------------------------------
     *  [rooms]       // the List of all rooms  (GameModel.List<Room>)
     *  +----[roomName] string
     *  +----[roomDescription] string
     *  |
     *  +----[roomItems]  // each Room loads a list of Items (List<Item>)
     *  |    +----[itemName]  string
     *  |    +----[itemWeight]  string
     *  |    +----[itemDescription]  string
     *  |
     *  +----[roomExits]  // a list of exits & where they go (Map<String,String>)
     *  |                    e.g. ["north":"hall", "east":"cave"]
     **********************************************************************************/
    public void loadFromJSON() throws IOException {

        System.out.println( "Loading model data from JSON..." );
        ObjectMapper mapper = new ObjectMapper();

        try {

            GameModel model = mapper.readValue(
                    new File( "src/resources/scratch.json" ),
                    GameModel.class
            );
            printAllRoomInfo( model );

            rooms = model.getRooms();

        } catch ( IOException e ) {
            System.err.println( "Failed to load from JSON: " + e.getMessage() );
            e.printStackTrace();
            System.exit( 1 );
        }
    }

    public void testPrint() {
        // default = \u001B[0m
        // red     = \u001B[31m
        // Green   = \u001B[32m
        // Yellow  = \u001B[33m
        // Blue    = \u001B[34m
        // Magenta = \u001B[35m
        // Cyan    = \u001B[36m
        // White   = \u001B[37m

       // System.out.println( "\u001B[34m" + "+10% attack speed" + "\u001B[0m");
       // System.out.println( "\u001B[32m" + "+2% life steal" + "\u001B[0m");
       // System.out.println( "\u001B[35m" + "+2 ranged damage" + "\u001B[0m");

    }


    public void printAllRoomInfo( GameModel model ) {
        System.out.println( "-".repeat( 50 ) );
        System.out.println( "\u001B[31m" + "All room info:" + "\u001B[0m" );
        for ( Room room : model.getRooms() ) {
            System.out.println( "-".repeat( 50 ) );
            System.out.println( "ROOM: " + room.getRoomName() );
            System.out.println( room.printRoomInfo() );
        }
    }

    @JsonIgnore
    public boolean isGameOver() {
        // gameOver is set by puzzle failure paths, such as falling or losing to the goblin.
        return victory || quitRequested || gameOver;
    }

    public void setQuitRequested( boolean quit ) {
        quitRequested = quit;
    }

    // get room object from string name
    public Room getRoom( String roomName ) {
        for ( Room room : rooms ) {
            if( room.getRoomName().equals( roomName ) ) {
                return room;
            }
        }
        return null;
    }


    public void setRooms( List<Room> rooms ) {
        this.rooms = rooms;
    }

    // Puzzles can end the game without going through the quit command.
    private boolean gameOver = false;

    // Central observer manager used by commands to notify all active puzzles.
    private final PuzzleManager puzzleManager = new PuzzleManager();

    public PuzzleManager getPuzzleManager() {
        return puzzleManager;
    }

    public void setGameOver(boolean gameOver) {
        this.gameOver = gameOver;
    }


}
