package model.entities.enemy;

import com.fasterxml.jackson.annotation.JsonIgnore;

import java.util.concurrent.ThreadLocalRandom;

public class ColonyEnemy extends RandEnemy {

    @JsonIgnore
    private final int MAX_HEALTH = 20;
    @JsonIgnore
    private final int MIN_HEALTH = 12;
    @JsonIgnore
    private final int MAX_ATTACK = 3;
    @JsonIgnore
    private final int MIN_ATTACK = 1;
    @JsonIgnore
    private final int MAX_DEFENSE = 1;
    @JsonIgnore
    private final int MIN_DEFENSE = 0;


    protected int xpValue;

    public ColonyEnemy() {
        this.setName("Flying Carrion Creature");
        this.setDescription("A large, flying creature is standing in the room.");
        this.setHealth((int) (ThreadLocalRandom.current().nextInt(0, 100) / 100 * (MAX_HEALTH - MIN_HEALTH + 1)) + MIN_HEALTH);
        this.setAttack((int) (ThreadLocalRandom.current().nextInt(0, 100) / 100 * (MAX_ATTACK - MIN_ATTACK + 1)) + MIN_ATTACK);
        this.setDefense((int) (ThreadLocalRandom.current().nextInt(0, 100) / 100 * (MAX_DEFENSE - MIN_DEFENSE + 1)) + MIN_DEFENSE);
        this.setDropCount(MAX_ATTACK);
        this.setAttackSpeed(1800);
        this.setSoundFile("hitHurt4.wav");
        this.xpValue = 20;
    }

    public int getXPVALUE() {
        return xpValue;
    }

    public int getAttackValue() {
        return (int) (Math.random() * (MAX_ATTACK - MIN_ATTACK + 1)) + MIN_ATTACK;
    }


}
