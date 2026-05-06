package model.entities;

import model.entities.enemy.OutskirtsEnemy;
import model.entities.enemy.RandEnemy;

public class OutskirtsEntityFactory implements EntityFactory {

    @Override
    public RandEnemy createEnemy() {
        return new OutskirtsEnemy();
    }
}
