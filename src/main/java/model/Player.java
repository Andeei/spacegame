package model;
/*

 */


import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.DeserializationFeature;
import model.entities.enemy.Enemy;
import model.items.Item;
import model.items.Weapon;
import model.items.Armor;
import model.playerstate.*;
import view.SoundEffect;

import java.io.*;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;


@JsonIgnoreProperties(value = {"gameOver", "rooms", "view", "model", "state"}, ignoreUnknown = true)
/**
 *
 * @author Andrew Nguyen
 */
public class Player extends GameModel implements Serializable {
    //  private transient GameModel model;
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

    public void setHealth(int health) {
        this.health = health;
    }

    public int getBaseAttack() {
        return baseAttack;
    }

    public void setBaseAttack(int baseAttack) {
        this.baseAttack = baseAttack;
    }

    private boolean critLastAttack;
    private boolean missLastAttack;
    private boolean dodgedLastAttack;


    @JsonIgnore
    public boolean isAlive() {
        return health > 0;
    }



    public int takeDamage(int amount) {
        // PLAYER TAKES DAMAGE FROM ENEMY
        dodgedLastAttack = false;

        // calculate player chance to dodge attack
        if (calculateDodge()) {
            amount = 0;
            dodgedLastAttack = true;
        }

        int totalArmor = 0;
        if (getEquippedHelmet() != null) totalArmor += getEquippedHelmet().getDefenseBonus();
        if (getEquippedSuit() != null) totalArmor += getEquippedSuit().getDefenseBonus();
        totalArmor += getPlayerStats().getArmor();
        amount = applyArmor(amount, totalArmor);
        this.health = Math.max(0, health - amount);
        return amount;

    }


    // Armor functionality
    public int getBaseDefense() {
        return baseDefense;
    }

    public void setBaseDefense(int baseDefense) {
        this.baseDefense = baseDefense;
    }

    public Weapon getEquippedWeapon() {
        if (equippedWeapon == null )  {
            Weapon unarmed = new Weapon();
            unarmed.setName("unarmed");
            unarmed.setDescription("do you make a fist or become a fist?");
            unarmed.setBaseDamage(1);
            unarmed.setBonusDamage(0);
            unarmed.setAttackSpeed(2.5);
            unarmed.setSoundFile("hitHurt4.wav");
            return unarmed;
        } else {
            return equippedWeapon;
        }
    }

    public void setEquippedWeapon(Weapon equippedWeapon) {
        this.equippedWeapon = equippedWeapon;
    }

    public Armor getEquippedHelmet() {
        return equippedHelmet;
    }

    public void setEquippedHelmet(Armor equippedHelmet) {
        this.equippedHelmet = equippedHelmet;
    }

    public Armor getEquippedSuit() {
        return equippedSuit;
    }

    public void setEquippedSuit(Armor equippedSuit){
        this.equippedSuit = equippedSuit;
    }

