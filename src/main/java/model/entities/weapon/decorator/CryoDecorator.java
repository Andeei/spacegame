package model.entities.weapon.decorator;

import model.items.Weapon;

public class CryoDecorator extends WeaponDecorator {

    public CryoDecorator(Weapon wrapped){
        this.wrappedWeapon = wrapped;
        this.setName("cryo " + wrappedWeapon.getName());
        this.setWeight(wrappedWeapon.getWeight());
        this.setExtraDescription("It's unusually cold. ");
        this.setDescription("There is a " + this.getName() + ". " + wrappedWeapon.getExtraDescription() + this.getExtraDescription());
        this.setHeldDescription("Holding it stiffens your hand.");
        this.setBaseDamage(wrappedWeapon.getBaseDamage() / 2);
        this.setBonusDamage(wrappedWeapon.getBonusDamage() * 3 - 2);
        this.setSoundFile(wrappedWeapon.getSoundFile());
    }
}
