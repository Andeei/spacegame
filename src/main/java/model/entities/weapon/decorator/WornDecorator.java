package model.entities.weapon.decorator;

import model.items.Weapon;

public class WornDecorator extends WeaponDecorator {
    public WornDecorator(Weapon wrapped){
        this.wrappedWeapon = wrapped;
        this.setName("worn " + wrappedWeapon.getName());
        this.setWeight(wrappedWeapon.getWeight());
        this.setExtraDescription("It's a bit damaged. ");
        this.setDescription("There is a " + this.getName() + ". " + wrappedWeapon.getExtraDescription() + this.getExtraDescription());
        this.setHeldDescription("Still usable.");
        this.setBaseDamage(wrappedWeapon.getBaseDamage() - 2);
        this.setBonusDamage(wrappedWeapon.getBonusDamage());
        this.setSoundFile(wrappedWeapon.getSoundFile());
    }

}
