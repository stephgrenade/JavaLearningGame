import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.geometry.Insets;
import javafx.geometry.Pos;

/**
 * Main JavaFX Application for Java Learning Gamification System
 * Based on Liang's Introduction to Java Programming, 13e
 */
public class JavaLearningApp extends Application {
    
    private UserProgress userProgress;
    private CourseContent courseContent;
    private GamificationEngine gamificationEngine;
    private BorderPane mainLayout;
    private UserManager userManager;
    private UserManager.UserProfile currentUserProfile;
    private Stage primaryStage;
    
    @Override
    public void start(Stage primaryStage) {
        this.primaryStage = primaryStage;
        
        // Initialize user manager
        userManager = new UserManager();
        
        // Show user selection screen
        showUserSelection();
    }
    
    /**
     * Show the user selection screen
     */
    private void showUserSelection() {
        UserSelectionView userSelection = new UserSelectionView(
            userManager, 
            primaryStage, 
            this::onUserSelected
        );
        userSelection.show();
    }
    
    /**
     * Callback when user is selected - initialize the main app
     */
    private void onUserSelected(UserProgress progress, UserManager.UserProfile profile) {
        this.userProgress = progress;
        this.currentUserProfile = profile;
        
        // Initialize core components
        courseContent = new CourseContent();
        gamificationEngine = new GamificationEngine(userProgress);
        
        // Set up main layout
        mainLayout = new BorderPane();
        mainLayout.setTop(createHeader());
        mainLayout.setLeft(createNavigationMenu());
        mainLayout.setCenter(createDashboard());
        mainLayout.setRight(createProgressPanel());
        
        Scene scene = new Scene(mainLayout, 1400, 900);
        try {
            scene.getStylesheets().add(getClass().getResource("styles.css").toExternalForm());
        } catch (Exception e) {
            System.err.println("Could not load stylesheet: " + e.getMessage());
        }
        
        primaryStage.setTitle("Java Learning Quest - " + profile.getDisplayName());
        primaryStage.setScene(scene);
        
        // Save progress on close
        primaryStage.setOnCloseRequest(e -> {
            userManager.saveCurrentUserProgress(userProgress);
        });
    }
    
    /**
     * Creates the header with user info and level display
     */
    private HBox createHeader() {
        HBox header = new HBox(20);
        header.setPadding(new Insets(15));
        header.setAlignment(Pos.CENTER_LEFT);
        header.setStyle("-fx-background-color: #2C3E50; -fx-text-fill: white;");
        
        Label titleLabel = new Label("🎓 Java Learning Quest");
        titleLabel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: white;");
        
        // Current user indicator
        Label userLabel = new Label("👤 " + currentUserProfile.getDisplayName());
        userLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: #ECF0F1;");
        
        // Switch user button
        Button switchUserBtn = new Button("Switch User");
        switchUserBtn.setStyle("-fx-background-color: #34495E; -fx-text-fill: white; " +
                              "-fx-font-size: 12px; -fx-padding: 5px 10px;");
        switchUserBtn.setOnAction(e -> {
            userManager.saveCurrentUserProgress(userProgress);
            showUserSelection();
        });
        
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        
        Label levelLabel = new Label("Level: " + userProgress.getLevel());
        levelLabel.setStyle("-fx-font-size: 18px; -fx-text-fill: #F39C12;");
        
        Label xpLabel = new Label("XP: " + userProgress.getXP() + "/" + userProgress.getXPForNextLevel());
        xpLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: white;");
        
        ProgressBar xpBar = new ProgressBar(userProgress.getXPProgress());
        xpBar.setPrefWidth(200);
        
        header.getChildren().addAll(titleLabel, userLabel, switchUserBtn, spacer, 
                                     levelLabel, xpLabel, xpBar);
        return header;
    }
    
    /**
     * Creates the left navigation menu
     */
    private VBox createNavigationMenu() {
        VBox menu = new VBox(10);
        menu.setPadding(new Insets(20));
        menu.setPrefWidth(200);
        menu.setStyle("-fx-background-color: #34495E;");
        
        Button dashboardBtn = createMenuButton("📊 Dashboard");
        Button dictionaryBtn = createMenuButton("📚 Class Dictionary");
        Button studyBtn = createMenuButton("📖 Study Mode");
        Button practiceBtn = createMenuButton("💪 Practice");
        Button quizBtn = createMenuButton("🎯 Daily Challenge");
        Button skillTreeBtn = createMenuButton("🌳 Skill Tree");
        Button achievementsBtn = createMenuButton("🏆 Achievements");
        
        // Set button actions
        dashboardBtn.setOnAction(e -> mainLayout.setCenter(createDashboard()));
        dictionaryBtn.setOnAction(e -> mainLayout.setCenter(createDictionary()));
        studyBtn.setOnAction(e -> mainLayout.setCenter(createStudyMode()));
        practiceBtn.setOnAction(e -> mainLayout.setCenter(createPracticeMode()));
        quizBtn.setOnAction(e -> mainLayout.setCenter(createDailyChallenge()));
        skillTreeBtn.setOnAction(e -> mainLayout.setCenter(createSkillTree()));
        achievementsBtn.setOnAction(e -> mainLayout.setCenter(createAchievements()));
        
        menu.getChildren().addAll(
            dashboardBtn, dictionaryBtn, studyBtn, practiceBtn, 
            quizBtn, skillTreeBtn, achievementsBtn
        );
        
        return menu;
    }
    
