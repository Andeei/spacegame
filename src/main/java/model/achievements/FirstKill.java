package model.achievements;

import model.Player;
import model.PlayerActivity;

public class FirstKill extends Achievement {
    @Override
    public String toString() {
        if (isEarned()) return "Defeat your first enemy.";
        return super.toString();
    }

    @Override
    public boolean checkEarned(PlayerActivity data) {
        return data.kills >= 1;
    }
}
