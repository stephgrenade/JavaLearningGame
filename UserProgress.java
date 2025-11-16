import java.time.LocalDate;
import java.util.*;
import java.io.*;

/**
 * Tracks user's progress through the Java course
 * Handles XP, levels, completed chapters, and daily streaks
 */
public class UserProgress implements Serializable {
    private static final long serialVersionUID = 1L;
    
    // Experience and Leveling
    private int xp;
    private int level;
    private static final int BASE_XP_PER_LEVEL = 100;
    private static final double LEVEL_MULTIPLIER = 1.5;
    
    // Progress tracking
    private Set<Integer> completedChapters;
    private Set<Integer> currentChapters;
    private Map<String, Boolean> completedTopics; // topic ID -> completed
    private Map<String, Integer> topicScores; // topic ID -> score
    
    // Gamification
    private List<Achievement> unlockedAchievements;
    private int dailyStreak;
    private LocalDate lastActivityDate;
    private int totalPracticeProblems;
    private int correctAnswers;
    private Map<String, Integer> skillPoints; // skill name -> points
    
    // Stats
    private int totalStudyTime; // in minutes
    private Map<Integer, Integer> chapterScores; // chapter -> percentage
    
    public UserProgress() {
        this.xp = 0;
        this.level = 1;
        this.completedChapters = new HashSet<>();
        this.currentChapters = new HashSet<>();
        this.completedTopics = new HashMap<>();
        this.topicScores = new HashMap<>();
        this.unlockedAchievements = new ArrayList<>();
        this.dailyStreak = 0;
        this.lastActivityDate = LocalDate.now();
        this.totalPracticeProblems = 0;
        this.correctAnswers = 0;
        this.skillPoints = new HashMap<>();
        this.totalStudyTime = 0;
        this.chapterScores = new HashMap<>();
        
        // Initialize based on Stephanie's current progress
        initializeCurrentProgress();
    }
    
    /**
     * Initialize user's current progress (Chapters 1-13 complete, working on 14-15)
     */
    private void initializeCurrentProgress() {
        // Chapters 1-13 completed
        for (int i = 1; i <= 13; i++) {
            completedChapters.add(i);
            chapterScores.put(i, 100); // Assume 100% on completed chapters
        }
        
        // Currently working on 14 and 15
        currentChapters.add(14);
        currentChapters.add(15);
        
        // Grant XP for completed chapters (100 XP per chapter)
        this.xp = 1300; // 13 chapters * 100 XP
        this.level = calculateLevel(this.xp);
        
        // Initialize skill points based on completed chapters
        initializeSkillPoints();
    }
    
    private void initializeSkillPoints() {
        skillPoints.put("Fundamentals", 100);
        skillPoints.put("Object-Oriented Programming", 80);
        skillPoints.put("Data Structures", 60);
        skillPoints.put("Exception Handling", 40);
        skillPoints.put("File I/O", 30);
        skillPoints.put("Abstract Classes & Interfaces", 50);
        skillPoints.put("JavaFX GUI", 10); // Just starting
    }
    
    // XP and Leveling Methods
    public void addXP(int amount) {
        int oldLevel = this.level;
        this.xp += amount;
        this.level = calculateLevel(this.xp);
        
        if (this.level > oldLevel) {
            // Level up! (can trigger achievement or notification)
            System.out.println("🎉 LEVEL UP! You are now level " + this.level);
        }
    }
    
    private int calculateLevel(int xp) {
        int level = 1;
        int xpNeeded = 0;
        
        while (xp >= xpNeeded) {
            xpNeeded += (int)(BASE_XP_PER_LEVEL * Math.pow(LEVEL_MULTIPLIER, level - 1));
            if (xp >= xpNeeded) {
                level++;
            }
        }
        
        return level;
    }
    
    public int getXPForNextLevel() {
        int xpForCurrentLevel = 0;
        for (int i = 1; i < level; i++) {
            xpForCurrentLevel += (int)(BASE_XP_PER_LEVEL * Math.pow(LEVEL_MULTIPLIER, i - 1));
        }
        int xpForNextLevel = xpForCurrentLevel + 
            (int)(BASE_XP_PER_LEVEL * Math.pow(LEVEL_MULTIPLIER, level - 1));
        return xpForNextLevel;
    }
    
