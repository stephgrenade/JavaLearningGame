import java.io.*;
import java.util.*;
import java.nio.file.*;

/**
 * Manages multiple user profiles for the Java Learning Quest application
 * Handles user creation, selection, deletion, and profile management
 */
public class UserManager {
    private static final String USERS_DIRECTORY = "users";
    private static final String USER_LIST_FILE = "users/user_list.dat";
    private Map<String, UserProfile> users;
    private UserProfile currentUser;
    
    /**
     * Represents a user profile with metadata
     */
    public static class UserProfile implements Serializable {
        private static final long serialVersionUID = 1L;
        
        private String username;
        private String displayName;
        private java.time.LocalDateTime createdDate;
        private java.time.LocalDateTime lastAccessDate;
        private String progressFilePath;
        
        public UserProfile(String username, String displayName) {
            this.username = username;
            this.displayName = displayName;
            this.createdDate = java.time.LocalDateTime.now();
            this.lastAccessDate = java.time.LocalDateTime.now();
            this.progressFilePath = USERS_DIRECTORY + "/" + username + "_progress.dat";
        }
        
        public void updateLastAccess() {
            this.lastAccessDate = java.time.LocalDateTime.now();
        }
        
        // Getters
        public String getUsername() { return username; }
        public String getDisplayName() { return displayName; }
        public java.time.LocalDateTime getCreatedDate() { return createdDate; }
        public java.time.LocalDateTime getLastAccessDate() { return lastAccessDate; }
        public String getProgressFilePath() { return progressFilePath; }
        
        @Override
        public String toString() {
            return displayName + " (@" + username + ")";
        }
    }
    
    public UserManager() {
        this.users = new HashMap<>();
        initializeUserDirectory();
        loadUserList();
    }
    
    /**
     * Initialize the users directory if it doesn't exist
     */
    private void initializeUserDirectory() {
        try {
            Path usersPath = Paths.get(USERS_DIRECTORY);
            if (!Files.exists(usersPath)) {
                Files.createDirectory(usersPath);
                System.out.println("Created users directory: " + USERS_DIRECTORY);
            }
        } catch (IOException e) {
            System.err.println("Error creating users directory: " + e.getMessage());
        }
    }
    
