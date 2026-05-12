package model.entities;

import model.entities.enemy.ColonyEnemy;
import model.entities.enemy.Enemy;
import model.entities.enemy.RandEnemy;
import model.entities.weapon.ColonyWeapon;
import model.entities.weapon.RandWeapon;

public class ColonyEntityFactory implements EntityFactory {
    @Override
    public RandEnemy createEnemy() {
        return new ColonyEnemy();
    }

    @Override
    public RandWeapon createWeapon() {
        return new ColonyWeapon();
    }

    @Override
    public Enemy createBoss() {
        return null;
    }
}
