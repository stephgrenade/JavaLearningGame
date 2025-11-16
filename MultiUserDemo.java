/**
 * Demonstration of Multi-User System
 * Shows how to use UserManager programmatically
 */
public class MultiUserDemo {
    
    public static void main(String[] args) {
        System.out.println("=== Multi-User System Demo ===\n");
        
        // Initialize user manager
        UserManager userManager = new UserManager();
        
        System.out.println("Initial users: " + userManager.getUserCount());
        System.out.println();
        
        // Demo 1: Create users
        demoCreateUsers(userManager);
        
        // Demo 2: List users
        demoListUsers(userManager);
        
        // Demo 3: Select user and view progress
        demoSelectUser(userManager);
        
        // Demo 4: User management
        demoUserManagement(userManager);
        
        // Demo 5: Statistics
        demoStatistics(userManager);
    }
    
    /**
     * Demo 1: Creating Users
     */
    private static void demoCreateUsers(UserManager userManager) {
        System.out.println("=== Demo 1: Creating Users ===\n");
        
        // Create first user
        System.out.println("Creating user 'stephanie'...");
        boolean created1 = userManager.createUser("stephanie", "Stephanie");
        System.out.println("Result: " + (created1 ? "Success!" : "Failed"));
        System.out.println();
        
        // Create second user
        System.out.println("Creating user 'dahlia'...");
        boolean created2 = userManager.createUser("dahlia", "Dahlia");
        System.out.println("Result: " + (created2 ? "Success!" : "Failed"));
        System.out.println();
        
        // Try to create duplicate (should fail)
        System.out.println("Trying to create duplicate 'stephanie'...");
        boolean created3 = userManager.createUser("stephanie", "Stephanie Again");
        System.out.println("Result: " + (created3 ? "Success!" : "Failed (as expected)"));
        System.out.println();
        
        // Create user with spaces in username
        System.out.println("Creating user 'John Smith'...");
        boolean created4 = userManager.createUser("John Smith", "John");
        System.out.println("Result: " + (created4 ? "Success! (username: john_smith)" : "Failed"));
        System.out.println();
        
        System.out.println("Total users now: " + userManager.getUserCount());
        System.out.println();
    }
    
    /**
     * Demo 2: Listing Users
     */
    private static void demoListUsers(UserManager userManager) {
        System.out.println("=== Demo 2: Listing All Users ===\n");
        
        java.util.List<UserManager.UserProfile> users = userManager.getAllUsers();
        
        System.out.println("Found " + users.size() + " users:");
        System.out.println();
        
        for (UserManager.UserProfile profile : users) {
            System.out.println("Username: " + profile.getUsername());
            System.out.println("Display Name: " + profile.getDisplayName());
            System.out.println("Created: " + profile.getCreatedDate());
            System.out.println("Last Access: " + profile.getLastAccessDate());
            System.out.println("Progress File: " + profile.getProgressFilePath());
            System.out.println("---");
        }
        System.out.println();
    }
    
    /**
     * Demo 3: Selecting a User
     */
    private static void demoSelectUser(UserManager userManager) {
        System.out.println("=== Demo 3: Selecting User and Loading Progress ===\n");
        
        // Select first user
        System.out.println("Selecting user 'stephanie'...");
        UserProgress stephanieProgress = userManager.selectUser("stephanie");
        
        if (stephanieProgress != null) {
            System.out.println("✓ Successfully loaded stephanie's progress");
            System.out.println("  Level: " + stephanieProgress.getLevel());
            System.out.println("  XP: " + stephanieProgress.getXP());
            System.out.println("  Completed Chapters: " + stephanieProgress.getCompletedChapters().size());
            System.out.println("  Current Chapters: " + stephanieProgress.getCurrentChapters());
            System.out.println("  Daily Streak: " + stephanieProgress.getDailyStreak());
            System.out.println();
            
            // Simulate some activity
            System.out.println("Simulating activity for Stephanie...");
            stephanieProgress.addXP(50);
            stephanieProgress.recordActivity();
            System.out.println("  New XP: " + stephanieProgress.getXP());
            System.out.println("  New Level: " + stephanieProgress.getLevel());
            
            // Save progress
            userManager.saveCurrentUserProgress(stephanieProgress);
            System.out.println("✓ Progress saved");
            System.out.println();
        }
        
        // Select second user
        System.out.println("Switching to user 'dahlia'...");
        UserProgress dahliaProgress = userManager.selectUser("dahlia");
        
        if (dahliaProgress != null) {
            System.out.println("✓ Successfully loaded dahlia's progress");
            System.out.println("  Level: " + dahliaProgress.getLevel());
            System.out.println("  XP: " + dahliaProgress.getXP());
            System.out.println("  Completed Chapters: " + dahliaProgress.getCompletedChapters().size());
            System.out.println();
        }
        
        // Try to select non-existent user
        System.out.println("Trying to select non-existent user 'bob'...");
        UserProgress bobProgress = userManager.selectUser("bob");
        System.out.println("Result: " + (bobProgress == null ? "Failed (as expected)" : "Success?"));
        System.out.println();
    }
    
