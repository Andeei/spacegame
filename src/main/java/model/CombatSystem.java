package model;

import model.entities.enemy.Enemy;
import model.items.Item;
import model.items.MiscItem;
import model.playerstate.ExploringState;
import view.SoundEffect;

public class CombatSystem {
    public static void fight(Player player, Enemy enemy) {
        if (player == null || enemy == null) {
            System.out.println("Combat cannot start.");
        }

        // StringBuilder out = new StringBuilder();
        System.out.println(("A wild") + (enemy.getName()) + (" appears!\n"));

        boolean firstLoop = true;

        // Print 3 empty lines so the cursor has space to move "up" into
        // System.out.println("\n\n");

        // Combat loop
        while (player.isAlive() && enemy.isAlive()) {


            long now = System.currentTimeMillis();


            // System.out.println("now: " + now);
            // test attack speeds, will change later
            int playerAttackMs = player.calculateAttackSpeed();
            int enemyAttackMs = 2100;

            // Apply player damage to enemy
            if (!firstLoop && (now % playerAttackMs) == 0) {
                int playerDamage = player.calculateDamage(enemy);
                enemy.takeDamage(playerDamage);
                // System.out.println("now: " + now);
                printCombat(player, enemy, ("You hit ") + (enemy.getName())
                        + " for " + (playerDamage) + (" damage!"));

                new SoundEffect().playLaserSound();

            }

            if (!firstLoop && (now % player.calculteHealthRegenMs()) == 0) {
                player.applyHealthRegen();
            }


            // Looting logic (temporary)
            if (!enemy.isAlive()) {

                System.out.println("\n" + (enemy.getName()) + (" is defeated!"));
                new SoundEffect().playVictorySound();

                int tempLevel = player.getLevel();

                // add XP
                player.addXP(enemy.getXPVALUE());
                int levelsGained = (player.getLevel() - tempLevel);

                // Key and item drops.
                if (enemy.getIDrops() != null) {
                    for (Item iDrops : enemy.getIDrops()) {
                        player.getCurrentRoom().getRoomItems().add(iDrops);
                        System.out.println(("\n") + (iDrops.getName()) + (" dropped!"));
                    }
                }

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
                    System.out.println("You earned " + enemy.getXPVALUE() + " xp!");
                    System.out.println("You are level " + player.getLevel() + ". Gained " + levelsGained + " levels.");

                }

                if (levelsGained > 0) {
                    for (int i = 0; i < levelsGained; i++) {
                        player.levelUp();
                    }
                }


                break;
            }

            // Apply enemy damage to player
            if (!firstLoop && (now % enemyAttackMs) == 0) {

                // System.out.println("now: " + now);
                int enemyDamage = enemy.getAttackValue();
                player.takeDamage(enemyDamage);
                printCombat(player, enemy, (enemy.getName()) + (" hits you for ")
                        + (enemyDamage) + (" damage!"));

                // shoudl be Player.getWeapon.getAttackSound()
                new SoundEffect().playHitSound();
            }

            // player death logic
            if (!player.isAlive()) {
                System.out.println("\nYou were defeated.");
                break;
            }

            // first loop complete
            if (firstLoop && now > 0) {
                firstLoop = false;
            }

            long nowTemp = now;
            while (nowTemp == now) {
                now = System.currentTimeMillis();
                // System.out.println("now: " + now + " ; nowTemp: " + nowTemp);
                // busy wait until next ms
            }

        } // end of while loop

    } // end of fight()


    public static void printCombat(Player player, Enemy enemy, String str) {
        int offset1 = 28;
        int offset2 = 28;

        String healthInfo1 = "Your health:  " + player.getHealth();
        String healthInfo2 = "Enemy health: " + enemy.getHealth();

        System.out.print(healthInfo1 + " ".repeat(offset1 - healthInfo1.length()));
        System.out.print(healthInfo2 + " ".repeat(offset2 - healthInfo2.length()));
        System.out.print(str + "\n");

    }


}
