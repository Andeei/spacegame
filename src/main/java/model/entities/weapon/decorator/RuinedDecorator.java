package model.entities.weapon.decorator;

import model.items.Weapon;

public class RuinedDecorator extends WeaponDecorator implements QualityDecorator {

    public RuinedDecorator(Weapon wrapped){
        this.wrappedWeapon = wrapped;
        this.setName("ruined " + wrappedWeapon.getName());
        this.setWeight(wrappedWeapon.getWeight());
        this.setExtraDescription("It's in bad shape. ");
        this.setDescription("There is a " + this.getName() + ". " + wrappedWeapon.getExtraDescription() + this.getExtraDescription());
        this.setHeldDescription("It might not do as much.");
        this.setBaseDamage(wrappedWeapon.getBaseDamage());
        this.setBonusDamage(wrappedWeapon.getBonusDamage());
        this.setSoundFile(wrappedWeapon.getSoundFile());
    }

    @Override
    public int getAttackDamage(){
        return wrappedWeapon.getAttackDamage() / 2;
    }
}
