package model;
/*

 */


import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import model.items.Item;

import java.io.*;
import java.util.HashSet;
import java.util.Set;

@JsonIgnoreProperties({"gameOver"})
/**
 *
 * @author Andrew Nguyen
 */
public class Player extends GameModel implements Serializable {
    private transient GameModel model;
    private Room currentRoom;
    private final Set<Item> inventory = new HashSet<>();
    private final String saveFilePath = "src/main/java/resources/saves/";

    public Player( GameModel model ) {
        this.model = model;
    }

    // default constructor for deserialization
    public Player(){}

    /** Only use for deserialized player objects
     */
    public void setModel(GameModel model){
        this.model = model;
    }

    public Room getCurrentRoom() {
        return currentRoom;
    }

    //setter to try to help out json deserializer
    public void setCurrentRoom(Room currentRoom) {
        this.currentRoom = currentRoom;
    }

    @JsonIgnore
    public void setCurrentRoom( String r ) {

        this.currentRoom = model.getRoom( r );
        if( currentRoom != null ) {

            System.out.println( "Set room to: " + r );
        } else {
            System.out.println( "Error setting room to: " + r );
            System.out.println( "You are in purgatory forever. gg." );

        }
    }

    public Set<Item> getInventory() {
        return inventory;
    }


    // put item in inventory, remove item from room
    public boolean takeItem( String itemInput ) {
        for ( Item item : currentRoom.getRoomItems() ) {
            if( item.getName().equals( itemInput ) ) {
                // room has item
                inventory.add( item );
                // remove from room
                currentRoom.getRoomItems().remove( item );
                return true;
            }
        }
        return false;
    }

    // used to undo takeItem and to remove item from inventory when used
    public boolean removeItem(String item) {
        Item itemToRemove = this.stringToItem(item);
        if (this.hasItem(itemToRemove)) {
            inventory.remove(itemToRemove);
            currentRoom.getRoomItems().add(itemToRemove);
            return true;
        } else {
            return false;
        }
    }

    public boolean hasItem( Item item ) {
        return inventory.contains( item );
    }

    // get item from inventory based on string input
    public Item stringToItem(String itemInput){
        for (Item item : inventory){
            if( item.getName().equals(itemInput) ) {
                return item;
            }
        }
        return null;
    }

    // input: a direction, output: room that is that direction from the player's room
    public Room getRoomTo(String direction) {
        return model.getRoom( currentRoom.getRoomExits().get(direction).getTarget() );
    }

    // same as getRoomTo but returns string instead of room
    public String getRoomNameTo(String direction) {
        return currentRoom.getRoomExits().get(direction).getTarget();
    }


    public String serializeState(){
        //TODO fix filename thing
        String filename = this.saveFilePath + "save.ser";

        try {
           /* FileOutputStream file = new FileOutputStream(filename);
            ObjectOutputStream out = new ObjectOutputStream(file);
            out.writeObject(this);
            out.close();
            file.close();*/

            ObjectMapper mapper = new ObjectMapper();
            // Optional: enable pretty printing for human-readable JSON
            mapper.enable(SerializationFeature.INDENT_OUTPUT);

            // Write the object as JSON to the specified file path
            mapper.writeValue(new File(this.saveFilePath + "save.json"), this);
            return "Game saved.";
        } catch (IOException ex){
            return "Error saving game.";
        }
    }

    public Player deserializeState() throws IOException {
        //TODO fix filename thing
        Player savedPlayer = null;
       /* String filename = this.saveFilePath + "save.ser";

        try {
            FileInputStream file = new FileInputStream(filename);
            ObjectInputStream in = new ObjectInputStream(file);
            savedPlayer = (Player) in.readObject();
            in.close();
            file.close();
        } catch (IOException | ClassNotFoundException ex){
            System.out.println("Error loading game.");
        }*/
        ObjectMapper obj = new ObjectMapper();
        File file = new File(this.saveFilePath+"save.json");
        savedPlayer = obj.readValue(file, Player.class);
        savedPlayer.getCurrentRoom().getRoomDescription();
        return savedPlayer;
    }


}