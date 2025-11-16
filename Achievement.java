import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * Represents an achievement that can be unlocked by the user
 */
public class Achievement implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String id;
    private String name;
    private String description;
    private String icon;
    private int xpReward;
    private AchievementTier tier;
    private LocalDateTime unlockedDate;
    private boolean unlocked;
    
    public enum AchievementTier {
        BRONZE(10),
        SILVER(25),
        GOLD(50),
        PLATINUM(100),
        DIAMOND(200);
        
        private final int baseXP;
        
        AchievementTier(int baseXP) {
            this.baseXP = baseXP;
        }
        
        public int getBaseXP() {
            return baseXP;
        }
    }
    
    public Achievement(String id, String name, String description, 
                       String icon, AchievementTier tier) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.icon = icon;
        this.tier = tier;
        this.xpReward = tier.getBaseXP();
        this.unlocked = false;
    }
    
    public void unlock() {
        if (!unlocked) {
            this.unlocked = true;
            this.unlockedDate = LocalDateTime.now();
        }
    }
    
    // Getters
    public String getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public String getIcon() { return icon; }
    public int getXpReward() { return xpReward; }
    public AchievementTier getTier() { return tier; }
    public LocalDateTime getUnlockedDate() { return unlockedDate; }
    public boolean isUnlocked() { return unlocked; }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Achievement)) return false;
        Achievement other = (Achievement) obj;
        return id.equals(other.id);
    }
    
    @Override
    public int hashCode() {
        return id.hashCode();
    }
    
    /**
     * Factory class for creating predefined achievements
     */
    public static class AchievementFactory {
        
        public static Achievement[] getAllAchievements() {
            return new Achievement[] {
                // Chapter completion achievements
                createAchievement("first_chapter", "Getting Started", 
                    "Complete your first chapter", "🎯", AchievementTier.BRONZE),
                createAchievement("chapter_5", "Foundation Builder", 
                    "Complete Chapter 5", "🏗️", AchievementTier.SILVER),
                createAchievement("chapter_10", "Double Digits", 
                    "Complete Chapter 10", "🔟", AchievementTier.GOLD),
                createAchievement("all_chapters", "Course Master", 
                    "Complete all chapters", "👑", AchievementTier.DIAMOND),
                
                // Practice achievements
                createAchievement("first_practice", "First Steps", 
                    "Complete your first practice problem", "👣", AchievementTier.BRONZE),
                createAchievement("practice_10", "Dedicated Learner", 
                    "Complete 10 practice problems", "📝", AchievementTier.SILVER),
                createAchievement("practice_50", "Practice Makes Perfect", 
                    "Complete 50 practice problems", "💯", AchievementTier.GOLD),
                createAchievement("practice_100", "Centurion", 
                    "Complete 100 practice problems", "⚔️", AchievementTier.PLATINUM),
                
                // Accuracy achievements
                createAchievement("accuracy_80", "Sharp Mind", 
                    "Achieve 80% accuracy over 20 problems", "🎯", AchievementTier.SILVER),
                createAchievement("accuracy_90", "Near Perfection", 
                    "Achieve 90% accuracy over 20 problems", "⭐", AchievementTier.GOLD),
                createAchievement("perfect_10", "Flawless Victory", 
                    "Get 10 correct answers in a row", "✨", AchievementTier.PLATINUM),
                
                // Streak achievements
                createAchievement("streak_3", "Momentum", 
                    "Maintain a 3-day streak", "🔥", AchievementTier.BRONZE),
                createAchievement("streak_7", "Week Warrior", 
                    "Maintain a 7-day streak", "📅", AchievementTier.SILVER),
                createAchievement("streak_30", "Dedicated Scholar", 
                    "Maintain a 30-day streak", "🌟", AchievementTier.GOLD),
                createAchievement("streak_100", "Unstoppable", 
                    "Maintain a 100-day streak", "💎", AchievementTier.DIAMOND),
                
                // Level achievements
                createAchievement("level_5", "Novice Graduate", 
                    "Reach level 5", "🥉", AchievementTier.BRONZE),
                createAchievement("level_10", "Intermediate Coder", 
                    "Reach level 10", "🥈", AchievementTier.SILVER),
                createAchievement("level_20", "Advanced Programmer", 
                    "Reach level 20", "🥇", AchievementTier.GOLD),
                createAchievement("level_50", "Java Master", 
                    "Reach level 50", "🏆", AchievementTier.DIAMOND),
                
                // Topic-specific achievements
                createAchievement("oop_master", "OOP Champion", 
                    "Master Object-Oriented Programming concepts", "🎭", AchievementTier.GOLD),
                createAchievement("exception_handler", "Exception Handler", 
                    "Master exception handling", "⚠️", AchievementTier.SILVER),
                createAchievement("gui_builder", "GUI Architect", 
                    "Master JavaFX GUI development", "🖼️", AchievementTier.GOLD),
                createAchievement("data_structures", "Data Structure Wizard", 
                    "Master all data structure topics", "📊", AchievementTier.PLATINUM),
                
                // Special achievements
                createAchievement("night_owl", "Night Owl", 
                    "Complete a study session after midnight", "🦉", AchievementTier.BRONZE),
                createAchievement("early_bird", "Early Bird", 
                    "Complete a study session before 6 AM", "🐦", AchievementTier.BRONZE),
                createAchievement("speed_demon", "Speed Demon", 
                    "Complete a quiz in under 5 minutes with 100% accuracy", "⚡", AchievementTier.GOLD),
                createAchievement("comeback", "Comeback Kid", 
                    "Return to studying after a 7+ day break", "🔄", AchievementTier.SILVER)
            };
        }
        
        private static Achievement createAchievement(String id, String name, 
                                                    String description, String icon, 
                                                    AchievementTier tier) {
            return new Achievement(id, name, description, icon, tier);
        }
    }
}
