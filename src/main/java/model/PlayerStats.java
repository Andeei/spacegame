package model;

public class PlayerStats {

    // the player's max HP
    public int maxHP = 15;

    // reduces damage by 6.66% per armor
    public int armor;

    // increase base ranged dmg
    public int rangedDmg;

    // increase damage by n%
    public int damagePercent;

    // chance for 2x dmg
    public int critPercent;

    // hp every X seconds = (HR / 11.25) + 1/9
    public int healthRegen = 1;

    // attack X% faster
    public int attackSpeed;


    public int meleeDmg;

    // chance to dodge
    public int dodge;

    public int getMaxHP() {
        return maxHP;
    }
    public void setMaxHP( int maxHP ) {
        this.maxHP = maxHP;
    }
    public int getArmor() {
        return armor;
    }
    public void setArmor( int armor ) {
        this.armor = armor;
    }

    public int getRangedDmg() {
        return rangedDmg;
    }
    public void setRangedDmg( int rangedDmg ) {
        this.rangedDmg = rangedDmg;
    }
    public int getDamagePercent() {
        return damagePercent;
    }
    public void setDamagePercent( int damagePercent ) {
        this.damagePercent = damagePercent;
    }
    public int getHealthRegen() {
        return healthRegen;
    }
    public void setHealthRegen( int healthRegen ) {
        this.healthRegen = healthRegen;
    }
    public int getAttackSpeed() {
        return attackSpeed;
    }
    public void setAttackSpeed( int attackSpeed ) {
        this.attackSpeed = attackSpeed;
    }
    public int getDodge() {
        return dodge;
    }
    public void setDodge( int dodge ) {
        this.dodge = dodge;
    }

    public int getCritPercent() {
        return critPercent;
    }

    public void setCritPercent(int critPercent) {
        this.critPercent = critPercent;
    }
    public int getMeleeDmg() {
        return meleeDmg;
    }

    public void setMeleeDmg(int meleeDmg) {
        this.meleeDmg = meleeDmg;
    }
}
