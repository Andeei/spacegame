package model.entities.enemy;

import com.fasterxml.jackson.annotation.JsonIgnore;

public class MilitaryEnemy extends RandEnemy {
    @JsonIgnore
    private final int MAX_HEALTH = 40;
    @JsonIgnore
    private final int MIN_HEALTH = 32;
    @JsonIgnore
    private final int MAX_ATTACK = 7;
    @JsonIgnore
    private final int MIN_ATTACK = 4;
    @JsonIgnore
    private final int MAX_DEFENSE = 6;
    @JsonIgnore
    private final int MIN_DEFENSE = 3;

    protected int xpValue;


    public MilitaryEnemy(){
        this.setName("Spore-Infected Soldier.");
        this.setDescription("A zombie-like soldier stands in the room.");
        this.setHealth((int) ((Math.random() * (MAX_HEALTH - MIN_HEALTH + 1)) + MIN_HEALTH));
        this.setAttack((int) ((Math.random() * (MAX_ATTACK - MIN_ATTACK + 1)) + MIN_ATTACK));
        this.setDefense((int) ((Math.random() * (MAX_DEFENSE - MIN_DEFENSE + 1)) + MIN_DEFENSE));
        this.setDropCount(MAX_ATTACK);
        this.xpValue = 25;
    }

    public int getXPVALUE(){
        return xpValue;
    }

    public int getAttackValue() {
        return (int) (Math.random() * (MAX_ATTACK - MIN_ATTACK + 1)) + MIN_ATTACK;
    }


}
