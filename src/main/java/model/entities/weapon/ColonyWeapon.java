package model.entities.weapon;

import java.util.concurrent.ThreadLocalRandom;

public class ColonyWeapon extends RandWeapon {

    public ColonyWeapon() {
        this.setName("crowbar");
        this.setWeight(2.0f);
        this.setDescription("A " + this.getName() + " is on the ground.");
        this.setHeldDescription("Feels good for swinging!");
        this.setBaseDamage(5);
        this.setBonusDamage(3);
        this.setAttackSpeed(4.0);
        this.setSoundFile("hitHurt4.wav");
    }

    @Override
    public int getAttackDamage() {
        int MIN_ATTACK = this.getBaseDamage();
        int MAX_ATTACK = this.getBaseDamage() + this.getBonusDamage();
        return (int) (ThreadLocalRandom.current().nextInt(0, 100) / 100 * (MAX_ATTACK - MIN_ATTACK + 1)) + MIN_ATTACK;
    }

}
