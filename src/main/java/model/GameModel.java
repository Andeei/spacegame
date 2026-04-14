package model;

import com.fasterxml.jackson.annotation.JsonProperty;
import view.GameView;

import java.io.File;
import java.util.List;
import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;


public class GameModel {
    private GameView view;

    private boolean quitRequested = false;
    private final boolean victory = false;

    @JsonProperty( "rooms" )
    private List<Room> rooms;     //<- basically the whole game

    public final List<Room> getRooms() {
        return rooms;
    }

    // default constructor i think the json needs this or something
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
                    new File( "src/main/java/resources/scratch.json" ),
                    GameModel.class
            );
            printAllRoomInfo( model );

            rooms = model.getRooms();

        } catch ( IOException e ) {
            System.err.println( "Failed to load from JSON: " + e.getMessage() );
            e.printStackTrace();
        }
    }


    public void printAllRoomInfo( GameModel model ) {
        System.out.println( "-".repeat( 50 ) );
        System.out.println( "All room info:" );
        for ( Room room : model.getRooms() ) {
            System.out.println( "-".repeat( 50 ) );
            System.out.println( "ROOM: " + room.getRoomName() );
            System.out.println( room.printRoomInfo() );

            // prints item colors
            for (Item item : room.getRoomItems()) {
                System.out.println(" " + view.colorItem(item.getItemName()));
            }
        }
    }


    public boolean isGameOver() {
        return victory || quitRequested;
    }

    public void setQuitRequested( boolean quit ) {
        quitRequested = quit;
    }

    // this is kind of cursed. maybe there is a better way but idk.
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


}
