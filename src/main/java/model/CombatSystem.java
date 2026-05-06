package model;

import model.enemy.Enemy;
import model.entities.enemy.RandEnemy;
import view.SoundEffect;

public class CombatSystem {
    public static void fight(Player player, RandEnemy enemy) {
        if (player == null || enemy == null) {
            System.out.println( "Combat cannot start." );
        }

        // StringBuilder out = new StringBuilder();
        System.out.println(("A wild") + (enemy.getName()) + (" appears!\n"));

        int playerAttack = player.getAttackPower();
        boolean firstLoop = true;
        boolean playerAttacked = false;
        boolean enemyAttacked = false;

        while (player.isAlive() && enemy.isAlive()) {


            long now = System.currentTimeMillis();


            // System.out.println("now: " + now);
            // test attack speeds, will change later
            int playerAttackMs = 1500;
            int enemyAttackMs = 2100;

            // Apply player damage to enemy
            if (!firstLoop && !playerAttacked && ((now % playerAttackMs) == 0) ) {
                int playerDamage = Math.max(1, playerAttack - enemy.getDefense());
                enemy.takeDamage(playerDamage);
                // System.out.println("now: " + now);
                System.out.println(("You hit ") + (enemy.getName())
                         + " for " + (playerDamage) + (" damage!"));
                playerAttacked = true;

                new SoundEffect().playLaserSound();

            }

            // Looting logic (temporary)
            if (!enemy.isAlive()) {

                System.out.println((enemy.getName()) + (" is defeated!"));

                // Add Plastasteel drops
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
                    System.out.println(("\n") + (drops) + (" plastasteel dropped!"));
                }

                break;
            }

            // Apply enemy damage to player
            if (!firstLoop && !enemyAttacked && ((now % enemyAttackMs) == 0)) {

                // System.out.println("now: " + now);
                int enemyDamage = Math.max(0, enemy.getAttack());
                player.takeDamage(enemyDamage);
                System.out.println((enemy.getName()) + (" hits you for ")
                         + (enemyDamage) + (" damage!"));
                enemyAttacked = true;
                new SoundEffect().playHitSound();
            }

            // player death logic
            if (!player.isAlive()) {
                System.out.println("You were defeated.");
                break;
            }

            // first loop complete
            if (firstLoop) {
                firstLoop = false;
            }

            long nowTemp = now;
            while(nowTemp == now) {
                now = System.currentTimeMillis();
                // System.out.println("now: " + now + " ; nowTemp: " + nowTemp);
                // busy wait until next ms
            }

            playerAttacked = false;
            enemyAttacked = false;


        }

    }
}
