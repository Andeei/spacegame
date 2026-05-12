package model.entities;

import model.entities.enemy.Enemy;
import model.entities.enemy.RandEnemy;
import model.entities.weapon.RandWeapon;

// to implement the create methods, just return new ConcreteEntity();
public interface EntityFactory {

    public RandEnemy createEnemy();

    public RandWeapon createWeapon();

    public Enemy createBoss();

}
