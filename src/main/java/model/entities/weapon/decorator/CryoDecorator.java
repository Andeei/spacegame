package model.entities.weapon.decorator;

import model.items.Weapon;

import java.util.concurrent.ThreadLocalRandom;

public class CryoDecorator extends WeaponDecorator {

    public CryoDecorator(Weapon wrapped){
        this.wrappedWeapon = wrapped;
        this.setName("cryo " + wrappedWeapon.getName());
        this.setWeight(wrappedWeapon.getWeight());
        this.setExtraDescription("It's unusually cold. ");
        this.setDescription("There is a " + this.getName() + ". " + wrappedWeapon.getExtraDescription() + this.getExtraDescription());
        this.setHeldDescription("Holding it stiffens your hand.");
        this.setBaseDamage(wrappedWeapon.getBaseDamage());
        this.setBonusDamage(wrappedWeapon.getBonusDamage() * 3 - 2);
        this.setAttackSpeed(1);
    }

    @Override
    public int getAttackDamage(){
        int MIN_ATTACK = this.getBaseDamage();
        int MAX_ATTACK = this.getBaseDamage() + this.getBonusDamage();
        return (int) (ThreadLocalRandom.current().nextInt(0, 100) / 100 * (MAX_ATTACK - MIN_ATTACK + 1)) + MIN_ATTACK;
    }
}
