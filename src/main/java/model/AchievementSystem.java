package model;


import model.achievements.Achievement;
import model.achievements.SpendTenCurrency;
import model.achievements.FirstKill;

import java.util.ArrayList;
import java.util.List;

public class AchievementSystem  {

    List<Achievement> achieves = new ArrayList<Achievement>();

    public AchievementSystem(){
        achieves.add(new FirstKill());
        achieves.add(new SpendTenCurrency());
    }

    public void notify(PlayerActivity data){
        for (Achievement achievement : achieves){
            boolean earned = achievement.checkEarned(data);
            achievement.setEarned(earned);
            if (earned) {
                System.out.println("Achievement Unlocked! Type 'achievements' to view.");
            }
        }
    }

    public List<Achievement> getEarnedAchievements() { return achieves; }

}
