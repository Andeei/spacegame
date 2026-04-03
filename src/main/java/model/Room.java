package model;

import com.fasterxml.jackson.annotation.JsonProperty;
import model.items.Item;

import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

public class Room {
    @JsonProperty( "roomName" )
    private String roomName;
    @JsonProperty( "roomDescription" )
    private String roomDescription;
    @JsonProperty( "roomItems" )
    private List<Item> roomItems = new ArrayList<>();
    @JsonProperty( "roomExits" )
    private Map<String, Exit> roomExits = new HashMap<>();

    /**************************************************
     *  [Room]
     *  |----[roomName] string
     *  |----[roomDescription] string
     *  |----[roomItems] List<Item>
     *  |----[roomExits] Map<String,Exit> (
     *       |----[target] string (room name)
     *       |----[
     *       |----[
     */
    public Room() {
        this.roomName = roomName;
        this.roomDescription = roomDescription;
        this.roomItems = roomItems;
        this.roomExits = roomExits;
    }

    public String getRoomName() {
        return roomName;
    }

    public void setRoomName( String roomName ) {
        this.roomName = roomName;
    }

    public String getRoomDescription() {
        return roomDescription;
    }

    public void setRoomDescription( String roomDescription ) {
        this.roomDescription = roomDescription;
    }

    public List<Item> getRoomItems() {
        return roomItems;
    }

    public void setRoomItems( List<Item> roomItems ) {
        this.roomItems = roomItems;
    }

    public Map<String, Exit> getRoomExits() {
        return roomExits;
    }

    public String printRoomInfo() {
        return ( "\nroomName=" + roomName +
                "\nroomDescription=" + roomDescription +
                "\nroomItems=" + roomItems +
                "\n" + "-".repeat( 50 ) +
                "\nroomExits=" + roomExits ) +
                "\n" + "-".repeat( 50 );
    }






    public Item getItem( String itemName ) {
        for ( Item item : roomItems ) {
            if( item.getName().equals( itemName ) ) {
                return item;
            } else {
                return null;
            }
        }
        return null;
    }


    public String printItemDescriptions() {
        String out = "";
        for ( Item item : roomItems ) {
            out += item.getDescription() + "\n";
        }
        return out;
    }


    public boolean hasItem( String itemName ) {
        for ( Item item : roomItems ) {
            return item.getName().equals( itemName );
        }
        return false;
    }




}
