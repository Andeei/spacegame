package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class LevelUpChoiceGenerator {

    private Random rand = new Random();

    public List<StatUpgradeOption> generateChoice(Player player, PlayerStats stats) {
        List<StatUpgradeOption> all = new ArrayList<>();

        // Tier 1
        all.add(new StatUpgradeOption("3 Max HP", 120, () -> {
            stats.maxHP += 3;
            player.heal(3);
        }));
        all.add(new StatUpgradeOption("+10% Damage", 120, () -> stats.damagePercent += 10));
        all.add(new StatUpgradeOption("+2 Armor", 120, () -> stats.armor += 2));
        all.add(new StatUpgradeOption("+2 Melee Damage", 120, () -> stats.meleeDmg += 2));
        all.add(new StatUpgradeOption("+2 Ranged Damage", 120, () -> stats.rangedDmg += 2));
        all.add(new StatUpgradeOption("+2 Health Regen", 120, () -> stats.healthRegen += 2));
        all.add(new StatUpgradeOption("+10% Attack Speed", 120, () -> stats.attackSpeed += 10));
        all.add(new StatUpgradeOption("+4% Dodge", 120, () -> stats.dodge += 4));
        all.add(new StatUpgradeOption("+4% Crit", 120, () -> stats.critPercent += 4));

        // Tier 2
        all.add(new StatUpgradeOption("+5 Max HP", 40, () -> {
            stats.maxHP += 5;
            player.heal(5);
        }));
        all.add(new StatUpgradeOption("+15% Damage", 40, () -> stats.damagePercent += 15));
        all.add(new StatUpgradeOption("+4 Armor", 40, () -> stats.armor += 4));
        all.add(new StatUpgradeOption("+3 Melee Damage", 40, () -> stats.meleeDmg += 3));
        all.add(new StatUpgradeOption("+3 Ranged Damage", 40, () -> stats.rangedDmg += 3));
        all.add(new StatUpgradeOption("+4 Health Regen", 40, () -> stats.healthRegen += 4));
        all.add(new StatUpgradeOption("+15% Attack Speed", 40, () -> stats.attackSpeed += 15));
        all.add(new StatUpgradeOption("+7% Dodge", 40, () -> stats.dodge += 7));
        all.add(new StatUpgradeOption("+7% Crit", 40, () -> stats.critPercent += 7));

        // Tier 3
        all.add(new StatUpgradeOption("+8 Max HP", 30, () -> {
            stats.maxHP += 8;
            player.heal(8);

        }));
        all.add(new StatUpgradeOption("+20% Damage", 30, () -> stats.damagePercent += 20));
        all.add(new StatUpgradeOption("+6 Armor", 30, () -> stats.armor += 6));
        all.add(new StatUpgradeOption("+5 Melee Damage", 30, () -> stats.meleeDmg += 5));
        all.add(new StatUpgradeOption("+5 Ranged Damage", 30, () -> stats.rangedDmg += 5));
        all.add(new StatUpgradeOption("+6 Health Regen", 30, () -> stats.healthRegen += 6));
        all.add(new StatUpgradeOption("+20% Attack Speed", 30, () -> stats.attackSpeed += 20));
        all.add(new StatUpgradeOption("+9% Dodge", 30, () -> stats.dodge += 9));
        all.add(new StatUpgradeOption("+9% Crit", 30, () -> stats.critPercent += 9));

        // Tier 4
        all.add(new StatUpgradeOption("+12 Max HP", 10, () -> {
            stats.maxHP += 12;
            player.heal(12);
        }));
        all.add(new StatUpgradeOption("+30% Damage", 10, () -> stats.damagePercent += 30));
        all.add(new StatUpgradeOption("+8 Armor", 10, () -> stats.armor += 8));
        all.add(new StatUpgradeOption("+8 Melee Damage", 10, () -> stats.meleeDmg += 8));
        all.add(new StatUpgradeOption("+8 Ranged Damage", 10, () -> stats.rangedDmg += 8));
        all.add(new StatUpgradeOption("+10 Health Regen", 10, () -> stats.healthRegen += 10));
        all.add(new StatUpgradeOption("+30% Attack Speed", 10, () -> stats.attackSpeed += 30));
        all.add(new StatUpgradeOption("+13% Dodge", 10, () -> stats.dodge += 13));
        all.add(new StatUpgradeOption("+13% Crit", 10, () -> stats.critPercent += 13));


        return getWeightedItems(all, 3);
    }

    private List<StatUpgradeOption> getWeightedItems(List<StatUpgradeOption> pool, int count) {
        List<StatUpgradeOption> tempList = pool;
        List<StatUpgradeOption> selected = new ArrayList<>();

        int j = count;

        // reset point for picking new upgrade
        while (j > 0) {
            int totalWeight = 0;
            for (StatUpgradeOption upgrade : pool) totalWeight += upgrade.weight;
            int randomValue = new Random().nextInt(totalWeight);
            for (StatUpgradeOption upgrade : pool) {
                randomValue -= upgrade.weight;
                if (randomValue < 0) {
                    tempList.remove(upgrade);
                    selected.add(upgrade);
                    break;
                }
            }
            j--;
        }
        return selected;
    }


}
