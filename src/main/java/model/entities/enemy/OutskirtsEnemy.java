package model.entities.enemy;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.concurrent.ThreadLocalRandom;

public class OutskirtsEnemy extends RandEnemy {

    @JsonIgnore
    private final int MAX_HEALTH = 20;
    @JsonIgnore
    private final int MIN_HEALTH = 8;
    @JsonIgnore
    private final int MAX_ATTACK = 3;
    @JsonIgnore
    private final int MIN_ATTACK = 1;
    @JsonIgnore
    private final int MAX_DEFENSE = 2;
    @JsonIgnore
    private final int MIN_DEFENSE = 0;

    protected int xpValue;

    public OutskirtsEnemy() {
        this.setName("Worker Insect");
        this.setDescription("There is a creature that looks like a large, mutated ant.");
        this.setHealth((int) ((ThreadLocalRandom.current().nextInt(0, 100) / 100 * (MAX_HEALTH - MIN_HEALTH + 1)) + MIN_HEALTH));
        this.setAttack((int) ((ThreadLocalRandom.current().nextInt(0, 100) / 100 * (MAX_ATTACK - MIN_ATTACK + 1)) + MIN_ATTACK));
        this.setDefense((int) ((ThreadLocalRandom.current().nextInt(0, 100) / 100 * (MAX_DEFENSE - MIN_DEFENSE + 1)) + MIN_DEFENSE));
        this.setDropCount(MAX_ATTACK);
        this.setAttackSpeed(3000);
        this.setSoundFile("hiss1.wav");
        this.xpValue = 15;
    }

    public int getXPVALUE() {
        return xpValue;
    }

    public int getAttackValue() {
        return (int) (Math.random() * (MAX_ATTACK - MIN_ATTACK + 1)) + MIN_ATTACK;
    }

}
