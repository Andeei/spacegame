package model.entities;

import model.entities.enemy.ColonyEnemy;
import model.entities.enemy.RandEnemy;

public class ColonyEntityFactory implements EntityFactory {
    @Override
    public RandEnemy createEnemy() {
        return new ColonyEnemy();
    }
}
