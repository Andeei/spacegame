package model.items;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

import java.io.Serializable;

// type field goes in the json ( "type" : "weapon" )
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "type"
)


// weapon subclasses go here
@JsonSubTypes( {
        @JsonSubTypes.Type( value = Weapon.class, name = "weapon" ),
        @JsonSubTypes.Type( value = Consumable.class, name = "consumable" ),
        @JsonSubTypes.Type( value = MiscItem.class, name = "misc" ),
        @JsonSubTypes.Type( value = Key.class, name = "key" ),
        @JsonSubTypes.Type( value = Armor.class, name = "armor" )

} )


public abstract class Item implements Serializable {
    @JsonProperty( "name" )
    private String name;

    @JsonProperty( "weight" )
    private float weight;

    @JsonProperty( "description" )
    private String description;

    @JsonProperty( "heldDescription" )
    private String heldDescription;

    public Item() {
        this.name = name;
        this.weight = weight;
        this.description = description;
        this.heldDescription = heldDescription;
    }


    public String getName() {
        return name;
    }

    public void setName( String name ) {
        this.name = name;
    }

    public float getWeight() {
        return weight;
    }

    public void setWeight( float weight ) {
        this.weight = weight;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription( String description ) {
        this.description = description;
    }

    public String getHeldDescription() {
        return heldDescription;
    }

    public void setHeldDescription( String heldDescription ) {
        this.heldDescription = heldDescription;
    }

    @Override
    public String toString() {

        return "\n" + "-".repeat( 50 ) +
                "\nITEM: " + name +
                "\n\nname=" + name +
                "\nweight=" + weight +
                "\ndescription=" + description +
                "\nheldDescription=" + heldDescription;

    }


}
