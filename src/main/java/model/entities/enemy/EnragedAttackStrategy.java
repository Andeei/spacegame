package model.entities.enemy;

public class EnragedAttackStrategy implements EnemyAttackStrategy {
    @Override
    public int getAttackDamage(int baseAttack) {
        return baseAttack;
    }

    @Override
    public String getDescription(String baseDescription, String name) {
        return "Enraged "+ baseDescription + " is now extra powerful!";
    }
}
