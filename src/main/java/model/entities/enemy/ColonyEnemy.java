package model.entities.enemy;

import com.fasterxml.jackson.annotation.JsonIgnore;

public class ColonyEnemy extends RandEnemy{

    @JsonIgnore
    private final int MAX = 10;
    @JsonIgnore
    private final int MIN = 5;

    public ColonyEnemy(){
        this.setName("Flying Carrion Creature");
        this.setDescription("A creature that looks and smells like rotting flesh is flying around overhead.");
        this.setHealth((int) ((Math.random() * (MAX - MIN + 1)) + MIN));
        this.setAttack((int) ((Math.random() * (MAX - MIN + 1)) + MIN));
        this.setDefense((int) ((Math.random() * (MAX - MIN + 1)) + MIN));
        this.setDropCount(MIN);
    }


}
