package model;

import model.enemy.Enemy;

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
            out.append("You hit ").append(enemy.getName()).append(" ")
                    .append(playerDamage).append(" damage!\n");

            if(!enemy.isAlive()) {
                out.append(enemy.getName()).append(" is defeated!");

                // Add Plastasteel drops
                int drops = enemy.getDropCount();
                if (drops > 0) {
                    for (int i = 0; i < drops; i++){
                        model.items.MiscItem plastasteel = new model.items.MiscItem();
                        plastasteel.setName("plastasteel");
                        plastasteel.setDescription("A chunk of plastasteel");
                        plastasteel.setHeldDescription("Highly durable space material.");
                        plastasteel.setWeight(0.1f);
                        player.getCurrentRoom().getRoomItems().add(plastasteel);
                    }
                    out.append("\n").append(drops).append(" plastasteel dropped!");
                }
                break;
            }

            // Armor bonus applied to mitigate enemy dmg.
            int enemyDamage = Math.max(0, enemy.getAttack() - player.getDefensePower());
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
