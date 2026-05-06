package model.entities.enemy;

import com.fasterxml.jackson.annotation.JsonIgnore;

public class MilitaryEnemy extends RandEnemy {
    @JsonIgnore
    private final int MAX = 15;
    @JsonIgnore
    private final int MIN = 8;

    public MilitaryEnemy(){
        this.setName("Spore-Infected Soldier.");
        this.setDescription("A zombie-like soldier stands in the room.");
        this.setHealth((int) ((Math.random() * (MAX - MIN + 1)) + MIN));
        this.setAttack((int) ((Math.random() * (MAX - MIN + 1)) + MIN));
        this.setDefense((int) ((Math.random() * (MAX - MIN + 1)) + MIN));
        this.setDropCount(MIN);
    }
}
