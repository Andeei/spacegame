package model.entities.weapon;

import java.util.concurrent.ThreadLocalRandom;

public class ColonyWeapon extends RandWeapon {

    public ColonyWeapon() {
        this.setName("CrowBar");
        this.setWeight(2.0f);
        this.setDescription("A broken off piece of CrowBar is on the ground.");
        this.setHeldDescription("Feels good for swinging!");
        this.setBaseDamage(5);
        this.setBonusDamage(3);
    }


    public int getAttackDamage() {
        int MIN_ATTACK = this.getBaseDamage();
        int MAX_ATTACK = this.getBaseDamage() + this.getBonusDamage();
        return (int) (ThreadLocalRandom.current().nextInt(0, 100) / 100 * (MAX_ATTACK - MIN_ATTACK + 1)) + MIN_ATTACK;
    }

}
