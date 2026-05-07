package model.entities.weapon.decorator;

import model.items.Weapon;

import java.util.concurrent.ThreadLocalRandom;

public class CombustibleDecorator extends WeaponDecorator implements ElementalDecorator {

    private final int COMBUSTION_CHANCE = 30;

    public CombustibleDecorator(Weapon wrapped){
            this.wrappedWeapon = wrapped;
            this.setName("combustible " + wrappedWeapon.getName());
            this.setWeight(wrappedWeapon.getWeight());
            this.setExtraDescription("It combusts randomly. ");
            this.setDescription("There is a " + this.getName() + ". " + wrappedWeapon.getExtraDescription() + this.getExtraDescription());
            this.setHeldDescription("The combustion hurt a little.");
            this.setBaseDamage(wrappedWeapon.getBaseDamage());
            this.setBonusDamage(wrappedWeapon.getBonusDamage() * 2);
            this.setSoundFile(wrappedWeapon.getSoundFile());
    }

    @Override
    public int getAttackDamage(){
        int combustionDamage = 0;
        int roll = (int) ((Math.random() * 100) + 1);
        if (COMBUSTION_CHANCE >= roll){
            combustionDamage = this.getBonusDamage();
        }
        return wrappedWeapon.getAttackDamage() + combustionDamage;
    }
}
