package model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;

public class Enemy implements Serializable  {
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

    public Enemy() {}

    public Enemy(String name, String description, int health, int attack, int defense){
        this.name = name;
        this.description = description;
        this.health = health;
        this.attack = attack;
        this.defense = defense;
    }

    public String getName(){
        return name;
    }

    public String getDescription() {
        return description;
    }

    public int getHealth(){
        return health;
    }

    public int getAttack(){
        return attack;
    }

    public int getDefense(){
        return defense;
    }

    public boolean isAlive() {
        return health > 0;
    }

    public int getDropCount() {return dropCount;}

    // TODO:Defense and elemental damage needs to be implemented.
    public int takeDamage(int amount){
        int dealt = Math.max(0, amount);
        this.health = Math.max(0, this.health - dealt);
        return dealt;
    }

}
