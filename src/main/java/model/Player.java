package model;
/*

 */
import enemy.EnemyObserver;

import java.util.ArrayList;
import java.util.List;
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
    private final List<EnemyObserver> enemyObservers = new ArrayList<>();

    public Player( GameModel model ) {
        this.model = model;
    }

    public void addEnemyObserver(EnemyObserver observer) {
        enemyObservers.add(observer);
    }

    public Room getCurrentRoom() {
        return currentRoom;
    }

    public void setCurrentRoom( String r ) {

        this.currentRoom = model.getRoom( r );
        if( currentRoom != null ) {
            System.out.println( "Set room to: " + r );
            // notify enemies that player moved
            for (EnemyObserver observer : enemyObservers) {
                observer.onPlayerMoved(r);
            }
        } else {
            System.out.println( "Error setting room to: " + r );
            System.out.println( "You are in purgatory forever. gg." );

        }
    }

    public Set<Item> getInventory() {
        return inventory;
    }


    // put item in inventory, remove item from room
    public boolean takeItem( String item ) {
        for ( Item jeff : currentRoom.getRoomItems() ) {
            if( jeff.getItemName().equals( item ) ) {
                // room has item
                inventory.add( jeff );
                // remove from room
                currentRoom.getRoomItems().remove( jeff );
                return true;
            }
        }
        return false;
    }

    public boolean hasItem( Item item ) {
        return inventory.contains( item );
    }

}