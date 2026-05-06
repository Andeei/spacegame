package model.entities.weapon;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

public class OutskirtsWeapon extends RandWeapon {

    public OutskirtsWeapon() {
        this.setName("rock");
        this.setWeight(1.0f);
        this.setDescription("There's a rock.");
        this.setHeldDescription("The rock fits well in your hand.");
        this.setBaseDamage(1);
        this.setBonusDamage(1);
        this.setAttackSpeed(2.0);
    }

    public int getAttackDamage() {
        int MIN_ATTACK = this.getBaseDamage();
        int MAX_ATTACK = this.getBaseDamage() + this.getBonusDamage();
        Random rand = new Random(System.currentTimeMillis());
        return (int) (rand.nextInt(0, 100) / 100 * (MAX_ATTACK - MIN_ATTACK + 1)) + MIN_ATTACK;
    }

}
