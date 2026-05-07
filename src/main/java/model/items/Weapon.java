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

@JsonTypeName("weapon")
public class Weapon extends Item {

    // if baseDmg=5 and bonusDmg=3, damage is
    // random number between 5-8
    @JsonProperty("baseDamage")
    private int baseDamage;

    @JsonProperty("bonusDamage")
    private int bonusDamage;

    private int attackDamage;

    // base attack speed in seconds
    private double attackSpeed;

    private String extraDescription = "";

    public Weapon() {

    }

    public int getBaseDamage() {
        return baseDamage;
    }

    public void setBaseDamage(int baseDamage) {
        this.baseDamage = baseDamage;
    }

    public int getBonusDamage() {
        return bonusDamage;
    }

    public void setBonusDamage(int bonusDamage) {
        this.bonusDamage = bonusDamage;
    }

    public double getAttackSpeed() {
        return attackSpeed;
    }

    public void setAttackSpeed(double attackSpeed) {
        this.attackSpeed = attackSpeed;
    }


    public boolean isMelee;

    public String soundFile;

    public int getAttackDamage() {
        return attackDamage;
    }

    public void setSoundFile(String soundFile) {
        this.soundFile = soundFile;
    }

    public String getSoundFile() {
        return soundFile;
    }

    public String getExtraDescription() { return this.extraDescription; }
    public void setExtraDescription(String extraDescription) { this.extraDescription = extraDescription; }
}
