package model;

import model.enemy.Enemy;
import view.SoundEffect;

public class CombatSystem {
    public static void fight(Player player, Enemy enemy) {
        if (player == null || enemy == null) {
            System.out.println( "Combat cannot start." );
        }

        // StringBuilder out = new StringBuilder();
        System.out.println(("A wild") + (enemy.getName()) + (" appears!\n"));

        int playerAttack = player.getAttackPower();
        boolean firstLoop = true;


        while (player.isAlive() && enemy.isAlive()) {

            // get current time in ms
            long now = System.currentTimeMillis();


            // System.out.println("now: " + now);
            // test attack speeds, will change later
            int playerAttackMs = 1500;
            int enemyAttackMs = 2100;

            boolean playerAttacked = false;
            boolean enemyAttacked = false;


            // Player turn - Apply player damage to enemy
            if (!firstLoop  && ((now % playerAttackMs) == 0) ) {

                // sound effect
                new SoundEffect().playLaserSound();

                // enemy damage calculation
                int playerDamage = Math.max(1, playerAttack - enemy.getDefense());
                enemy.takeDamage(playerDamage);

                // System.out.println("now: " + now);
                System.out.println(("You hit ") + (enemy.getName())
                         + " for " + (playerDamage) + (" damage!"));

                playerAttacked = true;
            }


            // Check for enemy death (temporary)
            if (!enemy.isAlive()) {

                // sound effect
                new SoundEffect().playVictorySound();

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



            // Enemy turn - Apply enemy damage to player
            if ( !firstLoop && now % enemyAttackMs == 0 ) {

                // sound effect
                new SoundEffect().playHitSound();

                // System.out.println("now: " + now);
                int enemyDamage = Math.max(0, enemy.getAttack());
                player.takeDamage(enemyDamage);
                System.out.println((enemy.getName()) + (" hits you for ")
                         + (enemyDamage) + (" damage!"));
                enemyAttacked = true;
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

            // wait until the next MS to start doing stuff
            long nowTemp = now;
            while(nowTemp == now) {
                now = System.currentTimeMillis();
            }

            playerAttacked = false;
            enemyAttacked = false;
        }

    }
}
