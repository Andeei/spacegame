package model.entities.enemy;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import model.entities.enemy.Enemy;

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

// i was just following our uml but this doesnt actually do anything special other than
// letting us mark certain enemies as being random

// to implement a new RandEnemy, just call all the Enemy setters in the
// concrete enemy's constructor
public abstract class RandEnemy extends Enemy implements Serializable {
}
