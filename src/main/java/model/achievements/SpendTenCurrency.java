package model.achievements;

import model.PlayerActivity;

public class SpendTenCurrency extends Achievement {
    @Override
    public String toString() {
        if (isEarned()) return "Spend at least ten plastasteel at a terminal.";
        return super.toString();
    }

    @Override
    public boolean checkEarned(PlayerActivity data) {
        return data.currencySpent >= 10;
    }
}
