package Admin;

import java.util.Date;

public class Achievement {
    private String achievementDescription;
    private Date achievementDate;
    private String achievementId;
    // Getters and Setters
    public String getAchievementDescription() {
        return achievementDescription;
    }
    public void setAchievementId(String str) {
    	achievementId = str;
    }
    public String getAchievementId() {
    	return achievementId;
    }
    public void setAchievementDescription(String achievementDescription) {
        this.achievementDescription = achievementDescription;
    }

    public Date getAchievementDate() {
        return achievementDate;
    }

    public void setAchievementDate(Date achievementDate) {
        this.achievementDate = achievementDate;
    }
}
