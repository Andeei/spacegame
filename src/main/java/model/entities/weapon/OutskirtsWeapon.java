package model.entities.weapon;

public class OutskirtsWeapon extends RandWeapon {

    public OutskirtsWeapon(){
        this.setName("rock");
        this.setWeight(1.0f);
        this.setDescription("There's a rock.");
        this.setHeldDescription("The rock fits well in your hand.");
        this.setBaseDamage(2);
        this.setBonusDamage(2);
    }

}
