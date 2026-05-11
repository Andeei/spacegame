package model;


import com.fasterxml.jackson.annotation.JsonProperty;
import model.achievements.Achievement;
import model.achievements.SpendTenCurrency;
import model.achievements.FirstKill;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class AchievementSystem implements Serializable {

    @JsonProperty("achieves")
    private List<Achievement> achieves;
    private static final String YELLOW = "\u001B[33m";
    private static final String RESET = "\u001B[0m";


    public AchievementSystem(){}

    public AchievementSystem(int bandaid){
        this.achieves = new ArrayList<>();
        this.achieves.add(new FirstKill());
        this.achieves.add(new SpendTenCurrency());
    }

    public void notify(PlayerActivity data){
        for (Achievement achievement : achieves){
            boolean earned = achievement.checkEarned(data);
            achievement.setEarned(earned);
            if (earned && achievement.isNewlyEarned()) {
                System.out.println(YELLOW + "Achievement Unlocked! Type 'achievements' to view."+ RESET );
                achievement.setNewlyEarned(false);
            }
        }
    }

    public List<Achievement> getAchieves() { return achieves; }

    public void setAchieves(List<Achievement> achieves) {
        this.achieves = achieves; }

}
