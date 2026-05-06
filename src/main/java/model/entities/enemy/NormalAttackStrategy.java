package model.entities.enemy;

public class NormalAttackStrategy implements EnemyAttackStrategy{
    @Override
    public int getAttackDamage(int baseAttack){
        return baseAttack;
    }

    @Override
    public String getDescription(String baseDescription, String name) {
        return baseDescription;
    }
}
