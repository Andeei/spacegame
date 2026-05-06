package model.entities;

import model.entities.enemy.MilitaryEnemy;
import model.entities.enemy.RandEnemy;

public class MilitaryEntityFactory implements EntityFactory {
    @Override
    public RandEnemy createEnemy() {
        return new MilitaryEnemy();
    }
}
