package model.entities.enemy;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import model.items.Item;

import java.io.Serializable;
import java.util.List;

public class Enemy implements EnemyObserver, Serializable {
    @JsonProperty("name")
    private String name;

    @JsonProperty("description")
    private String description;

    @JsonProperty("health")
    private int health;

    @JsonProperty("attack")
    private int attack;

    @JsonProperty("defense")
    private int defense;

    @JsonProperty("dropCount")
    private int dropCount;

    @JsonProperty("roomId")
    private String roomId;

    @JsonIgnore
    private int xpValue;

    @JsonIgnore
    private int attackValue;

    // Key and item drops (This drop is separate from the drops (count) in the room)
    @JsonProperty("drops")
    private List<Item> Drops;


    public Enemy() {
    }

    public Enemy(String name, String description, int health, int attack, int defense, int xpvalue) {
        this.name = name;
        this.description = description;
        this.health = health;
        this.attack = attack;
        this.defense = defense;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public void setAttack(int attack) {
        this.attack = attack;
    }

    public void setDefense(int defense) {
        this.defense = defense;
    }

    public void setDropCount(int dropCount) {
        this.dropCount = dropCount;
    }

    public void setRoomId(String roomId) {
        this.roomId = roomId;
    }

    public String getName() {
        return name;
    }

    @Override
    public String getDescription() {
        return strategy.getDescription(description, name);
    }

    public int getHealth() {
        return health;
    }

    @Override
    public int getAttack() {
        return strategy.getAttackDamage(attack);
    }

    public int getDefense() {
        return defense;
    }

    public boolean isAlive() {
        return health > 0;
    }

    public int getDropCount() {
        return dropCount;
    }

    public String getRoomId() {
        return roomId;
    }

    @Override
    public void onPlayerMoved(String newRoomId) {
        if (isAlive() && roomId != null && roomId.equals(newRoomId)) {
            System.out.println("\n" + name + " notices you.");
        }
    }

    // TODO:Defense and elemental damage needs to be implemented.
    public int takeDamage(int amount) {
        int dealt = Math.max(0, amount);
        this.health = Math.max(0, this.health - dealt);
        return dealt;
    }

    // remove(object) uses .equals to find the correct object to remove
    // overriden version ensures the enemy with no health was removed
    // and not some other enemy
    @Override
    public boolean equals(Object o) {
        if (this.getHealth() <= 0) return true;
        return false;
    }

    public int getXPVALUE() {
        return xpValue;
    }

    public int getAttackValue() {
        return attackValue;
    }


    // Enables Enemy Strategy switch. Context is in exploringState.
    private EnemyAttackStrategy strategy = new NormalAttackStrategy();

    public void setStrategy(EnemyAttackStrategy strategy) {
        this.strategy = strategy;
    }

    // Key and item drops (This drop is separate from the drops in the room)
    public List<Item> getIDrops() {
        return Drops;
    }
    public void setIDrops(List<Item> drops) {
        this.Drops = drops;
    }

}