    /**
     * Demo 4: User Management
     */
    private static void demoUserManagement(UserManager userManager) {
        System.out.println("=== Demo 4: User Management ===\n");
        
        // Create a test user
        System.out.println("Creating test user...");
        userManager.createUser("testuser", "Test User");
        System.out.println("Users now: " + userManager.getUserCount());
        System.out.println();
        
        // Get specific user
        System.out.println("Getting testuser profile...");
        UserManager.UserProfile testProfile = userManager.getUserProfile("testuser");
        if (testProfile != null) {
            System.out.println("✓ Found: " + testProfile);
        }
        System.out.println();
        
        // Check if user exists
        System.out.println("Checking if 'stephanie' exists: " + 
                          userManager.userExists("stephanie"));
        System.out.println("Checking if 'bob' exists: " + 
                          userManager.userExists("bob"));
        System.out.println();
        
        // Reset user progress
        System.out.println("Resetting testuser's progress...");
        boolean reset = userManager.resetUserProgress("testuser");
        System.out.println("Result: " + (reset ? "Success!" : "Failed"));
        System.out.println();
        
        // Delete user
        System.out.println("Deleting testuser...");
        boolean deleted = userManager.deleteUser("testuser");
        System.out.println("Result: " + (deleted ? "Success!" : "Failed"));
        System.out.println("Users now: " + userManager.getUserCount());
        System.out.println();
    }
    
    /**
     * Demo 5: Statistics
     */
    private static void demoStatistics(UserManager userManager) {
        System.out.println("=== Demo 5: Statistics ===\n");
        
        java.util.Map<String, Object> stats = userManager.getStatistics();
        
        System.out.println("System Statistics:");
        for (java.util.Map.Entry<String, Object> entry : stats.entrySet()) {
            System.out.println("  " + entry.getKey() + ": " + entry.getValue());
        }
        System.out.println();
        
        // Export user list
        System.out.println("Exporting user list to 'user_export.txt'...");
        userManager.exportUserList("user_export.txt");
        System.out.println("✓ Export complete!");
        System.out.println();
        
        // Final summary
        System.out.println("=== Summary ===");
        System.out.println("Total users in system: " + userManager.getUserCount());
        System.out.println("Current user: " + 
                          (userManager.getCurrentUser() != null ? 
                           userManager.getCurrentUser().getDisplayName() : "None"));
        System.out.println();
        
        System.out.println("All users:");
        for (UserManager.UserProfile profile : userManager.getAllUsers()) {
            System.out.println("  • " + profile.getDisplayName() + 
                             " (@" + profile.getUsername() + ")");
        }
    }
    
    /**
     * Bonus: Show typical usage pattern
     */
    public static void showUsagePattern() {
        System.out.println("\n=== Typical Usage Pattern ===\n");
        
        System.out.println("// Application startup");
        System.out.println("UserManager userManager = new UserManager();");
        System.out.println();
        
        System.out.println("// Show user selection UI");
        System.out.println("// User selects 'stephanie'");
        System.out.println();
        
        System.out.println("// Load user's progress");
        System.out.println("UserProgress progress = userManager.selectUser(\"stephanie\");");
        System.out.println();
        
        System.out.println("// User plays/studies...");
        System.out.println("progress.addXP(100);");
        System.out.println("progress.completeChapter(14, 95);");
        System.out.println("progress.recordActivity();");
        System.out.println();
        
        System.out.println("// Save before exit or switching users");
        System.out.println("userManager.saveCurrentUserProgress(progress);");
        System.out.println();
        
        System.out.println("// User clicks 'Switch User'");
        System.out.println("// Returns to selection screen");
        System.out.println("// Process repeats for next user");
    }
}
