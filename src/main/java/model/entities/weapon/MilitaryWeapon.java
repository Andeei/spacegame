package model.entities.weapon;

public class MilitaryWeapon extends RandWeapon {

    public MilitaryWeapon(){
        this.setName("dropped gun");
        this.setWeight(2.0f);
        this.setDescription("A dropped gun is on the ground.");
        this.setHeldDescription("You see that the gun still has ammo.");
        this.setBaseDamage(5);
        this.setBonusDamage(3);
    }
}
