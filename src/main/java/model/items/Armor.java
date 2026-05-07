package model.items;

import com.fasterxml.jackson.annotation.JsonTypeName;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonTypeName("armor")
public class Armor extends Item {

    public enum ArmorSlot {
        HELMET,
        SUIT
    }

    @JsonProperty("defenseBonus")
    private int defenseBonus;

    @JsonProperty("slot")
    private ArmorSlot armorSlot;

    public Armor() {
    }

    public int getDefenseBonus() {
        return defenseBonus;
    }

    public void setDefenseBonus(int defenseBonus) {
        this.defenseBonus = defenseBonus;
    }

    public ArmorSlot getArmorSlot() {
        return armorSlot;
    }

    public void setArmorSlot(ArmorSlot armorSlot) {
        this.armorSlot = armorSlot;
    }

    public boolean isNull() {
        return false;
    }
}
