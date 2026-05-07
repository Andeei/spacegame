package model.entities.weapon.decorator;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import model.entities.weapon.ColonyWeapon;
import model.entities.weapon.MilitaryWeapon;
import model.entities.weapon.OutskirtsWeapon;
import model.items.Weapon;

import java.io.Serializable;

@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "type"
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = CombustibleDecorator.class, name = "combustible"),
        @JsonSubTypes.Type(value = CryoDecorator.class, name = "cryo"),
        @JsonSubTypes.Type(value = MilitaryDecorator.class, name = "military"),
        @JsonSubTypes.Type(value = RuinedDecorator.class, name = "ruined"),
        @JsonSubTypes.Type(value = SuperChargedDecorator.class, name = "supercharged"),
        @JsonSubTypes.Type(value = WornDecorator.class, name = "worn"),
})
public abstract class WeaponDecorator extends Weapon implements Serializable {

    @JsonProperty("wrappedWeapon")
    protected Weapon wrappedWeapon;

    public Weapon getWrappedWeapon() {return this.wrappedWeapon; }
    public void setWrappedWeapon(Weapon wrapped) { this.wrappedWeapon = wrapped; }


}