    private Button createMenuButton(String text) {
        Button btn = new Button(text);
        btn.setPrefWidth(180);
        btn.setStyle("-fx-background-color: #3498DB; -fx-text-fill: white; " +
                    "-fx-font-size: 14px; -fx-padding: 10px;");
        btn.setOnMouseEntered(e -> btn.setStyle(
            "-fx-background-color: #2980B9; -fx-text-fill: white; " +
            "-fx-font-size: 14px; -fx-padding: 10px;"));
        btn.setOnMouseExited(e -> btn.setStyle(
            "-fx-background-color: #3498DB; -fx-text-fill: white; " +
            "-fx-font-size: 14px; -fx-padding: 10px;"));
        return btn;
    }
    
    /**
     * Creates the right progress panel
     */
    private VBox createProgressPanel() {
        VBox panel = new VBox(15);
        panel.setPadding(new Insets(20));
        panel.setPrefWidth(250);
        panel.setStyle("-fx-background-color: #ECF0F1;");
        
        Label title = new Label("📈 Your Progress");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        
        // Chapter progress
        VBox chapterProgress = createChapterProgressView();
        
        // Daily streak
        Label streakLabel = new Label("🔥 Daily Streak: " + userProgress.getDailyStreak() + " days");
        streakLabel.setStyle("-fx-font-size: 14px;");
        
        // Recent achievements
        Label achievementsTitle = new Label("Recent Achievements:");
        achievementsTitle.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");
        
        VBox recentAchievements = new VBox(5);
        for (Achievement achievement : userProgress.getRecentAchievements()) {
            Label achievementLabel = new Label("🏅 " + achievement.getName());
            achievementLabel.setStyle("-fx-font-size: 12px;");
            recentAchievements.getChildren().add(achievementLabel);
        }
        
        panel.getChildren().addAll(
            title, chapterProgress, new Separator(), 
            streakLabel, new Separator(), 
            achievementsTitle, recentAchievements
        );
        
        return panel;
    }
    
    private VBox createChapterProgressView() {
        VBox view = new VBox(5);
        
        Label completed = new Label("✅ Chapters 1-13: Complete");
        completed.setStyle("-fx-font-size: 12px; -fx-text-fill: #27AE60;");
        
        Label current = new Label("⏳ Chapters 14-15: In Progress");
        current.setStyle("-fx-font-size: 12px; -fx-text-fill: #F39C12;");
        
        Label remaining = new Label("🔒 Chapters 16, 18-19: Locked");
        remaining.setStyle("-fx-font-size: 12px; -fx-text-fill: #95A5A6;");
        
        ProgressBar overallProgress = new ProgressBar(13.0 / 17.0); // 13 out of 17 chapters
        overallProgress.setPrefWidth(200);
        
        Label progressLabel = new Label("Overall: 76%");
        progressLabel.setStyle("-fx-font-size: 12px;");
        
        view.getChildren().addAll(completed, current, remaining, overallProgress, progressLabel);
        return view;
    }
    
    // Placeholder methods for different views
    private VBox createDashboard() {
        VBox dashboard = new VBox(20);
        dashboard.setPadding(new Insets(30));
        
        Label title = new Label("Welcome to Your Learning Dashboard!");
        title.setStyle("-fx-font-size: 28px; -fx-font-weight: bold;");
        
        Label subtitle = new Label("Continue your Java journey...");
        subtitle.setStyle("-fx-font-size: 16px; -fx-text-fill: #7F8C8D;");
        
        dashboard.getChildren().addAll(title, subtitle);
        return dashboard;
    }
    
    private VBox createDictionary() {
        VBox view = new VBox(20);
        view.setPadding(new Insets(30));
        Label title = new Label("📚 Java Class Dictionary & UML Reference");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");
        view.getChildren().add(title);
        return view;
    }
    
    private VBox createStudyMode() {
        VBox view = new VBox(20);
        view.setPadding(new Insets(30));
        Label title = new Label("📖 Study Mode");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");
        view.getChildren().add(title);
        return view;
    }
    
    private VBox createPracticeMode() {
        VBox view = new VBox(20);
        view.setPadding(new Insets(30));
        Label title = new Label("💪 Practice Exercises");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");
        view.getChildren().add(title);
        return view;
    }
    
    private VBox createDailyChallenge() {
        VBox view = new VBox(20);
        view.setPadding(new Insets(30));
        Label title = new Label("🎯 Daily Challenge");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");
        view.getChildren().add(title);
        return view;
    }
    
    private VBox createSkillTree() {
        VBox view = new VBox(20);
        view.setPadding(new Insets(30));
        Label title = new Label("🌳 Skill Tree");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");
        view.getChildren().add(title);
        return view;
    }
    
    private VBox createAchievements() {
        VBox view = new VBox(20);
        view.setPadding(new Insets(30));
        Label title = new Label("🏆 Achievements");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");
        view.getChildren().add(title);
        return view;
    }
    
    public static void main(String[] args) {
        launch(args);
    }
}
