package model.achievements;

import model.PlayerActivity;

public abstract class Achievement {

    private boolean earned = false;

    public boolean isEarned() {
        return earned;
    }

    public void setEarned(boolean earned) { this.earned = earned; }

    @Override
    public String toString(){
        return "???";
    }

    public abstract boolean checkEarned(PlayerActivity data);
}
