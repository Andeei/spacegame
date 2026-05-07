package model.entities.weapon.decorator;

import model.items.Weapon;

import java.util.concurrent.ThreadLocalRandom;

public class SuperChargedDecorator extends WeaponDecorator {
    public SuperChargedDecorator(Weapon wrapped){
        this.wrappedWeapon = wrapped;
        this.setName("supercharged " + wrappedWeapon.getName());
        this.setWeight(wrappedWeapon.getWeight());
        this.setExtraDescription("It looks like a highly reactive experimental weapon. ");
        this.setDescription("There is a " + this.getName() + ". " + wrappedWeapon.getExtraDescription() + this.getExtraDescription());
        this.setHeldDescription("Even more power, for even more dubious reasons.");
        this.setBaseDamage(wrappedWeapon.getBaseDamage() * 2);
        this.setBonusDamage(wrappedWeapon.getBonusDamage() * 2 + 5);
        this.setSoundFile(wrappedWeapon.getSoundFile());
    }

    @Override
    public int getAttackDamage(){
        int MIN_ATTACK = this.getBaseDamage();
        int MAX_ATTACK = this.getBaseDamage() + this.getBonusDamage();
        return (int) (ThreadLocalRandom.current().nextInt(0, 100) / 100 * (MAX_ATTACK - MIN_ATTACK + 1)) + MIN_ATTACK;
    }
}
