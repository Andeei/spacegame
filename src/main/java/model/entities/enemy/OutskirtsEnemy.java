package model.entities.enemy;

import com.fasterxml.jackson.annotation.JsonIgnore;

public class OutskirtsEnemy extends RandEnemy {

    @JsonIgnore
    private final int MAX = 4;
    @JsonIgnore
    private final int MIN = 2;

    public OutskirtsEnemy(){
        this.setName("Worker Insect");
        this.setDescription("There is a creature that looks like a large, mutated ant.");
        this.setHealth((int) ((Math.random() * (MAX - MIN + 1)) + MIN));
        this.setAttack((int) ((Math.random() * (MAX - MIN + 1)) + MIN));
        this.setDefense((int) ((Math.random() * (MAX - MIN + 1)) + MIN));
        this.setDropCount(MIN);
    }
}
