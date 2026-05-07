package model.entities.weapon;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;



public class OutskirtsWeapon extends RandWeapon {

    private static final Random RNG = new Random();

    public OutskirtsWeapon() {
        int roll = RNG.nextInt(4);

        switch (roll) {
            case 0:
                this.setName("rock");
                this.setWeight(1.0f);
                this.setDescription("There's a " + this.getName() + ". ");
                this.setHeldDescription("The rock fits well in your hand.");
                this.setBaseDamage(2);
                this.setBonusDamage(2);
                this.setAttackSpeed(2);
                break;

            case 1:
                this.setName("pipe");
                this.setWeight(3.0f);
                this.setDescription("You see a " + this.getName() + ". ");
                this.setHeldDescription("This pipe is rusty.");
                this.setBaseDamage(3);
                this.setBonusDamage(2);
                this.setAttackSpeed(2);
                break;

            case 2:
                this.setName("broken bottle");
                this.setWeight(1.0f);
                this.setDescription("A " + this.getName() + ". ");
                this.setHeldDescription("Feels like desperation..");
                this.setBaseDamage(2);
                this.setBonusDamage(2);
                this.setAttackSpeed(2);
                break;

            case 3:
                this.setName("glizzy");
                this.setWeight(1.0f);
                this.setDescription("A hot dog?!? A " + this.getName() + ". ");
                this.setHeldDescription("....");
                this.setBaseDamage(1);
                this.setBonusDamage(0);
                this.setAttackSpeed(2);
                break;
        }

    }

    @Override
    public int getAttackDamage() {
        int MIN_ATTACK = this.getBaseDamage();
        int MAX_ATTACK = this.getBaseDamage() + this.getBonusDamage();
        Random rand = new Random(System.currentTimeMillis());
        return (int) (rand.nextInt(0, 100) / 100 * (MAX_ATTACK - MIN_ATTACK + 1)) + MIN_ATTACK;
    }

}