    public double getXPProgress() {
        int xpForCurrentLevel = 0;
        for (int i = 1; i < level; i++) {
            xpForCurrentLevel += (int)(BASE_XP_PER_LEVEL * Math.pow(LEVEL_MULTIPLIER, i - 1));
        }
        int xpInCurrentLevel = xp - xpForCurrentLevel;
        int xpNeededForLevel = (int)(BASE_XP_PER_LEVEL * Math.pow(LEVEL_MULTIPLIER, level - 1));
        return (double)xpInCurrentLevel / xpNeededForLevel;
    }
    
    // Progress tracking methods
    public void completeChapter(int chapterNumber, int score) {
        if (!completedChapters.contains(chapterNumber)) {
            completedChapters.add(chapterNumber);
            currentChapters.remove(chapterNumber);
            chapterScores.put(chapterNumber, score);
            addXP(100); // Base XP for completing a chapter
            
            // Bonus XP for high scores
            if (score >= 90) {
                addXP(50);
            } else if (score >= 80) {
                addXP(25);
            }
        }
    }
    
    public void completeTopic(String topicId, int score) {
        completedTopics.put(topicId, true);
        topicScores.put(topicId, score);
        addXP(20); // XP for completing a topic
    }
    
    public void addSkillPoints(String skill, int points) {
        skillPoints.merge(skill, points, Integer::sum);
    }
    
    // Daily streak methods
    public void recordActivity() {
        LocalDate today = LocalDate.now();
        
        if (lastActivityDate == null) {
            dailyStreak = 1;
        } else if (lastActivityDate.equals(today)) {
            // Already recorded today
            return;
        } else if (lastActivityDate.plusDays(1).equals(today)) {
            // Consecutive day
            dailyStreak++;
        } else {
            // Streak broken
            dailyStreak = 1;
        }
        
        lastActivityDate = today;
        
        // Award streak bonuses
        if (dailyStreak % 7 == 0) {
            addXP(100); // Weekly streak bonus
        }
    }
    
    // Achievement methods
    public void unlockAchievement(Achievement achievement) {
        if (!unlockedAchievements.contains(achievement)) {
            unlockedAchievements.add(achievement);
            addXP(achievement.getXpReward());
        }
    }
    
    public List<Achievement> getRecentAchievements() {
        int count = Math.min(5, unlockedAchievements.size());
        return unlockedAchievements.subList(
            Math.max(0, unlockedAchievements.size() - count), 
            unlockedAchievements.size()
        );
    }
    
    // Practice problem tracking
    public void recordPracticeAttempt(boolean correct) {
        totalPracticeProblems++;
        if (correct) {
            correctAnswers++;
            addXP(10);
        } else {
            addXP(2); // Small XP for trying
        }
    }
    
    public double getAccuracy() {
        if (totalPracticeProblems == 0) return 0.0;
        return (double)correctAnswers / totalPracticeProblems * 100;
    }
    
    // Getters
    public int getXP() { return xp; }
    public int getLevel() { return level; }
    public Set<Integer> getCompletedChapters() { return completedChapters; }
    public Set<Integer> getCurrentChapters() { return currentChapters; }
    public Map<String, Boolean> getCompletedTopics() { return completedTopics; }
    public Map<String, Integer> getTopicScores() { return topicScores; }
    public List<Achievement> getUnlockedAchievements() { return unlockedAchievements; }
    public int getDailyStreak() { return dailyStreak; }
    public int getTotalPracticeProblems() { return totalPracticeProblems; }
    public int getCorrectAnswers() { return correctAnswers; }
    public Map<String, Integer> getSkillPoints() { return skillPoints; }
    public int getTotalStudyTime() { return totalStudyTime; }
    public Map<Integer, Integer> getChapterScores() { return chapterScores; }
    
    public void addStudyTime(int minutes) {
        this.totalStudyTime += minutes;
        addXP(minutes / 10); // 1 XP per 10 minutes
    }
    
    // Save/Load methods
    public void save(String filename) {
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(filename))) {
            oos.writeObject(this);
            System.out.println("Progress saved successfully!");
        } catch (IOException e) {
            System.err.println("Error saving progress: " + e.getMessage());
        }
    }
    
    public static UserProgress load(String filename) {
        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(filename))) {
            return (UserProgress) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading progress: " + e.getMessage());
            return new UserProgress(); // Return new progress if load fails
        }
    }
}
