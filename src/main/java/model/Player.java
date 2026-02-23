package model;
/*

 */


import model.items.Item;

import java.util.HashSet;
import java.util.Set;

/**
 *
 * @author Andrew Nguyen
 */
public class Player extends GameModel {
    private final GameModel model;
    private Room currentRoom;
    private final Set<Item> inventory = new HashSet<>();

    public Player( GameModel model ) {
        this.model = model;
    }

    public Room getCurrentRoom() {
        return currentRoom;
    }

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




}