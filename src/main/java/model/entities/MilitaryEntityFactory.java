package model.entities;

import model.entities.enemy.Enemy;
import model.entities.enemy.MilitaryBossEnemy;
import model.entities.enemy.MilitaryEnemy;
import model.entities.enemy.RandEnemy;
import model.entities.weapon.MilitaryWeapon;
import model.entities.weapon.RandWeapon;

public class MilitaryEntityFactory implements EntityFactory {
    @Override
    public RandEnemy createEnemy() {
        return new MilitaryEnemy();
    }

    @Override
    public RandWeapon createWeapon() {
        return new MilitaryWeapon();
    }

    @Override
    public Enemy createBoss() {
        return new MilitaryBossEnemy();
    }
}
