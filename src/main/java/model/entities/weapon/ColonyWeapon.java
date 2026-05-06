package model.entities.weapon;

public class ColonyWeapon extends RandWeapon {

    public ColonyWeapon(){
        this.setName("pipe");
        this.setWeight(2.0f);
        this.setDescription("A broken off piece of pipe is on the ground.");
        this.setHeldDescription("Feels good for swinging!");
        this.setBaseDamage(5);
        this.setBonusDamage(3);
    }

}
