package model.entities;

import model.entities.enemy.RandEnemy;


public interface EntityFactory {

    public RandEnemy createEnemy();

}
