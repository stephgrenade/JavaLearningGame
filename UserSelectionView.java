import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import java.util.List;
import java.util.Optional;

/**
 * User selection screen for Java Learning Quest
 * Allows users to select existing profile or create new one
 */
public class UserSelectionView {
    
    private UserManager userManager;
    private Stage stage;
    private UserSelectionCallback callback;
    
    /**
     * Callback interface for when user is selected
     */
    public interface UserSelectionCallback {
        void onUserSelected(UserProgress progress, UserManager.UserProfile profile);
    }
    
    public UserSelectionView(UserManager userManager, Stage stage, UserSelectionCallback callback) {
        this.userManager = userManager;
        this.stage = stage;
        this.callback = callback;
    }
    
    /**
     * Show the user selection screen
     */
    public void show() {
        VBox mainLayout = new VBox(30);
        mainLayout.setPadding(new Insets(50));
        mainLayout.setAlignment(Pos.CENTER);
        mainLayout.setStyle("-fx-background-color: linear-gradient(to bottom, #2C3E50, #34495E);");
        
        // Title
        Label titleLabel = new Label("🎓 Java Learning Quest");
        titleLabel.setStyle("-fx-font-size: 42px; -fx-font-weight: bold; -fx-text-fill: white;");
        
        Label subtitleLabel = new Label("Select Your Profile");
        subtitleLabel.setStyle("-fx-font-size: 20px; -fx-text-fill: #ECF0F1;");
        
        // User list
        VBox userListBox = createUserList();
        
        // Buttons
        HBox buttonBox = new HBox(15);
        buttonBox.setAlignment(Pos.CENTER);
        
        Button newUserBtn = new Button("➕ Create New User");
        styleButton(newUserBtn, "#27AE60");
        newUserBtn.setOnAction(e -> showCreateUserDialog());
        
        Button deleteUserBtn = new Button("🗑️ Delete User");
        styleButton(deleteUserBtn, "#E74C3C");
        deleteUserBtn.setOnAction(e -> showDeleteUserDialog());
        
        Button resetUserBtn = new Button("🔄 Reset Progress");
        styleButton(resetUserBtn, "#F39C12");
        resetUserBtn.setOnAction(e -> showResetUserDialog());
        
        buttonBox.getChildren().addAll(newUserBtn, deleteUserBtn, resetUserBtn);
        
        // Stats
        Label statsLabel = new Label("Total Users: " + userManager.getUserCount());
        statsLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: #BDC3C7;");
        
        mainLayout.getChildren().addAll(
            titleLabel, 
            subtitleLabel, 
            userListBox, 
            buttonBox,
            statsLabel
        );
        
        Scene scene = new Scene(mainLayout, 800, 700);
        stage.setScene(scene);
        stage.setTitle("Java Learning Quest - User Selection");
    }
    
    /**
     * Create the scrollable user list
     */
    private VBox createUserList() {
        VBox container = new VBox(15);
        container.setAlignment(Pos.CENTER);
        
        List<UserManager.UserProfile> users = userManager.getAllUsers();
        
        if (users.isEmpty()) {
            Label noUsersLabel = new Label("No users yet. Create one to get started!");
            noUsersLabel.setStyle("-fx-font-size: 18px; -fx-text-fill: #95A5A6; -fx-padding: 40px;");
            container.getChildren().add(noUsersLabel);
        } else {
            ScrollPane scrollPane = new ScrollPane();
            scrollPane.setPrefHeight(300);
            scrollPane.setFitToWidth(true);
            scrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent;");
            
            VBox userList = new VBox(10);
            userList.setPadding(new Insets(10));
            
            for (UserManager.UserProfile profile : users) {
                HBox userCard = createUserCard(profile);
                userList.getChildren().add(userCard);
            }
            
            scrollPane.setContent(userList);
            container.getChildren().add(scrollPane);
        }
        
        return container;
    }
    
