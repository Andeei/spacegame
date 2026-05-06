package model.entities.weapon;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import model.items.Weapon;

import java.io.Serializable;

// since abstract classes don't have a default constructor, you have to do this
// in order for jackson to know how to deserialize the objects according to subtype
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "type"
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = OutskirtsWeapon.class, name = "outskirts"),
        @JsonSubTypes.Type(value = ColonyWeapon.class, name = "colony"),
        @JsonSubTypes.Type(value = MilitaryWeapon.class, name = "military")
})

// i was just following our uml but this doesnt actually do anything special other than
// letting us mark certain weapons as being random

// to implement a new RandWeapon, just call all the Weapon setters in the
// concrete weapon's constructor
public abstract class RandWeapon extends Weapon implements Serializable {



}


