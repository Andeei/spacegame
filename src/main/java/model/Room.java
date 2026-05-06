package model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import model.enemy.Enemy;
import model.items.Item;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

public class Room implements Serializable {
    @JsonProperty( "roomName" )
    private String roomName;
    @JsonProperty("viewedCutScene")
    private boolean viewedCutScene;
    @JsonProperty("roomCutScene")
    private List<String> cutSceneLines = new ArrayList<>();
    @JsonProperty( "roomDescription" )
    private String roomDescription;
    @JsonProperty( "roomItems" )
    private List<Item> roomItems = new ArrayList<>();
    @JsonProperty( "roomExits" )
    private Map<String, Exit> roomExits = new HashMap<>();
    @JsonProperty("roomEnemies")
    private List<Enemy> roomEnemies = new ArrayList<>();
    @JsonProperty("terminalRecipes")
    private List<TerminalRecipe> terminalRecipes = new ArrayList<>();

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
    }

    public String getRoomName() {
        return roomName;
    }

    public void setRoomName( String roomName ) {
        this.roomName = roomName;
        assignRoomIdToEnemies();
    }

    public boolean getViewedCutScene() {return  viewedCutScene;}

    public void setViewedCutScene( boolean viewedCutScene ) { this.viewedCutScene = viewedCutScene;}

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

    public List<Enemy> getRoomEnemies(){
        return roomEnemies;
    }

    public List<TerminalRecipe> getTerminalRecipes(){return terminalRecipes;}

    public void setRoomEnemies(List<Enemy> roomEnemies){
        this.roomEnemies = roomEnemies;
        assignRoomIdToEnemies();
    }

    public boolean removeEnemy(Enemy enemy) {
        return roomEnemies != null && roomEnemies.remove(enemy);
    }

    public void notifyEnemiesPlayerMoved() {
        if (roomEnemies == null) return;
        for (Enemy enemy : roomEnemies) {
            enemy.onPlayerMoved(roomName);
        }
    }

    private void assignRoomIdToEnemies() {
        if (roomName == null || roomEnemies == null) return;
        for (Enemy enemy : roomEnemies) {
            if (enemy.getRoomId() == null) {
                enemy.setRoomId(roomName);
            }
        }
    }
    @JsonIgnore
    public boolean hasTerminal() {
        return terminalRecipes != null && !terminalRecipes.isEmpty();
    }


    public String printRoomInfo() {
        return ( "\nroomName=" + roomName +
                "\nroomDescription=" + roomDescription +
                "\nroomItems=" + roomItems +
                "\nroomEnemies=" + roomEnemies +
                "\n" + "-".repeat( 50 ) +
                "\nroomExits=" + roomExits ) +
                "\n" + "-".repeat( 50 );
    }

    public String printEnemyDescriptions() {
        if (roomEnemies == null || roomEnemies.isEmpty()){
            return "No enemies in this room.";
        }
        String out = "";
        for(Enemy enemy : roomEnemies){
            out += enemy.getDescription() + "\n";
        }
        return out;
    }
    @JsonIgnore
    public boolean hasAliveEnemies() {
        if (roomEnemies == null) return false;
        for (Enemy enemy : roomEnemies) {
            if (enemy.isAlive()) return true;
        }
        return false;
    }
    @JsonIgnore
    public Enemy getFirstAliveEnemy() {
        if (roomEnemies == null) return null;
        for (Enemy enemy : roomEnemies) {
            if (enemy.isAlive()) return enemy;
        }
        return null;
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

    @JsonIgnore
    public String getNextCutSceneLine(){
        if(cutSceneLines.isEmpty()) return "";
        return cutSceneLines.removeFirst();
    }


}
