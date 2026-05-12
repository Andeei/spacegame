package model.entities;

import model.entities.enemy.Enemy;
import model.entities.enemy.OutskirtsEnemy;
import model.entities.enemy.RandEnemy;
import model.entities.weapon.OutskirtsWeapon;
import model.entities.weapon.RandWeapon;

public class OutskirtsEntityFactory implements EntityFactory {

    @Override
    public RandEnemy createEnemy() {
        return new OutskirtsEnemy();
    }

    @Override
    public RandWeapon createWeapon() {
        return new OutskirtsWeapon();
    }

    @Override
    public Enemy createBoss() {
        return null;
    }
}
