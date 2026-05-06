package commands;

import model.Player;
import view.GameView;

import java.util.Scanner;

public class StatsCommand implements Command {
    private final Player player;

    public StatsCommand(Player player) {
        this.player = player;
    }

    @Override
    public void execute() {

        player.getModel().getView().printMessage("Max HP: \t\t" + player.getPlayerStats().getMaxHP());
        player.getModel().getView().printMessage("Armor: \t\t\t" + player.getPlayerStats().getArmor());
        player.getModel().getView().printMessage("Health Regen: \t" + player.getPlayerStats().getHealthRegen());
        player.getModel().getView().printMessage("Melee Damage: \t" + player.getPlayerStats().getMeleeDmg());
        player.getModel().getView().printMessage("Ranged Damage: \t" + player.getPlayerStats().getRangedDmg());
        player.getModel().getView().printMessage("Damage%: \t\t" + player.getPlayerStats().getDamagePercent());
        player.getModel().getView().printMessage("Crit%: \t\t\t" + player.getPlayerStats().getCritPercent());
        player.getModel().getView().printMessage("Attack Speed%: \t" + player.getPlayerStats().getAttackSpeed());
        player.getModel().getView().printMessage("Dodge%: \t\t" + player.getPlayerStats().getDodge());

    }

    @Override
    public String undo() {
        return "";
    }

}
