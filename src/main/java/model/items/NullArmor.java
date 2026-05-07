package model.items;

import com.fasterxml.jackson.annotation.JsonProperty;

public class NullArmor extends Armor{

    public enum ArmorSlot {
        HELMET,
        SUIT
    }

    private Armor.ArmorSlot armorSlot;

    private int defenseBonus = 0;

    public Armor.ArmorSlot getArmorSlot() {
        return armorSlot;
    }


    @Override
    public int getDefenseBonus() {
        return defenseBonus;
    }

    public boolean isNull() {
        return true;
    }
}