    public void updateArmorFromEquipment() {
        // tried to use null object but .. yea
        int totalArmor = 0;
        if (this.equippedSuit != null) {
            totalArmor += this.equippedSuit.getDefenseBonus();
        }
        if (this.equippedHelmet != null) {
            totalArmor += this.equippedHelmet.getDefenseBonus();
        }
        totalArmor += stats.getArmor();
        getPlayerStats().setArmor(totalArmor);
    }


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
        while (it.hasNext() && consumed < amount) {
            Item item = it.next();
            if (item.getName().equalsIgnoreCase("plastasteel")) {
                it.remove();
                consumed++;
            }
        }
    }

    public Player(GameModel model) {
        stats.setMaxHP(15);
        stats.setHealthRegen(1);
        this.model = model;
        this.state = new ExploringState();
        this.stats = new PlayerStats();
        this.data = new  PlayerActivity();
        this.achievementSystem = new AchievementSystem(1);
    }


    // default constructor for deserialization
    public Player() {
    }

    /**
     * Only use for deserialized player objects
     */
    public void setModel(GameModel model) {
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
    public void setCurrentRoom(String r) {

        this.currentRoom = model.getRoom(r);
        this.currentRoomName = r;
        if (currentRoom != null) {

            // System.out.println("Set room to: " + r);
        } else {
            System.out.println("Error setting room to: " + r);
            System.out.println("You are in purgatory forever. gg.");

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
    public boolean takeItem(String itemInput) {
        return takeItems(itemInput) > 0;
    }

    public int takeItems(String itemInput) {
        if (currentRoom == null || itemInput == null) {
            return 0;
        }

        int takenCount = 0;
        Iterator<Item> roomItems = currentRoom.getRoomItems().iterator();
        while (roomItems.hasNext()) {
            Item item = roomItems.next();
            if (item.getName().equalsIgnoreCase(itemInput.trim())) {
                inventory.add(item);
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

    public boolean hasItem(Item item) {
        return inventory.contains(item);
    }

    // get item from inventory based on string input
    public Item stringToItem(String itemInput) {
        for (Item item : inventory) {
            if (item.getName().equals(itemInput)) {

                return item;
            }
        }
        return null;
    }

    // Increase player's health by a certain amount.
    public void heal(int amount) {
        this.health += amount;
        if (this.health > this.getPlayerStats().getMaxHP()) {
            this.health = this.getPlayerStats().getMaxHP();
        }
        this.getModel().getView().printMessage("You are healed for " + amount + " health.");
    }

    // input: a direction, output: room that is that direction from the player's room
    public Room getRoomTo(String direction) {
        return model.getRoom(currentRoom.getRoomExits().get(direction).getTarget());
    }

    // same as getRoomTo but returns string instead of room
    public String getRoomNameTo(String direction) {
        return currentRoom.getRoomExits().get(direction).getTarget();
    }

    // Description of everything in current room
    public String getCurrentDescription() {
        return this.getCurrentRoom().getRoomDescription() + "\n" + this.getCurrentRoom().printItemDescriptions()
                + "\n" + this.getCurrentRoom().printEnemyDescriptions();
    }

    public String serializeState() {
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
        return this.XP / 7;
    }


    public PlayerStats getPlayerStats() {
        return stats;
    }

    public void addXP(int xp) {
        this.XP += xp;
    }

    public void levelUp() {
        level++;
        this.model.getView().printMessage("You leveled up! " + (level - 1) + " -> " + level);
        List<StatUpgradeOption> upgradeOptions = new LevelUpChoiceGenerator().generateChoice(this, stats);

        boolean incorrectInput = true;
        while (incorrectInput) {
            int i = 1;
            for (StatUpgradeOption option : upgradeOptions) {
                this.model.getView().printStatUpgradeOption(option, i);
                i++;
            }
            this.model.getView().printMessage("Your skills increase! Select 1, 2, or 3 to choose an upgrade.");

            Scanner scanner = new Scanner(System.in);


            String input = scanner.nextLine();

            if (input.equals("1")) {
                incorrectInput = false;
                this.getModel().getView().printMessage(upgradeOptions.get(0).name + "!");
                upgradeOptions.get(0).apply();
                new SoundEffect().playUpgradeSound();
            } else if (input.equals("2")) {
                incorrectInput = false;
                this.getModel().getView().printMessage(upgradeOptions.get(1).name + "!");
                upgradeOptions.get(1).apply();
                new SoundEffect().playUpgradeSound();
            } else if (input.equals("3")) {
                incorrectInput = false;
                this.getModel().getView().printMessage(upgradeOptions.get(2).name + "!");
                upgradeOptions.get(2).apply();
                new SoundEffect().playUpgradeSound();
            }

        }

    }

    public int getAttackDamage() {

        // get the player's attack damage
        if (equippedWeapon != null) {
            // this will get a RANDOM number - only base weapon damage
            int baseDamage = this.equippedWeapon.getAttackDamage();
            //System.out.println("Base damage: " + baseDamage);

            // apply 5% miss chance
            if (ThreadLocalRandom.current().nextInt(0, 100) < 5) {
                baseDamage = 0;
                missLastAttack = true;
                //this.getModel().getView().printMessage("Miss!");
            }
            // apply bonus  damage (only ranged for now)
            baseDamage += this.getPlayerStats().getRangedDmg();
            // apply crit chance
            if (ThreadLocalRandom.current().nextInt(0,100) < this.getPlayerStats().getCritPercent() + 5) {
                baseDamage *= 2;
                critLastAttack = true;
            }
            // apply bonus % damage
            baseDamage = baseDamage * ((this.getPlayerStats().getAttackSpeed() + 100) / 100);

            //System.out.println("Base damage: " + baseDamage);
            return baseDamage;

        } else {
            int baseDamage = 1;
            //System.out.println("Base damage: " + baseDamage);

            // apply 5% miss chance
            if (ThreadLocalRandom.current().nextInt(0, 100) < 5) {
                baseDamage = 0;
                missLastAttack = true;
                //this.getModel().getView().printMessage("Miss!");
            }
            // apply bonus  damage (only ranged for now)
            baseDamage += this.getPlayerStats().getRangedDmg();
            // apply crit chance
            if (ThreadLocalRandom.current().nextInt(0,100) < this.getPlayerStats().getCritPercent() + 20) {
                baseDamage *= 2;
                critLastAttack = true;
            }
            // apply bonus % damage
            baseDamage = baseDamage * ((this.getPlayerStats().getAttackSpeed() + 100) / 100);

            //System.out.println("Base damage: " + baseDamage);
            return baseDamage;
        }
    }

    // return ms between player attacks
    public int calculateAttackSpeed() {
        if (equippedWeapon != null) {
            double weaponAttackSpeed = this.equippedWeapon.getAttackSpeed();
            return (int) ((double) 100 / (100 + this.getPlayerStats().getAttackSpeed()) * weaponAttackSpeed) * 1000;
        } else {
            return (int) ((double) 100 / (100 + this.getPlayerStats().getAttackSpeed()) * 2.5) * 1000;
        }
    }

    public int applyArmor(int damage, int armor) {
        float damageReductionMultiplier = (float) (armor * 0.0666); //the % of damage reduction
        if (damageReductionMultiplier > 0.70) damageReductionMultiplier = 0.70f; // max 70% dmg reduction
        return (int) (damage - (damage * damageReductionMultiplier));
    }

    public boolean calculateDodge() {
        return ThreadLocalRandom.current().nextInt(0, 100) < this.getPlayerStats().getDodge();
    }

    // regen 1 health ever X ms (hr -> interval formula from brotato)
    public int calculteHealthRegenMs() {
        int hr = this.getPlayerStats().getHealthRegen();
        int ms = (int) (float) (5.0 / (1.0 + ((hr - 1) / 2.25))) * 1600;
        if (ms != 0) {
            return ms;
        }
        return 8000;
    }

    public void applyHealthRegen() {
        health++;
        if (health > this.getPlayerStats().getMaxHP()) health = this.getPlayerStats().getMaxHP();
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


    public void playAttackSound() {
        new view.SoundEffect().playSound(this.getEquippedWeapon().getSoundFile());
    }

    public boolean wasDodgedLastAttack() {
        return dodgedLastAttack;
    }

    public boolean wasMissedLastAttack() {
        return missLastAttack;
    }

    public boolean wasCritLastAttack() {
        return critLastAttack;
    }



}
