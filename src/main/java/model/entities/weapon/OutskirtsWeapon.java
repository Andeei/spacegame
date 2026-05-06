package model.entities.weapon;

public class OutskirtsWeapon extends RandWeapon {

    public OutskirtsWeapon(){
        this.setName("rock");
        this.setWeight(1.0f);
        this.setDescription("There's a rock.");
        this.setHeldDescription("The rock fits well in your hand.");
        this.setBaseDamage(1);
        this.setBonusDamage(2);
        this.setAttackSpeed(2.0);
    }

    public int getAttackDamage() {
        int MIN_ATTACK = this.getBaseDamage();
        int MAX_ATTACK = this.getBaseDamage() + this.getBonusDamage();
        return (int) (Math.random() * (MAX_ATTACK - MIN_ATTACK + 1)) + MIN_ATTACK;
    }

}
