/**
 * Demonstration of Java Learning Quest Components
 * This file shows how to use various features and extend the application
 */
public class Demo {
    
    public static void main(String[] args) {
        System.out.println("===== Java Learning Quest - Component Demo =====\n");
        
        // Demo 1: User Progress System
        demoUserProgress();
        
        // Demo 2: UML Generation
        demoUMLGeneration();
        
        // Demo 3: Course Content
        demoCourseContent();
        
        // Demo 4: Gamification
        demoGamification();
        
        // Demo 5: Class Dictionary
        demoClassDictionary();
    }
    
    /**
     * Demo 1: User Progress System
     */
    private static void demoUserProgress() {
        System.out.println("=== Demo 1: User Progress System ===");
        
        UserProgress progress = new UserProgress();
        
        System.out.println("Initial State:");
        System.out.println("  Level: " + progress.getLevel());
        System.out.println("  XP: " + progress.getXP());
        System.out.println("  Completed Chapters: " + progress.getCompletedChapters().size());
        System.out.println("  Current Chapters: " + progress.getCurrentChapters());
        
        // Add some XP
        progress.addXP(150);
        System.out.println("\nAfter adding 150 XP:");
        System.out.println("  Level: " + progress.getLevel());
        System.out.println("  XP: " + progress.getXP());
        System.out.println("  Progress to next level: " + 
            String.format("%.1f%%", progress.getXPProgress() * 100));
        
        // Record practice attempt
        progress.recordPracticeAttempt(true);
        progress.recordPracticeAttempt(true);
        progress.recordPracticeAttempt(false);
        
        System.out.println("\nPractice Stats:");
        System.out.println("  Total Problems: " + progress.getTotalPracticeProblems());
        System.out.println("  Correct Answers: " + progress.getCorrectAnswers());
        System.out.println("  Accuracy: " + String.format("%.1f%%", progress.getAccuracy()));
        
        System.out.println();
    }
    
    /**
     * Demo 2: UML Generation
     */
    private static void demoUMLGeneration() {
        System.out.println("=== Demo 2: UML Generation ===");
        
        // Create a sample class definition
        ClassDefinition studentClass = UMLGenerator.createSampleClass();
        
        System.out.println("Generated UML Diagram:");
        System.out.println(studentClass.generateTextUML());
        
        System.out.println("\nClass Details:");
        System.out.println("  Name: " + studentClass.getClassName());
        System.out.println("  Package: " + studentClass.getPackageName());
        System.out.println("  Superclass: " + studentClass.getSuperclass());
        System.out.println("  Interfaces: " + studentClass.getInterfaces());
        System.out.println("  Fields: " + studentClass.getFields().size());
        System.out.println("  Methods: " + studentClass.getMethods().size());
        
        System.out.println("\nKey Points:");
        for (String point : studentClass.getKeyPoints()) {
            System.out.println("  • " + point);
        }
        
        System.out.println();
    }
    
    /**
     * Demo 3: Course Content
     */
    private static void demoCourseContent() {
        System.out.println("=== Demo 3: Course Content ===");
        
        CourseContent content = new CourseContent();
        
        System.out.println("Total Chapters: " + content.getAllChapters().size());
        
        // Show Chapter 14 (currently working on)
        Chapter ch14 = content.getChapter(14);
        if (ch14 != null) {
            System.out.println("\nCurrent Chapter: " + ch14.getFullTitle());
            System.out.println("Key Concepts:");
            for (String concept : ch14.getKeyConcepts()) {
                System.out.println("  • " + concept);
            }
        }
        
        // Show completed chapters
        Set<Integer> completed = new HashSet<>();
        for (int i = 1; i <= 13; i++) completed.add(i);
        
        System.out.println("\nCompleted Chapters: " + completed.size());
        
        System.out.println();
    }
    
