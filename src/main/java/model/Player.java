package model;
/*

 */


import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.DeserializationFeature;
import commands.Command;
import model.achievements.Achievement;
import model.entities.enemy.Enemy;
import model.items.Item;
import model.items.Weapon;
import model.items.Armor;
import model.playerstate.*;
import view.GameView;
import view.SoundEffect;

import java.io.*;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.util.logging.Level;


@JsonIgnoreProperties(value = {"gameOver", "rooms", "view", "model", "state"}, ignoreUnknown = true)
/**
 *
 * @author Andrew Nguyen
 */
public class Player extends GameModel implements Serializable {

    private PlayerState state;

    private PlayerStats stats = new PlayerStats();

    // Band-aid fix, oracle suggest we refactor Player class to be decoupled with GameModel.
    @JsonIgnore
    private GameModel model;

    @JsonIgnore
    private Room currentRoom;

    @JsonProperty("currentRoomName")
    private String currentRoomName;

    @JsonProperty("health")
    private int health = stats.getMaxHP();

    @JsonProperty("baseAttack")
    private int baseAttack = 1;

    @JsonProperty("baseDefense")
    private int baseDefense = 0;

    @JsonProperty("XP")
    private int XP = 0;

    @JsonProperty("playerActivity")
    private PlayerActivity data;

    @JsonProperty("achievementSystem")
    private AchievementSystem achievementSystem;

    @JsonIgnore
    private int level;

    private Weapon equippedWeapon;

    private Armor equippedHelmet;

    private Armor equippedSuit;

    public int getHealth() {
        return health;
    }

    public void setHealth(int health){
        this.health = health;
    }

    public int getBaseAttack() {
        return baseAttack;
    }

    public void setBaseAttack(int baseAttack){
        this.baseAttack = baseAttack;
    }

    public int getAttackPower() {
        int weaponDamage = 0;
        // If player has equipped weapon.
        if(equippedWeapon != null) {
            weaponDamage = equippedWeapon.getBaseDamage() + equippedWeapon.getBonusDamage();
        }
        return baseAttack + weaponDamage;
    }

    public int getDefensePower() {
        int armorBonus = 0;

        if(equippedHelmet != null) {
            armorBonus += equippedHelmet.getDefenseBonus();
        }
        if(equippedSuit != null) {
            armorBonus += equippedSuit.getDefenseBonus();
        }
        return baseDefense + armorBonus;
    }
    @JsonIgnore
    public boolean isAlive() {
        return health > 0;
    }

    public int takeDamage(int amount) {
        Random rand = new Random(System.currentTimeMillis());
        if ( rand.nextInt(0,100) < this.getPlayerStats().getDodge()) {
            amount = 0;
            this.getModel().getView().printMessage("Dodged!");
        }
        int totalArmor = 0;
        if (equippedHelmet != null) totalArmor += equippedHelmet.getDefenseBonus();
        if (equippedSuit != null) totalArmor += equippedSuit.getDefenseBonus();
        int dealt = applyArmor(amount,totalArmor);

        this.health = Math.max(0, health - dealt);
        return dealt;
    }

    // Armor functionality
    public int getBaseDefense() {
        return baseDefense;
    }

    public void setBaseDefense(int baseDefense) {
        this.baseDefense = baseDefense;
    }

    public Weapon getEquippedWeapon() {
        return equippedWeapon;
    }

    public void setEquippedWeapon(Weapon equippedWeapon){
        this.equippedWeapon = equippedWeapon;
    }

    public Armor getEquippedHelmet() {
        return equippedHelmet;
    }

    public void setEquippedHelmet(Armor equippedHelmet){
        this.equippedHelmet = equippedHelmet;
    }

    public Armor getEquippedSuit() {return equippedSuit;}

    public void setEquippedSuit(Armor equippedSuit){this.equippedSuit = equippedSuit;}

    public PlayerActivity getData() { return data; };

    public void setData(PlayerActivity data) { this.data = data; }

    private final Set<Item> inventory = new HashSet<>();
    private final String saveFilePath = "src/main/java/resources/saves/";


    // Counts total number of plastasteel items in inventory.
    public int countPlastasteel() {
        int count = 0;
        for (Item item : inventory) {
            if (item.getName().equalsIgnoreCase("plastasteel")) {
                count++;
            }
        }
        return count;
    }

    // Removes plastasteel items from inventory. When using Terminals.
    public void consumePlastasteel(int amount) {
        int consumed = 0;
        Iterator<Item> it = inventory.iterator();
        while (it.hasNext() && consumed < amount){
            Item item = it.next();
            if (item.getName().equalsIgnoreCase("plastasteel")) {
                it.remove();
                consumed++;
            }
        }
    }

