package model.items;

import com.fasterxml.jackson.annotation.JsonTypeName;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonTypeName( "consumable" )
public class Consumable extends Item {
    @JsonProperty("healingAmount")
    private int healingAmount;

    public Consumable() {
        super();
    }

    public int getHealingAmount() {
        return healingAmount;
    }

    public void setHealingAmount(int healingAmount){
        this.healingAmount = healingAmount;
    }
}
