package model.entities.enemy;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

import java.io.Serializable;

// since abstract classes don't have a default constructor, you have to do this
// in order for jackson to know how to deserialize the objects according to subtype
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "type"
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = OutskirtsEnemy.class, name = "outskirts"),
        @JsonSubTypes.Type(value = ColonyEnemy.class, name = "colony"),
        @JsonSubTypes.Type(value = MilitaryEnemy.class, name = "military")
})
public abstract class RandEnemy implements Serializable {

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

    public void setName(String name){ this.name = name; }

    public void setDescription(String description){ this.description = description; }

    public void setHealth(int health){ this.health = health; }

    public void setAttack(int attack) {this.attack = attack; }

    public void setDefense(int defense) {this.defense = defense; }

    public void setDropCount(int dropCount) {this.dropCount = dropCount; }

    public void setRoomId(String roomId) {
        this.roomId = roomId;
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

    public String getRoomId() {
        return roomId;
    }

    public int takeDamage(int amount){
        int dealt = Math.max(0, amount);
        this.health = Math.max(0, this.health - dealt);
        return dealt;
    }

    @Override
    public boolean equals(Object o){
        if (this.getHealth() <= 0) return true;
        return false;
    }


}