    /**
     * Demo 4: Gamification System
     */
    private static void demoGamification() {
        System.out.println("=== Demo 4: Gamification System ===");
        
        UserProgress progress = new UserProgress();
        GamificationEngine engine = new GamificationEngine(progress);
        
        // Check for unlocked achievements
        List<Achievement> newAchievements = engine.checkAchievements();
        
        System.out.println("Checking achievements...");
        if (!newAchievements.isEmpty()) {
            System.out.println("New achievements unlocked:");
            for (Achievement achievement : newAchievements) {
                System.out.println("  🏆 " + achievement.getName() + 
                    " (+" + achievement.getXpReward() + " XP)");
            }
        }
        
        // Show all achievements
        System.out.println("\nTotal Achievements: " + engine.getAllAchievements().size());
        System.out.println("Locked Achievements: " + engine.getLockedAchievements().size());
        
        // Show skill tree
        System.out.println("\nSkill Tree Progress:");
        Map<String, GamificationEngine.SkillNode> skillTree = engine.getSkillTree();
        for (GamificationEngine.SkillNode node : skillTree.values()) {
            String status = node.isUnlocked() ? "✓" : "🔒";
            System.out.println(String.format("  %s %s: %d/%d (%.0f%%)", 
                status, node.getName(), node.getCurrentPoints(), 
                node.getMaxPoints(), node.getProgress() * 100));
        }
        
        // Generate daily challenge
        GamificationEngine.Challenge challenge = engine.generateDailyChallenge();
        System.out.println("\nDaily Challenge:");
        System.out.println("  " + challenge.getTitle());
        System.out.println("  " + challenge.getDescription());
        System.out.println("  Reward: " + challenge.getXpReward() + " XP");
        
        System.out.println();
    }
    
    /**
     * Demo 5: Class Dictionary
     */
    private static void demoClassDictionary() {
        System.out.println("=== Demo 5: Class Dictionary ===");
        
        // Create and add a sample class
        ClassDefinition arrayListDef = new ClassDefinition("ArrayList", 
            "Resizable array implementation of the List interface");
        
        arrayListDef.setPackageName("java.util");
        arrayListDef.addInterface("List<E>");
        arrayListDef.setChapterIntroduced(11);
        
        // Add methods
        ClassDefinition.Method add = new ClassDefinition.Method("public", "boolean", "add");
        add.addParameter("E", "element");
        add.description = "Appends the specified element to the end of this list";
        arrayListDef.addMethod(add);
        
        ClassDefinition.Method get = new ClassDefinition.Method("public", "E", "get");
        get.addParameter("int", "index");
        get.description = "Returns the element at the specified position";
        arrayListDef.addMethod(get);
        
        ClassDefinition.Method size = new ClassDefinition.Method("public", "int", "size");
        size.description = "Returns the number of elements in this list";
        arrayListDef.addMethod(size);
        
        // Add key points
        arrayListDef.addKeyPoint("Dynamic resizing - grows automatically as needed");
        arrayListDef.addKeyPoint("Index-based access - O(1) time complexity");
        arrayListDef.addKeyPoint("Not synchronized - not thread-safe by default");
        
        // Add best practices
        arrayListDef.addBestPractice("Initialize with capacity if size is known: new ArrayList<>(100)");
        arrayListDef.addBestPractice("Use generics to ensure type safety: ArrayList<String>");
        arrayListDef.addBestPractice("Consider LinkedList for frequent insertions/deletions");
        
        // Add common mistakes
        arrayListDef.addCommonMistake("Modifying list while iterating (causes ConcurrentModificationException)");
        arrayListDef.addCommonMistake("Using raw types instead of generics");
        
        System.out.println("Class: " + arrayListDef.getClassName());
        System.out.println("Package: " + arrayListDef.getPackageName());
        System.out.println("Introduced in: Chapter " + arrayListDef.getChapterIntroduced());
        
        System.out.println("\nMethods:");
        for (ClassDefinition.Method method : arrayListDef.getMethods()) {
            System.out.println("  " + method.getSignature());
            if (method.description != null) {
                System.out.println("    → " + method.description);
            }
        }
        
        System.out.println("\nKey Points:");
        for (String point : arrayListDef.getKeyPoints()) {
            System.out.println("  ✓ " + point);
        }
        
        System.out.println("\nBest Practices:");
        for (String practice : arrayListDef.getBestPractices()) {
            System.out.println("  💡 " + practice);
        }
        
        System.out.println("\nCommon Mistakes:");
        for (String mistake : arrayListDef.getCommonMistakes()) {
            System.out.println("  ⚠️  " + mistake);
        }
        
        System.out.println();
    }
}
