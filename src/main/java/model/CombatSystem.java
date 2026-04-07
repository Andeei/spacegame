package model;

public class CombatSystem {
    public static String fight(Player player, Enemy enemy) {
        if (player == null || enemy == null){
            return "Combat cannot start.";
        }

        StringBuilder out = new StringBuilder();
        out.append("A wild").append(enemy.getName()).append(" appears!\n");

        int playerAttack = player.getAttackPower();

        while(player.isAlive() && enemy.isAlive()) {
            int playerDamage = Math.max(1, playerAttack - enemy.getDefense());
            enemy.takeDamage(playerDamage);
            out.append("You hit ").append(enemy.getName())
                    .append(playerDamage).append(" damage!\n");

            if(!enemy.isAlive()) {
                out.append(enemy.getName()).append(" is defeated!");
                break;
            }

            int enemyDamage = Math.max(0, enemy.getAttack());
            player.takeDamage(enemyDamage);
            out.append(enemy.getName()).append(" hits you for ")
                    .append(enemyDamage).append(" damage!\n");

            if (!player.isAlive()) {
                out.append("You were defeated.");
                break;
            }
        }
        return out.toString();
    }
}
