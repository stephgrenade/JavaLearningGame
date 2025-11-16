import java.util.*;
import java.time.LocalTime;

/**
 * Handles gamification logic including achievements, rewards, and progression
 */
public class GamificationEngine {
    private UserProgress userProgress;
    private Map<String, Achievement> allAchievements;
    private List<AchievementChecker> achievementCheckers;
    
    public GamificationEngine(UserProgress userProgress) {
        this.userProgress = userProgress;
        this.allAchievements = new HashMap<>();
        this.achievementCheckers = new ArrayList<>();
        
        initializeAchievements();
        initializeAchievementCheckers();
    }
    
    private void initializeAchievements() {
        Achievement[] achievements = Achievement.AchievementFactory.getAllAchievements();
        for (Achievement achievement : achievements) {
            allAchievements.put(achievement.getId(), achievement);
        }
    }
    
    private void initializeAchievementCheckers() {
        // Chapter completion checkers
        achievementCheckers.add(new ChapterAchievementChecker());
        
        // Practice problem checkers
        achievementCheckers.add(new PracticeAchievementChecker());
        
        // Accuracy checkers
        achievementCheckers.add(new AccuracyAchievementChecker());
        
        // Streak checkers
        achievementCheckers.add(new StreakAchievementChecker());
        
        // Level checkers
        achievementCheckers.add(new LevelAchievementChecker());
        
        // Special checkers
        achievementCheckers.add(new SpecialAchievementChecker());
    }
    
    /**
     * Check all achievements and unlock any that are earned
     */
    public List<Achievement> checkAchievements() {
        List<Achievement> newlyUnlocked = new ArrayList<>();
        
        for (AchievementChecker checker : achievementCheckers) {
            List<String> unlockedIds = checker.check(userProgress);
            for (String id : unlockedIds) {
                Achievement achievement = allAchievements.get(id);
                if (achievement != null && !achievement.isUnlocked()) {
                    achievement.unlock();
                    userProgress.unlockAchievement(achievement);
                    newlyUnlocked.add(achievement);
                }
            }
        }
        
        return newlyUnlocked;
    }
    
    /**
     * Award XP for completing an action
     */
    public void awardXP(int amount, String reason) {
        userProgress.addXP(amount);
        System.out.println("Earned " + amount + " XP for: " + reason);
    }
    
    /**
     * Award skill points for a specific skill
     */
    public void awardSkillPoints(String skill, int points) {
        userProgress.addSkillPoints(skill, points);
        System.out.println("Earned " + points + " points in " + skill);
    }
    
    /**
     * Calculate level based on XP (delegated to UserProgress)
     */
    public int calculateLevel(int xp) {
        // This is handled by UserProgress now
        return userProgress.getLevel();
    }
    
    /**
     * Get all achievements
     */
    public Collection<Achievement> getAllAchievements() {
        return allAchievements.values();
    }
    
    /**
     * Get locked achievements
     */
    public List<Achievement> getLockedAchievements() {
        List<Achievement> locked = new ArrayList<>();
        for (Achievement achievement : allAchievements.values()) {
            if (!achievement.isUnlocked()) {
                locked.add(achievement);
            }
        }
        return locked;
    }
    
    // Inner classes for achievement checking
    
    interface AchievementChecker {
        List<String> check(UserProgress progress);
    }
    
    class ChapterAchievementChecker implements AchievementChecker {
        @Override
        public List<String> check(UserProgress progress) {
            List<String> unlocked = new ArrayList<>();
            int completedCount = progress.getCompletedChapters().size();
            
            if (completedCount >= 1) unlocked.add("first_chapter");
            if (completedCount >= 5) unlocked.add("chapter_5");
            if (completedCount >= 10) unlocked.add("chapter_10");
            if (completedCount >= 17) unlocked.add("all_chapters"); // All 17 chapters
            
            return unlocked;
        }
    }
    
    class PracticeAchievementChecker implements AchievementChecker {
        @Override
        public List<String> check(UserProgress progress) {
            List<String> unlocked = new ArrayList<>();
            int problemCount = progress.getTotalPracticeProblems();
            
            if (problemCount >= 1) unlocked.add("first_practice");
            if (problemCount >= 10) unlocked.add("practice_10");
            if (problemCount >= 50) unlocked.add("practice_50");
            if (problemCount >= 100) unlocked.add("practice_100");
            
            return unlocked;
        }
    }
    
    class AccuracyAchievementChecker implements AchievementChecker {
        @Override
        public List<String> check(UserProgress progress) {
            List<String> unlocked = new ArrayList<>();
            
            if (progress.getTotalPracticeProblems() >= 20) {
                double accuracy = progress.getAccuracy();
                if (accuracy >= 80) unlocked.add("accuracy_80");
                if (accuracy >= 90) unlocked.add("accuracy_90");
            }
            
            // Check for perfect streak (would need tracking in UserProgress)
            // For now, this is simplified
            
            return unlocked;
        }
    }
    
    class StreakAchievementChecker implements AchievementChecker {
        @Override
        public List<String> check(UserProgress progress) {
            List<String> unlocked = new ArrayList<>();
            int streak = progress.getDailyStreak();
            
            if (streak >= 3) unlocked.add("streak_3");
            if (streak >= 7) unlocked.add("streak_7");
            if (streak >= 30) unlocked.add("streak_30");
            if (streak >= 100) unlocked.add("streak_100");
            
            return unlocked;
        }
    }
    
