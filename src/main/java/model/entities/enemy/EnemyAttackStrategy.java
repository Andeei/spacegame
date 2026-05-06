package model.entities.enemy;

import java.io.Serializable;

public interface EnemyAttackStrategy extends Serializable {

    int getAttackDamage(int baseAttack);
    String getDescription(String baseDescription, String name);
}
