package model.achievements;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import model.PlayerActivity;

import java.io.Serializable;



@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "type"
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = FirstKill.class, name = "firstKill"),
        @JsonSubTypes.Type(value = SpendTenCurrency.class, name = "spendTenCurrency"),
})
public abstract class Achievement implements Serializable {

    private boolean earned = false;

    private boolean newlyEarned = true;

    public boolean isEarned() {
        return earned;
    }

    public void setEarned(boolean earned) { this.earned = earned; }

    public boolean isNewlyEarned() { return  newlyEarned; }

    public void setNewlyEarned(boolean newlyEarned) { this.newlyEarned = newlyEarned; }

    @Override
    public String toString(){
        return "???";
    }

    public abstract boolean checkEarned(PlayerActivity data);
}