    public Player( GameModel model) {
        stats.setMaxHP(15);
        stats.setHealthRegen(1);
        this.model = model;
        this.state = new ExploringState();
        this.stats = new PlayerStats();
        this.data = new  PlayerActivity();
        this.achievementSystem = new AchievementSystem(1);
    }


    // default constructor for deserialization
    public Player(){}

    /** Only use for deserialized player objects
     */
    public void setModel(GameModel model){
        this.model = model;
    }

    @JsonIgnore
    public GameModel getModel(){ return this.model; }
    public void setState(PlayerState state) {
        this.state = state;
    }

    public PlayerState getState(){
        return this.state;
    }

    public Room getCurrentRoom() {
        return currentRoom;
    }

    public String getCurrentRoomName() {
        if (currentRoomName != null) return currentRoomName;
        return (currentRoom == null) ? null : currentRoom.getRoomName();
    }

    //setter to try to help out json deserializer
    public void setCurrentRoomName(String currentRoomName) {
        this.currentRoomName = currentRoomName;
    }

    @JsonIgnore
    public void setCurrentRoom( String r ) {

        this.currentRoom = model.getRoom( r );
        this.currentRoomName = r;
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

    // Added Equipped items display.
    public String getInventoryDisplay() {
        StringBuilder out = new StringBuilder();

        out.append("Inventory:\n");
        if (inventory.isEmpty()) {
            out.append(" - nothing\n");
        } else {
            for (Item item : inventory) {
                out.append(" - ").append(item.getName()).append("\n");
            }
        }

        out.append("\nEquipped:\n");
        out.append(" - Weapon: ")
                .append(equippedWeapon == null ? "none" : equippedWeapon.getName())
                .append("\n");
        out.append(" - Helmet: ")
                .append(equippedHelmet == null ? "none" : equippedHelmet.getName())
                .append("\n");
        out.append(" - Suit: ")
                .append(equippedSuit == null ? "none" : equippedSuit.getName())
                .append("\n");

        return out.toString();
    }


    // put item in inventory, remove item from room
    public boolean takeItem( String itemInput ) {
        return takeItems(itemInput) > 0;
    }

    public int takeItems( String itemInput ) {
        if (currentRoom == null || itemInput == null) {
            return 0;
        }

        int takenCount = 0;
        Iterator<Item> roomItems = currentRoom.getRoomItems().iterator();
        while (roomItems.hasNext()) {
            Item item = roomItems.next();
            if( item.getName().equalsIgnoreCase( itemInput.trim() ) ) {
                inventory.add( item );
                roomItems.remove();
                takenCount++;
            }
        }
        return takenCount;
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
    // Increase player's health by a certain amount.
    public void heal(int amount){
        this.health += amount;
        if(this.health > this.getPlayerStats().getMaxHP()) {
            this.health = this.getPlayerStats().getMaxHP();
        }
        this.getModel().getView().printMessage("You are healed for " + amount + " health.");
    }

    // input: a direction, output: room that is that direction from the player's room
    public Room getRoomTo(String direction) {
        return model.getRoom( currentRoom.getRoomExits().get(direction).getTarget() );
    }

    // same as getRoomTo but returns string instead of room
    public String getRoomNameTo(String direction) {
        return currentRoom.getRoomExits().get(direction).getTarget();
    }

    // Description of everything in current room
    public String getCurrentDescription(){
        return this.getCurrentRoom().getRoomDescription() + "\n" + this.getCurrentRoom().printItemDescriptions()
                + "\n" + this.getCurrentRoom().printEnemyDescriptions();
    }

    public String serializeState(){
        //TODO fix filename thing
       // String filename = this.saveFilePath + "save.ser";
        try {
            this.currentRoomName = (currentRoom == null) ? this.currentRoomName : currentRoom.getRoomName();

            ObjectMapper mapper = new ObjectMapper();

            // Bandaid fix
            mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

            mapper.enable(SerializationFeature.INDENT_OUTPUT);

            GameState state = new GameState(this, this.model.getRooms());

            mapper.writeValue(new File(this.saveFilePath + "save.json"), state);
            return "Game saved.";
        } catch (IOException ex) {
            return "Error saving game.";
        }
    }

    public Player deserializeState(GameModel model) throws IOException {
        ObjectMapper obj = new ObjectMapper();

        // Bandaid fix
        obj.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

        File file = new File(this.saveFilePath + "save.json");

        GameState state = obj.readValue(file, GameState.class);

        // Re-attach the runtime model (rooms live here, not in the JSON)
        model.setRooms(state.getRooms());

        Player savedPlayer = state.getPlayer();
        savedPlayer.setModel(model);

        // Save fix.
        savedPlayer.setState(new ExploringState());


        // Re-hydrate currentRoom from the saved room name
        String roomName = savedPlayer.getCurrentRoomName();
        if (roomName == null || roomName.isBlank()) {
            roomName = "start";
        }
        savedPlayer.setCurrentRoom(roomName);

        // If the room name doesn't exist in the model, fail fast with a clear error
        if (savedPlayer.getCurrentRoom() == null) {
            throw new IOException("Save file refers to unknown room '" + roomName + "'. "
                    + "Check save.json currentRoomName and GameModel rooms.");
        }

        return savedPlayer;
    }


    public int getLevel() {
        return this.XP / 3;
    }


    public PlayerStats getPlayerStats() {
        return stats;
    }

    public void addXP(int xp) {
        this.XP += xp;
    }

    public void levelUp() {
        level++;
        this.model.getView().printMessage("You leveled up! " + (level-1) + " -> " + level);
        List<StatUpgradeOption> upgradeOptions = new LevelUpChoiceGenerator().generateChoice(this, stats);
        int i = 1;
        for(StatUpgradeOption option : upgradeOptions) {
            this.model.getView().printStatUpgradeOption(option, i);
            i++;
        }
        this.model.getView().printMessage("Your skills increase! Select 1, 2, or 3 to choose an upgrade.");

        Scanner scanner = new Scanner(System.in);
        boolean incorrectInput = true;
        while (incorrectInput) {
        String input = scanner.nextLine();

        if(input.equals("1")) {
            incorrectInput = false;
            this.getModel().getView().printMessage(upgradeOptions.get(0).name + "!");
            upgradeOptions.get(0).apply();
            new SoundEffect().playUpgradeSound();
        } else if(input.equals("2")) {
            incorrectInput = false;
            this.getModel().getView().printMessage(upgradeOptions.get(1).name + "!");
            upgradeOptions.get(1).apply();
            new SoundEffect().playUpgradeSound();
        } else if(input.equals("3")) {
            incorrectInput = false;
            this.getModel().getView().printMessage(upgradeOptions.get(2).name + "!");
            upgradeOptions.get(2).apply();
            new SoundEffect().playUpgradeSound();
        } else {
        }
        }

    }

    public int calculateDamage(Enemy enemy) {
        if (equippedWeapon != null) {
            // this will get a RANDOM number - only base weapon damage

            Random rand = new Random(System.currentTimeMillis());
            int baseDamage = this.equippedWeapon.getAttackDamage();
            //System.out.println("Base damage: " + baseDamage);

            // apply 5% miss chance
            if(rand.nextInt(0, 100) < 5) {
                baseDamage = 0;
                this.getModel().getView().printMessage("Miss!");
            }
            // apply bonus  damage (only ranged for now)
            baseDamage += this.getPlayerStats().getRangedDmg();
            // apply bonus % damage
            baseDamage = (int) baseDamage * ((this.getPlayerStats().getAttackSpeed() + 100)/100);
            // apply crit chance
            if(Math.random() * 100 < this.getPlayerStats().getCritPercent()) {
                baseDamage *= 2;
            }
            //System.out.println("Base damage: " + baseDamage);

            // apply enemy defences
            baseDamage = applyArmor(baseDamage, enemy.getDefense());

            //System.out.println("Base damage: " + baseDamage);
            return baseDamage;

        } else {
            return ((int) ((Math.random() * (2)) + 1));
        }
    }

    // return ms between player attacks
    public int calculateAttackSpeed() {
        if (equippedWeapon != null) {
            double weaponAttackSpeed = this.equippedWeapon.getAttackSpeed();
            return (int) ((double) 100 / (100 + this.getPlayerStats().getAttackSpeed()) * weaponAttackSpeed) * 1000;
        } else {
            return (2500);
        }
    }

    public int applyArmor(int damage, int armor) {
        if(armor > 75) armor = 75;
        return (int)(damage - (armor * 0.0666));
    }

    public boolean calculteDodge() {
        return ThreadLocalRandom.current().nextInt(0, 100) < this.getPlayerStats().getDodge();
    }

    // regen 1 health ever X ms
    public int calculteHealthRegenMs() {
       int hr = this.getPlayerStats().getHealthRegen();
       int ms = (int)(float)(5.0 / (1.0 + ((hr - 1) / 2.25))) * 1000;
       if (ms != 0) {
           return ms;
       }
       return 3000;
    }

    public void applyHealthRegen() {
        health++;
        if(health > this.getPlayerStats().getMaxHP()) health = this.getPlayerStats().getMaxHP();
    }

    public void printHealth() {
        this.getModel().getView().printMessage("Health: " + this.health);
    }


    public void updateKills(){
        this.data.kills++;
        notifyChanges();

    }

    public void updateSpent(int amt){
        this.data.currencySpent+=amt;
        notifyChanges();
    }

    public void notifyChanges(){
        this.achievementSystem.notify(this.data);
    }

    public void setAchievementSystem(AchievementSystem achievementSystem) { this.achievementSystem = achievementSystem; }

    public AchievementSystem getAchievementSystem() {
        return achievementSystem;
    }

}
