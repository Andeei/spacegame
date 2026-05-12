package model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import model.entities.EntityFactory;
import model.entities.EntityUtility;
import model.entities.enemy.Enemy;
import model.entities.enemy.RandEnemy;
import model.entities.weapon.decorator.CombustibleDecorator;
import model.entities.weapon.decorator.DecoratorFactory;
import model.entities.weapon.decorator.DecoratorUtility;
import model.entities.weapon.decorator.RuinedDecorator;
import model.items.Item;
import model.items.Weapon;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

public class Room implements Serializable {
    @JsonProperty("roomName")
    private String roomName;
    @JsonProperty("roomTheme")
    private RoomTheme roomTheme;
    @JsonProperty("viewedCutScene")
    private boolean viewedCutScene;
    @JsonProperty("roomCutScene")
    private List<String> cutSceneLines = new ArrayList<>();
    @JsonProperty("roomDescription")
    private String roomDescription;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private int weaponChance;
    @JsonProperty("roomItems")
    private List<Item> roomItems = new ArrayList<>();
    @JsonProperty("roomExits")
    private Map<String, Exit> roomExits = new HashMap<>();
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private int enemyChance;
    @JsonProperty("roomEnemies")
    private List<Enemy> roomEnemies = new ArrayList<>();
    @JsonProperty("terminalRecipes")
    private List<TerminalRecipe> terminalRecipes = new ArrayList<>();
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private boolean hasBoss;

    /**************************************************
     *  [Room]
     *  |----[roomName] string
     *  |----[roomTheme] RoomTheme
     *  |----[viewedCutScene] boolean
     *  |----[roomCutScene] List<String>
     *  |----[roomDescription] string
     *  |----[terminalRecipes] List<Item>
     *  |----[weaponChance] int
     *  |----[roomItems] List<Item>
     *  |----[enemyChance] int
     *  |----[roomEnemies] List<Enemy>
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

    public void setRoomName(String roomName) {
        this.roomName = roomName;
        assignRoomIdToEnemies();
    }

    public RoomTheme getRoomTheme() {
        return roomTheme;
    }

    public void setRoomTheme(RoomTheme roomTheme) {
        this.roomTheme = roomTheme;
    }

    public boolean getViewedCutScene() {
        return viewedCutScene;
    }

    public void setViewedCutScene(boolean viewedCutScene) {
        this.viewedCutScene = viewedCutScene;
    }

    public String getRoomDescription() {
        return roomDescription;
    }

    public void setRoomDescription(String roomDescription) {
        this.roomDescription = roomDescription;
    }

    public List<Item> getRoomItems() {
        return roomItems;
    }

    public int getWeaponChance() {
        return weaponChance;
    }

    public void setRoomItems(List<Item> roomItems) {
        this.roomItems = roomItems;
    }

    public Map<String, Exit> getRoomExits() {
        return roomExits;
    }

    public List<Enemy> getRoomEnemies() {
        return roomEnemies;
    }

    public int getEnemyChance() {
        return enemyChance;
    }

    public List<TerminalRecipe> getTerminalRecipes() {
        return terminalRecipes;
    }

    private int minEnemies;
    private int maxEnemies;

    public int getMinEnemies(){return minEnemies;}
    public int getMaxEnemies(){return maxEnemies;}

    public void setRoomEnemies(List<Enemy> roomEnemies){
        this.roomEnemies = roomEnemies;
        assignRoomIdToEnemies();
    }

    public boolean hasBoss() {
        return hasBoss;
    }

    public void setHasBoss(boolean hasBoss) {
        this.hasBoss = hasBoss;
    }

    public void initializeRandEnemies() {
        // only load in random enemies if they haven't been yet
        if (roomEnemies == null || roomEnemies.isEmpty()) {
            EntityFactory factory = EntityUtility.createFactory(this.roomTheme);

            if (hasBoss) {
                Enemy boss = factory.createBoss();
                if (boss != null) {
                    roomEnemies.add(boss);
                    assignRoomIdToEnemies();
                    return;
                }
            }

            int roll = (int) ((Math.random() * 100) + 1);
            if (enemyChance >= roll) {
                // Currently, the scaling is a bit off, but we can get random Enemies numbers.
                // Scaling is done withing the JSON. - Andrew
                int min = this.getMinEnemies();
                int max = this.getMaxEnemies();
                int enemyCount =  (int)(Math.random() * ((max - min + 1)) + min);
                for (int i = 0; i < enemyCount; i++){
                    roomEnemies.add(factory.createEnemy());
                }
                assignRoomIdToEnemies();
            }
        }
    }

    public boolean removeEnemy(RandEnemy enemy) {
        return roomEnemies != null && roomEnemies.remove(enemy);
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
        return ("\nroomName=" + roomName +
                "\nroomDescription=" + roomDescription +
                "\nroomItems=" + roomItems +
                "\nroomEnemies=" + roomEnemies +
                "\n" + "-".repeat(50) +
                "\nroomExits=" + roomExits) +
                "\n" + "-".repeat(50);
    }

    public String printEnemyDescriptions() {
        if (roomEnemies == null || roomEnemies.isEmpty()) {
            return "No enemies in this room.";
        }
        String out = "";
        for (Enemy enemy : roomEnemies) {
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



    public Item getItem(String itemName) {
        for (Item item : roomItems) {
            if (item.getName().equals(itemName)) {
                return item;
            } else {
                return null;
            }
        }
        return null;
    }


    public String printItemDescriptions() {
        String out = "";
        for (Item item : roomItems) {
            out += item.getDescription() + "\n";
        }
        return out;
    }


    public boolean hasItem(String itemName) {
        for (Item item : roomItems) {
            return item.getName().equals(itemName);
        }
        return false;
    }

    public void initializeRandWeapons() {
        int roll = (int) ((Math.random() * 100) + 1);
        if (weaponChance >= roll) {
            EntityFactory factory = EntityUtility.createFactory(this.roomTheme);
            // just adds one this can be changed to be based on another factor
            Weapon weapon = factory.createWeapon();
            weapon = decorateWeapon(weapon);
            roomItems.add(weapon);
        }
    }

    private Weapon decorateWeapon(Weapon weapon){
        int roll = (int) ((Math.random() * 100) + 1);
        // 50% chance to add an elemental decorator
        if (50 >= roll){
            DecoratorFactory factory = DecoratorUtility.createFactory("Elemental", this.roomTheme);
            weapon = factory.createDecorator(weapon);
        }
        // 50% chance to add a quality decorator
        roll = (int) ((Math.random() * 100) + 1);
        if (50 >= roll) {
            DecoratorFactory factory = DecoratorUtility.createFactory("Quality", this.roomTheme);
            weapon = factory.createDecorator(weapon);
        }
        return weapon;
    }

    @JsonIgnore
    public String getNextCutSceneLine() {
        if (cutSceneLines.isEmpty()) return "";
        return cutSceneLines.removeFirst();
    }


}