    /**
     * Create a user card for selection
     */
    private HBox createUserCard(UserManager.UserProfile profile) {
        HBox card = new HBox(20);
        card.setPadding(new Insets(20));
        card.setAlignment(Pos.CENTER_LEFT);
        card.setStyle(
            "-fx-background-color: white; " +
            "-fx-background-radius: 10px; " +
            "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 10, 0, 0, 2);" +
            "-fx-cursor: hand;"
        );
        card.setPrefWidth(600);
        
        // User info
        VBox infoBox = new VBox(5);
        
        Label nameLabel = new Label(profile.getDisplayName());
        nameLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #2C3E50;");
        
        Label usernameLabel = new Label("@" + profile.getUsername());
        usernameLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: #7F8C8D;");
        
        Label lastAccessLabel = new Label("Last played: " + formatDateTime(profile.getLastAccessDate()));
        lastAccessLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: #95A5A6;");
        
        infoBox.getChildren().addAll(nameLabel, usernameLabel, lastAccessLabel);
        
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        
        // Select button
        Button selectBtn = new Button("Play ▶");
        styleButton(selectBtn, "#3498DB");
        selectBtn.setOnAction(e -> selectUser(profile));
        
        card.getChildren().addAll(infoBox, spacer, selectBtn);
        
        // Hover effect
        card.setOnMouseEntered(e -> card.setStyle(
            "-fx-background-color: #ECF0F1; " +
            "-fx-background-radius: 10px; " +
            "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.3), 15, 0, 0, 3);" +
            "-fx-cursor: hand;"
        ));
        
        card.setOnMouseExited(e -> card.setStyle(
            "-fx-background-color: white; " +
            "-fx-background-radius: 10px; " +
            "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 10, 0, 0, 2);" +
            "-fx-cursor: hand;"
        ));
        
        return card;
    }
    
    /**
     * Select a user and load their progress
     */
    private void selectUser(UserManager.UserProfile profile) {
        UserProgress progress = userManager.selectUser(profile.getUsername());
        if (progress != null && callback != null) {
            callback.onUserSelected(progress, profile);
        }
    }
    
