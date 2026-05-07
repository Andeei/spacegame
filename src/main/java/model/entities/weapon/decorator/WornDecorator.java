package model.entities.weapon.decorator;

import model.items.Weapon;

import java.util.concurrent.ThreadLocalRandom;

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
        this.setAttackSpeed(1);
    }

    @Override
    public int getAttackDamage(){
        int MIN_ATTACK = this.getBaseDamage();
        int MAX_ATTACK = this.getBaseDamage() + this.getBonusDamage();
        return (int) (ThreadLocalRandom.current().nextInt(0, 100) / 100 * (MAX_ATTACK - MIN_ATTACK + 1)) + MIN_ATTACK;
    }

}