    class LevelAchievementChecker implements AchievementChecker {
        @Override
        public List<String> check(UserProgress progress) {
            List<String> unlocked = new ArrayList<>();
            int level = progress.getLevel();
            
            if (level >= 5) unlocked.add("level_5");
            if (level >= 10) unlocked.add("level_10");
            if (level >= 20) unlocked.add("level_20");
            if (level >= 50) unlocked.add("level_50");
            
            return unlocked;
        }
    }
    
    class SpecialAchievementChecker implements AchievementChecker {
        @Override
        public List<String> check(UserProgress progress) {
            List<String> unlocked = new ArrayList<>();
            
            // Check time-based achievements
            LocalTime now = LocalTime.now();
            if (now.isAfter(LocalTime.MIDNIGHT) && now.isBefore(LocalTime.of(6, 0))) {
                unlocked.add("night_owl");
            }
            if (now.isBefore(LocalTime.of(6, 0))) {
                unlocked.add("early_bird");
            }
            
            // Topic mastery achievements (simplified - would need more tracking)
            Map<String, Integer> skillPoints = progress.getSkillPoints();
            if (skillPoints.getOrDefault("Object-Oriented Programming", 0) >= 100) {
                unlocked.add("oop_master");
            }
            if (skillPoints.getOrDefault("Exception Handling", 0) >= 100) {
                unlocked.add("exception_handler");
            }
            if (skillPoints.getOrDefault("JavaFX GUI", 0) >= 100) {
                unlocked.add("gui_builder");
            }
            if (skillPoints.getOrDefault("Data Structures", 0) >= 100) {
                unlocked.add("data_structures");
            }
            
            return unlocked;
        }
    }
    
    /**
     * Generate a daily challenge based on completed chapters
     */
    public Challenge generateDailyChallenge() {
        Random random = new Random();
        Set<Integer> completed = userProgress.getCompletedChapters();
        
        if (completed.isEmpty()) {
            return new Challenge("Getting Started", 
                "Complete your first chapter!", 50);
        }
        
        // Pick a random completed chapter
        List<Integer> completedList = new ArrayList<>(completed);
        int randomChapter = completedList.get(random.nextInt(completedList.size()));
        
        return new Challenge(
            "Chapter " + randomChapter + " Review",
            "Answer 5 questions from Chapter " + randomChapter,
            100
        );
    }
    
    /**
     * Inner class representing a daily challenge
     */
    public static class Challenge {
        private String title;
        private String description;
        private int xpReward;
        private boolean completed;
        
        public Challenge(String title, String description, int xpReward) {
            this.title = title;
            this.description = description;
            this.xpReward = xpReward;
            this.completed = false;
        }
        
        public void complete() { this.completed = true; }
        
        public String getTitle() { return title; }
        public String getDescription() { return description; }
        public int getXpReward() { return xpReward; }
        public boolean isCompleted() { return completed; }
    }
    
    /**
     * Get skill tree data for visualization
     */
    public Map<String, SkillNode> getSkillTree() {
        Map<String, SkillNode> skillTree = new HashMap<>();
        
        Map<String, Integer> skillPoints = userProgress.getSkillPoints();
        
        // Define skill nodes
        skillTree.put("fundamentals", new SkillNode("Fundamentals", 
            skillPoints.getOrDefault("Fundamentals", 0), 100, "Chapters 1-5"));
        
        skillTree.put("oop", new SkillNode("Object-Oriented Programming", 
            skillPoints.getOrDefault("Object-Oriented Programming", 0), 100, "Chapters 9-11"));
        
        skillTree.put("data_structures", new SkillNode("Data Structures", 
            skillPoints.getOrDefault("Data Structures", 0), 100, "Chapters 7-8, 11"));
        
        skillTree.put("exception_handling", new SkillNode("Exception Handling", 
            skillPoints.getOrDefault("Exception Handling", 0), 100, "Chapter 12"));
        
        skillTree.put("file_io", new SkillNode("File I/O", 
            skillPoints.getOrDefault("File I/O", 0), 100, "Chapter 12"));
        
        skillTree.put("abstract_interfaces", new SkillNode("Abstract Classes & Interfaces", 
            skillPoints.getOrDefault("Abstract Classes & Interfaces", 0), 100, "Chapter 13"));
        
        skillTree.put("javafx", new SkillNode("JavaFX GUI", 
            skillPoints.getOrDefault("JavaFX GUI", 0), 100, "Chapters 14-16"));
        
        skillTree.put("recursion", new SkillNode("Recursion", 
            skillPoints.getOrDefault("Recursion", 0), 100, "Chapter 18"));
        
        skillTree.put("generics", new SkillNode("Generics", 
            skillPoints.getOrDefault("Generics", 0), 100, "Chapter 19"));
        
        return skillTree;
    }
    
    /**
     * Represents a node in the skill tree
     */
    public static class SkillNode {
        private String name;
        private int currentPoints;
        private int maxPoints;
        private String chapters;
        private boolean unlocked;
        
        public SkillNode(String name, int currentPoints, int maxPoints, String chapters) {
            this.name = name;
            this.currentPoints = currentPoints;
            this.maxPoints = maxPoints;
            this.chapters = chapters;
            this.unlocked = currentPoints > 0;
        }
        
        public String getName() { return name; }
        public int getCurrentPoints() { return currentPoints; }
        public int getMaxPoints() { return maxPoints; }
        public String getChapters() { return chapters; }
        public boolean isUnlocked() { return unlocked; }
        public double getProgress() { return (double)currentPoints / maxPoints; }
    }
}
