package model.entities.weapon.decorator;

import model.items.Weapon;

public class MilitaryDecorator extends WeaponDecorator {

    public MilitaryDecorator(Weapon wrapped){
        this.wrappedWeapon = wrapped;
        this.setName("military " + wrappedWeapon.getName());
        this.setWeight(wrappedWeapon.getWeight());
        this.setExtraDescription("It's military grade. ");
        this.setDescription("There is a " + this.getName() + ". " + wrappedWeapon.getExtraDescription() + this.getExtraDescription());
        this.setHeldDescription("Extra power for dubious reasons.");
        this.setBaseDamage(wrappedWeapon.getBaseDamage());
        this.setBonusDamage(wrappedWeapon.getBonusDamage());
        this.setAttackSpeed(wrappedWeapon.getAttackSpeed() + 2);
    }

    @Override
    public int getAttackDamage(){
        int extraDamage = (int) ((Math.random() * 10) + 1);
        return wrappedWeapon.getAttackDamage() + extraDamage;
    }
}
