package model;

import model.enemy.Enemy;
import view.SoundEffect;

public class CombatSystem {
    public static void fight(Player player, Enemy enemy) {
        if (player == null || enemy == null) {
            System.out.println("Combat cannot start.");
            return;
        }

        System.out.println("A wild" + enemy.getName() + " appears!\n");

        int playerAttack = player.getAttackPower();
        boolean firstLoop = true;
        boolean playerAttacked = false;
        boolean enemyAttacked = false;

        while (player.isAlive() && enemy.isAlive()) {
            long now = System.currentTimeMillis();
            int playerAttackMs = 1500;
            int enemyAttackMs = 2100;

            if (!firstLoop && !playerAttacked && ((now % playerAttackMs) == 0)) {
                int playerDamage = Math.max(1, playerAttack - enemy.getDefense());
                enemy.takeDamage(playerDamage);
                printCombat(player, enemy, "You hit " + enemy.getName()
                        + " for " + playerDamage + " damage!");
                playerAttacked = true;
                new SoundEffect().playLaserSound();
            }

            if (!enemy.isAlive()) {
                System.out.println("\n" + enemy.getName() + " is defeated!");

                int drops = enemy.getDropCount();
                if (drops > 0) {
                    for (int i = 0; i < drops; i++) {
                        model.items.MiscItem plastasteel = new model.items.MiscItem();
                        plastasteel.setName("plastasteel");
                        plastasteel.setDescription("A chunk of plastasteel");
                        plastasteel.setHeldDescription("Highly durable space material.");
                        plastasteel.setWeight(0.1f);
                        player.getCurrentRoom().getRoomItems().add(plastasteel);
                    }
                    System.out.println("\n" + drops + " plastasteel dropped!");
                }
                break;
            }

            if (!firstLoop && !enemyAttacked && ((now % enemyAttackMs) == 0)) {
                int enemyDamage = Math.max(0, enemy.getAttack());
                player.takeDamage(enemyDamage);
                printCombat(player, enemy, enemy.getName() + " hits you for "
                        + enemyDamage + " damage!");
                enemyAttacked = true;
                new SoundEffect().playHitSound();
            }

            if (!player.isAlive()) {
                System.out.println("\nYou were defeated.");
                break;
            }

            if (firstLoop) {
                firstLoop = false;
            }

            long nowTemp = now;
            while (nowTemp == now) {
                now = System.currentTimeMillis();
            }

            playerAttacked = false;
            enemyAttacked = false;
        }
    }

    public static void printCombat(Player player, Enemy enemy, String str) {
        int offset1 = 28;
        int offset2 = 28;

        String healthInfo1 = "Your health:  " + player.getHealth();
        String healthInfo2 = "Enemy health: " + enemy.getHealth();

        System.out.print("\r" + healthInfo1 + " ".repeat(offset1 - healthInfo1.length()));
        System.out.print(healthInfo2 + " ".repeat(offset2 - healthInfo2.length()));
        System.out.print(str);
    }
}