    /**
     * Show dialog to create new user
     */
    private void showCreateUserDialog() {
        Dialog<ButtonType> dialog = new Dialog<>();
        dialog.setTitle("Create New User");
        dialog.setHeaderText("Enter your information");
        
        // Custom dialog content
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20));
        
        TextField usernameField = new TextField();
        usernameField.setPromptText("Username (e.g., stephanie)");
        
        TextField displayNameField = new TextField();
        displayNameField.setPromptText("Display Name (e.g., Stephanie)");
        
        grid.add(new Label("Username:"), 0, 0);
        grid.add(usernameField, 1, 0);
        grid.add(new Label("Display Name:"), 0, 1);
        grid.add(displayNameField, 1, 1);
        
        Label infoLabel = new Label("Username will be lowercase with no spaces");
        infoLabel.setStyle("-fx-font-size: 11px; -fx-text-fill: #7F8C8D;");
        grid.add(infoLabel, 0, 2, 2, 1);
        
        dialog.getDialogPane().setContent(grid);
        dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);
        
        Optional<ButtonType> result = dialog.showAndWait();
        
        if (result.isPresent() && result.get() == ButtonType.OK) {
            String username = usernameField.getText();
            String displayName = displayNameField.getText();
            
            if (username.trim().isEmpty()) {
                showAlert("Error", "Username cannot be empty", Alert.AlertType.ERROR);
                return;
            }
            
            if (userManager.createUser(username, displayName)) {
                showAlert("Success", "User created successfully!", Alert.AlertType.INFORMATION);
                show(); // Refresh the user list
            } else {
                showAlert("Error", "Could not create user. Username may already exist.", Alert.AlertType.ERROR);
            }
        }
    }
    
    /**
     * Show dialog to delete a user
     */
    private void showDeleteUserDialog() {
        List<UserManager.UserProfile> users = userManager.getAllUsers();
        
        if (users.isEmpty()) {
            showAlert("No Users", "There are no users to delete.", Alert.AlertType.INFORMATION);
            return;
        }
        
        ChoiceDialog<UserManager.UserProfile> dialog = new ChoiceDialog<>(users.get(0), users);
        dialog.setTitle("Delete User");
        dialog.setHeaderText("Select user to delete");
        dialog.setContentText("User:");
        
        Optional<UserManager.UserProfile> result = dialog.showAndWait();
        
        if (result.isPresent()) {
            UserManager.UserProfile profile = result.get();
            
            // Confirmation
            Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);
            confirmation.setTitle("Confirm Deletion");
            confirmation.setHeaderText("Delete " + profile.getDisplayName() + "?");
            confirmation.setContentText("This will permanently delete all progress for this user.");
            
            Optional<ButtonType> confirmResult = confirmation.showAndWait();
            
            if (confirmResult.isPresent() && confirmResult.get() == ButtonType.OK) {
                if (userManager.deleteUser(profile.getUsername())) {
                    showAlert("Success", "User deleted successfully", Alert.AlertType.INFORMATION);
                    show(); // Refresh
                }
            }
        }
    }
    
    /**
     * Show dialog to reset user progress
     */
    private void showResetUserDialog() {
        List<UserManager.UserProfile> users = userManager.getAllUsers();
        
        if (users.isEmpty()) {
            showAlert("No Users", "There are no users.", Alert.AlertType.INFORMATION);
            return;
        }
        
        ChoiceDialog<UserManager.UserProfile> dialog = new ChoiceDialog<>(users.get(0), users);
        dialog.setTitle("Reset User Progress");
        dialog.setHeaderText("Select user to reset");
        dialog.setContentText("User:");
        
        Optional<UserManager.UserProfile> result = dialog.showAndWait();
        
        if (result.isPresent()) {
            UserManager.UserProfile profile = result.get();
            
            // Confirmation
            Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);
            confirmation.setTitle("Confirm Reset");
            confirmation.setHeaderText("Reset progress for " + profile.getDisplayName() + "?");
            confirmation.setContentText("This will delete all progress and start fresh. This cannot be undone.");
            
            Optional<ButtonType> confirmResult = confirmation.showAndWait();
            
            if (confirmResult.isPresent() && confirmResult.get() == ButtonType.OK) {
                if (userManager.resetUserProgress(profile.getUsername())) {
                    showAlert("Success", "Progress reset successfully. User can now start fresh!", 
                             Alert.AlertType.INFORMATION);
                }
            }
        }
    }
    
    /**
     * Helper method to show alerts
     */
    private void showAlert(String title, String message, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    
    /**
     * Style a button
     */
    private void styleButton(Button button, String color) {
        button.setStyle(
            "-fx-background-color: " + color + "; " +
            "-fx-text-fill: white; " +
            "-fx-font-size: 14px; " +
            "-fx-padding: 12px 24px; " +
            "-fx-background-radius: 5px; " +
            "-fx-cursor: hand;"
        );
        
        // Darker shade for hover
        String hoverColor = adjustBrightness(color, 0.8);
        
        button.setOnMouseEntered(e -> button.setStyle(
            "-fx-background-color: " + hoverColor + "; " +
            "-fx-text-fill: white; " +
            "-fx-font-size: 14px; " +
            "-fx-padding: 12px 24px; " +
            "-fx-background-radius: 5px; " +
            "-fx-cursor: hand;"
        ));
        
        button.setOnMouseExited(e -> button.setStyle(
            "-fx-background-color: " + color + "; " +
            "-fx-text-fill: white; " +
            "-fx-font-size: 14px; " +
            "-fx-padding: 12px 24px; " +
            "-fx-background-radius: 5px; " +
            "-fx-cursor: hand;"
        ));
    }
    
    /**
     * Adjust color brightness (simple version)
     */
    private String adjustBrightness(String color, double factor) {
        // This is a simple implementation; for production, use proper color manipulation
        return color; // For now, just return the same color
    }
    
    /**
     * Format date/time for display
     */
    private String formatDateTime(java.time.LocalDateTime dateTime) {
        java.time.format.DateTimeFormatter formatter = 
            java.time.format.DateTimeFormatter.ofPattern("MMM dd, yyyy 'at' h:mm a");
        return dateTime.format(formatter);
    }
}