    /**
     * Load the list of users from disk
     */
    @SuppressWarnings("unchecked")
    private void loadUserList() {
        File userListFile = new File(USER_LIST_FILE);
        
        if (userListFile.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(
                    new FileInputStream(userListFile))) {
                users = (Map<String, UserProfile>) ois.readObject();
                System.out.println("Loaded " + users.size() + " user profiles");
            } catch (IOException | ClassNotFoundException e) {
                System.err.println("Error loading user list: " + e.getMessage());
                users = new HashMap<>();
            }
        } else {
            System.out.println("No existing users found. Starting fresh.");
        }
    }
    
    /**
     * Save the user list to disk
     */
    private void saveUserList() {
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(USER_LIST_FILE))) {
            oos.writeObject(users);
            System.out.println("User list saved successfully");
        } catch (IOException e) {
            System.err.println("Error saving user list: " + e.getMessage());
        }
    }
    
    /**
     * Create a new user profile
     */
    public boolean createUser(String username, String displayName) {
        // Validate username
        if (username == null || username.trim().isEmpty()) {
            System.err.println("Username cannot be empty");
            return false;
        }
        
        // Clean username (lowercase, no spaces)
        username = username.toLowerCase().trim().replaceAll("\\s+", "_");
        
        // Check if user already exists
        if (users.containsKey(username)) {
            System.err.println("User '" + username + "' already exists");
            return false;
        }
        
        // Validate display name
        if (displayName == null || displayName.trim().isEmpty()) {
            displayName = username;
        }
        
        // Create new user profile
        UserProfile profile = new UserProfile(username, displayName);
        users.put(username, profile);
        
        // Create initial progress for this user
        UserProgress initialProgress = new UserProgress();
        initialProgress.save(profile.getProgressFilePath());
        
        // Save user list
        saveUserList();
        
        System.out.println("✓ Created new user: " + profile);
        return true;
    }
    
    /**
     * Select a user and load their progress
     */
    public UserProgress selectUser(String username) {
        username = username.toLowerCase().trim();
        
        if (!users.containsKey(username)) {
            System.err.println("User '" + username + "' not found");
            return null;
        }
        
        UserProfile profile = users.get(username);
        profile.updateLastAccess();
        currentUser = profile;
        
        // Save updated access time
        saveUserList();
        
        // Load user's progress
        UserProgress progress = UserProgress.load(profile.getProgressFilePath());
        
        System.out.println("✓ Loaded user: " + profile);
        return progress;
    }
    
    /**
     * Delete a user and their progress
     */
    public boolean deleteUser(String username) {
        username = username.toLowerCase().trim();
        
        if (!users.containsKey(username)) {
            System.err.println("User '" + username + "' not found");
            return false;
        }
        
        UserProfile profile = users.remove(username);
        
        // Delete progress file
        try {
            Files.deleteIfExists(Paths.get(profile.getProgressFilePath()));
            System.out.println("Deleted progress file: " + profile.getProgressFilePath());
        } catch (IOException e) {
            System.err.println("Error deleting progress file: " + e.getMessage());
        }
        
        // If this was the current user, clear it
        if (currentUser != null && currentUser.getUsername().equals(username)) {
            currentUser = null;
        }
        
        // Save updated user list
        saveUserList();
        
        System.out.println("✓ Deleted user: " + profile);
        return true;
    }
    
    /**
     * Reset a user's progress (start over)
     */
    public boolean resetUserProgress(String username) {
        username = username.toLowerCase().trim();
        
        if (!users.containsKey(username)) {
            System.err.println("User '" + username + "' not found");
            return false;
        }
        
        UserProfile profile = users.get(username);
        
        // Create fresh progress
        UserProgress freshProgress = new UserProgress();
        freshProgress.save(profile.getProgressFilePath());
        
        System.out.println("✓ Reset progress for user: " + profile);
        return true;
    }
    
    /**
     * Get all users sorted by last access date
     */
    public List<UserProfile> getAllUsers() {
        List<UserProfile> userList = new ArrayList<>(users.values());
        userList.sort((u1, u2) -> u2.getLastAccessDate().compareTo(u1.getLastAccessDate()));
        return userList;
    }
    
    /**
     * Get the current user
     */
    public UserProfile getCurrentUser() {
        return currentUser;
    }
    
    /**
     * Check if a username exists
     */
    public boolean userExists(String username) {
        return users.containsKey(username.toLowerCase().trim());
    }
    
    /**
     * Get total number of users
     */
    public int getUserCount() {
        return users.size();
    }
    
    /**
     * Get a specific user profile
     */
    public UserProfile getUserProfile(String username) {
        return users.get(username.toLowerCase().trim());
    }
    
    /**
     * Save current user's progress
     */
    public void saveCurrentUserProgress(UserProgress progress) {
        if (currentUser != null) {
            progress.save(currentUser.getProgressFilePath());
            System.out.println("✓ Saved progress for: " + currentUser.getDisplayName());
        }
    }
    
    /**
     * Get statistics about all users
     */
    public Map<String, Object> getStatistics() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalUsers", users.size());
        stats.put("currentUser", currentUser != null ? currentUser.getDisplayName() : "None");
        
        // Find most active user (most recent access)
        UserProfile mostRecent = users.values().stream()
            .max((u1, u2) -> u1.getLastAccessDate().compareTo(u2.getLastAccessDate()))
            .orElse(null);
        
        stats.put("mostRecentUser", mostRecent != null ? mostRecent.getDisplayName() : "None");
        
        return stats;
    }
    
    /**
     * Export user profiles to a text file for backup
     */
    public void exportUserList(String filename) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            writer.println("Java Learning Quest - User Profiles");
            writer.println("===================================");
            writer.println();
            
            for (UserProfile profile : getAllUsers()) {
                writer.println("Username: " + profile.getUsername());
                writer.println("Display Name: " + profile.getDisplayName());
                writer.println("Created: " + profile.getCreatedDate());
                writer.println("Last Access: " + profile.getLastAccessDate());
                writer.println("Progress File: " + profile.getProgressFilePath());
                writer.println("---");
            }
            
            System.out.println("✓ Exported user list to: " + filename);
        } catch (IOException e) {
            System.err.println("Error exporting user list: " + e.getMessage());
        }
    }
}
