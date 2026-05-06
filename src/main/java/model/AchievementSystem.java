package model;


import model.achievements.Achievement;
import model.achievements.SpendTenCurrency;
import model.achievements.FirstKill;

import java.util.ArrayList;
import java.util.List;

public class AchievementSystem  {

    List<Achievement> unearnedAchievements = new ArrayList<Achievement>();
    List<Achievement> earnedAchievements = new ArrayList<Achievement>();

    public AchievementSystem(){
        unearnedAchievements.add(new FirstKill());
        unearnedAchievements.add(new SpendTenCurrency());
    }

    public void notify(PlayerActivity data){
        for (Achievement achievement : unearnedAchievements){
            boolean earned = achievement.checkEarned(data);
            achievement.setEarned(earned);
            if (earned) earnedAchievements.add(achievement);
            System.out.println("Achievement Unlocked! Type 'achievements' to view.");
        }
        unearnedAchievements.removeIf(Achievement::isEarned);
    }

    public List<Achievement> getEarnedAchievements() { return earnedAchievements; }

}
