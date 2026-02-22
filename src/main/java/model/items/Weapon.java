package model.items;


/* Weapon
 * Weapons will be items that get dropped from enemies or looted
 * from chests.
 *
 *
 *
 */

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonTypeName;

@JsonTypeName( "weapon" )
public class Weapon extends Item {

    // if baseDmg=5 and bonusDmg=3, damage is
    // random number between 5-8
    @JsonProperty( "baseDamage" )
    private int baseDamage;

    @JsonProperty( "bonusDamage" )
    private int bonusDamage;


}
