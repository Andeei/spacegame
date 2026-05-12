package model;

import model.entities.enemy.Enemy;
import model.items.Item;
import model.items.MiscItem;
import model.playerstate.ExploringState;
import model.items.MiscItem;
import view.SoundEffect;

public class CombatSystem {

    private static final String YELLOW = "\u001B[33m";
    private static final String RESET = "\u001B[0m";


    public static void fight(Player player, Enemy enemy) {
        if (player == null || enemy == null) {
            System.out.println("Combat cannot start.");
        }

        // StringBuilder out = new StringBuilder();
        System.out.println(("A wild") + (enemy.getName()) + (" appears!\n"));

        long startTime = System.currentTimeMillis();
        boolean firstLoop = true;
        // Print 3 empty lines so the cursor has space to move "up" into
        // System.out.println("\n\n");
        boolean enemyAttackedThisMs = false;
        boolean playerAttackedThisMs = false;
        boolean playerHealedThisMs = false;

        // Combat loop
        while (player.isAlive() && enemy.isAlive()) {
            long now = System.currentTimeMillis();
            // total time in ms

            long elapsed = now - startTime;


            // System.out.println("now: " + now);
            // test attack speeds, will change later
            int playerAttackMs = player.calculateAttackSpeed();
            int enemyAttackMs = 2100;

            if (playerAttackMs == 0) playerAttackMs = 2500;

            // Apply player damage to enemy
            if (!firstLoop && (elapsed % playerAttackMs) == 0 && !playerAttackedThisMs ) {
                // int playerDamage = player.getAttackDamage();
                playerAttackedThisMs = true;
                boolean printed = false;

                // System.out.println("now: " + now);

                if (enemy.wasDodgedLastAttack()) {
                    printed = true;
                    printCombat(player, enemy, enemy.getName() + " dodges your attack!");
                }
                if (player.wasMissedLastAttack() && !printed) {
                    printed = true;
                    printCombat(player, enemy, "Your attack misses.");
                }

                if (player.wasCritLastAttack() && !printed ) {

                    printCombat(player, enemy, ("You hit ") + (enemy.getName())
                            + " for " + YELLOW  + (enemy.takeDamage(player)) + (" damage! (Crit)" + RESET));
                    player.playAttackSound();

                } else {
                    printCombat(player, enemy, ("You hit ") + (enemy.getName())
                            + " for " + (enemy.takeDamage(player)) + (" damage!"));
                    player.playAttackSound();

                }
            }


            int playerRegenMs = player.calculteHealthRegenMs();

            if (playerRegenMs > 0 && !firstLoop && (elapsed % playerRegenMs) == 0 && !playerHealedThisMs) {
                playerHealedThisMs = true;
                player.applyHealthRegen();
                new SoundEffect().playSound("heal.wav");
                printCombat(player, enemy, ("You heal slowly from your wounds."));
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
                        MiscItem plastasteel = new MiscItem();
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
            if (!firstLoop && (elapsed % enemyAttackMs) == 0 && !enemyAttackedThisMs) {

                enemyAttackedThisMs = true;
                // System.out.println("now: " + now);
                int enemyDamage = enemy.getAttackValue();

                boolean printed = false;
                // player dodged attack
                if (player.wasDodgedLastAttack()) {
                    printed = true;
                    printCombat(player, enemy, "You dodge " + enemy.getName() + "'s attack!");
                }
                if (enemy.wasMissLastAttack() && !printed) {
                    printed = true;
                    printCombat(player, enemy, enemy.getName() + "'s attack misses");
                }

                if (enemy.wasCritLastAttack() && !printed && enemyDamage > 0) {
                    printCombat(player, enemy, enemy.getName()
                            + " hits you for for "  + YELLOW + (player.takeDamage(enemyDamage)) + (" damage! (Crit)" + RESET));
                    enemy.playAttackSound();

                } else if (!printed) {
                    printCombat(player, enemy, (enemy.getName())
                            + " hits you for "+ (player.takeDamage(enemyDamage))  + (" damage!"));
                    enemy.playAttackSound();
                }

            }

            // player death logic
            if (!player.isAlive()) {
                System.out.println("\nYou were defeated.");
                break;
            }


            // first loop complete
            if (elapsed > 1) {
                firstLoop = false;
            }




            long nowTemp = now;

            while (nowTemp == now) {
                now = System.currentTimeMillis();
                if (now != nowTemp) {
                    playerAttackedThisMs = false;
                    enemyAttackedThisMs = false;
                    playerHealedThisMs = false;
                }
                // System.out.println("now: " + now + " ; nowTemp: " + nowTemp);
                // busy wait until next ms
            }

        } // end of while loop

    } // end of fight()


    public static void printCombat(Player player, Enemy enemy, String str) {
        // detail = "crit", "miss", "dodge",
        int offset1 = 28;
        int offset2 = 28;

        String healthInfo1 = "Your health:  " + player.getHealth();
        String healthInfo2 = "Enemy health: " + enemy.getHealth();

        System.out.print(healthInfo1 + " ".repeat(offset1 - healthInfo1.length()));
        System.out.print(healthInfo2 + " ".repeat(offset2 - healthInfo2.length()));

        String out = healthInfo1 + healthInfo2 + str + "\n";
        System.out.print(str + "\n");

    }


}
