# Customization & Extension Guide

This guide shows you how to customize and extend Java Learning Quest with your own content.

## Table of Contents
1. [Adding Custom Classes to Dictionary](#adding-custom-classes)
2. [Creating New Chapters](#creating-new-chapters)
3. [Adding Practice Problems](#adding-practice-problems)
4. [Creating Custom Achievements](#creating-custom-achievements)
5. [Modifying the UI](#modifying-the-ui)

---

## Adding Custom Classes to Dictionary

### Method 1: Parse Existing Java Code

```java
// In your initialization or setup method
String sourceCode = """
public class Rectangle {
    private double width;
    private double height;
    
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }
    
    public double getArea() {
        return width * height;
    }
    
    public double getPerimeter() {
        return 2 * (width + height);
    }
}
""";

// Parse and add to dictionary
ClassDefinition rectDef = UMLGenerator.parseJavaClass(sourceCode);
courseContent.addClassDefinition("Rectangle", rectDef);
```

### Method 2: Build Manually

```java
// Create class definition
ClassDefinition circleDef = new ClassDefinition("Circle", 
    "Represents a circle with radius");

circleDef.setPackageName("geometry");
circleDef.setChapterIntroduced(9);
circleDef.setDifficulty(ClassDefinition.DifficultyLevel.BEGINNER);

// Add fields
ClassDefinition.Field radius = new ClassDefinition.Field("private", "double", "radius");
circleDef.addField(radius);

// Add constructor
ClassDefinition.Constructor constructor = 
    new ClassDefinition.Constructor("public", "Circle");
constructor.addParameter("double", "radius");
circleDef.addConstructor(constructor);

// Add methods
ClassDefinition.Method getArea = 
    new ClassDefinition.Method("public", "double", "getArea");
getArea.description = "Calculates and returns the area of the circle";
circleDef.addMethod(getArea);

ClassDefinition.Method getCircumference = 
    new ClassDefinition.Method("public", "double", "getCircumference");
getCircumference.description = "Calculates and returns the circumference";
circleDef.addMethod(getCircumference);

// Add learning materials
circleDef.addKeyPoint("Uses Math.PI for calculations");
circleDef.addKeyPoint("Area formula: π * r²");
circleDef.addKeyPoint("Circumference formula: 2 * π * r");

circleDef.addBestPractice("Validate radius in constructor (must be positive)");
circleDef.addBestPractice("Consider adding equals() and toString() methods");

circleDef.addCommonMistake("Forgetting to use Math.PI instead of 3.14");
circleDef.addCommonMistake("Not handling negative radius values");

// Add code example
ClassDefinition.CodeExample example = new ClassDefinition.CodeExample(
    "Creating and using a Circle",
    """
    Circle c = new Circle(5.0);
    double area = c.getArea();        // Returns 78.54
    double circumference = c.getCircumference(); // Returns 31.42
    """,
    "This example demonstrates basic circle operations"
);
circleDef.addExample(example);

// Generate UML
circleDef.setUMLDiagram(circleDef.generateTextUML());

// Add to dictionary
courseContent.addClassDefinition("Circle", circleDef);
```

---

## Creating New Chapters

### Step 1: Add Chapter to CourseContent

In `CourseContent.java`, add a new initialization method:

```java
private void initializeChapter20() {
    Chapter ch = new Chapter(20, "Advanced Topics", 
        "Advanced Java programming concepts");
    
    // Add key concepts
    ch.addKeyConcept("Lambda Expressions");
    ch.addKeyConcept("Stream API");
    ch.addKeyConcept("Optional Class");
    ch.addKeyConcept("Method References");
    
    // Create topics
    Topic lambdas = new Topic("ch20_lambdas", "Lambda Expressions", 
        "Functional programming with lambdas");
    
    lambdas.setContent("""
        Lambda expressions provide a clear and concise way to represent 
        a method interface using an expression. They enable you to treat 
        functionality as a method argument.
        """);
    
    lambdas.addKeyPoint("Syntax: (parameters) -> expression or statement block");
    lambdas.addKeyPoint("Used primarily with functional interfaces");
    lambdas.addKeyPoint("Enable functional programming in Java");
    
    lambdas.addCodeExample("""
        // Traditional approach
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie");
        names.forEach(new Consumer<String>() {
            public void accept(String name) {
                System.out.println(name);
            }
        });
        
        // Lambda approach
        names.forEach(name -> System.out.println(name));
        
        // Method reference
        names.forEach(System.out::println);
        """);
    
    lambdas.setDifficulty(Topic.DifficultyLevel.ADVANCED);
    ch.addTopic(lambdas);
    
    // Add practice exercises
    PracticeExercise ex1 = new PracticeExercise(
        "ch20_ex1", 
        "Which of the following is a valid lambda expression?",
        PracticeExercise.ExerciseType.MULTIPLE_CHOICE
    );
    ex1.addOption("(int x) -> x * 2");
    ex1.addOption("x -> { return x * 2; }");
    ex1.addOption("(x) -> x * 2");
    ex1.addOption("All of the above");
    ex1.setCorrectAnswer("All of the above");
    ex1.setExplanation("All three forms are valid lambda expressions in Java");
    ex1.setPointValue(15);
    
    ch.addExercise(ex1);
    
    // Add to chapters map
    chapters.put(20, ch);
}
```

### Step 2: Call in initializeContent()

```java
private void initializeContent() {
    // ... existing chapters ...
    initializeChapter20(); // Add this line
    
    buildTopicIndex();
}
```

---

## Adding Practice Problems

### Multiple Choice Questions

```java
PracticeExercise mcQuestion = new PracticeExercise(
    "arrays_q1",
    "What is the default value of an int array element?",
    PracticeExercise.ExerciseType.MULTIPLE_CHOICE
);
mcQuestion.addOption("0");
mcQuestion.addOption("null");
mcQuestion.addOption("undefined");
mcQuestion.addOption("Compiler error");
mcQuestion.setCorrectAnswer("0");
mcQuestion.setExplanation("Numeric arrays are initialized to 0 by default");
mcQuestion.setPointValue(10);

// Add to chapter
chapter.addExercise(mcQuestion);
```

### True/False Questions

```java
PracticeExercise tfQuestion = new PracticeExercise(
    "oop_q1",
    "A class can extend multiple classes in Java.",
    PracticeExercise.ExerciseType.TRUE_FALSE
);
tfQuestion.addOption("True");
tfQuestion.addOption("False");
tfQuestion.setCorrectAnswer("False");
tfQuestion.setExplanation("Java supports single inheritance only. Use interfaces for multiple inheritance.");
mcQuestion.setPointValue(10);
```

### Code Completion

```java
PracticeExercise codeComplete = new PracticeExercise(
    "loops_q1",
    """
    Complete the following code to print numbers 1 to 10:
    
    for (int i = 1; i ___ 10; i++) {
        System.out.println(i);
    }
    """,
    PracticeExercise.ExerciseType.CODE_COMPLETION
);
codeComplete.addOption("==");
codeComplete.addOption("<=");
codeComplete.addOption("<");
codeComplete.addOption(">=");
codeComplete.setCorrectAnswer("<=");
codeComplete.setExplanation("Use <= to include 10 in the output");
codeComplete.setPointValue(15);
```

### Debug Code

```java
PracticeExercise debug = new PracticeExercise(
    "debug_q1",
    """
    Find the error in this code:
    
    public class Test {
        public static void main(String[] args) {
            int[] numbers = {1, 2, 3, 4, 5};
            for (int i = 0; i <= numbers.length; i++) {
                System.out.println(numbers[i]);
            }
        }
    }
    """,
    PracticeExercise.ExerciseType.DEBUG_CODE
);
debug.addOption("Should use i < numbers.length");
debug.addOption("Array initialization is wrong");
debug.addOption("println syntax is incorrect");
debug.addOption("No error");
debug.setCorrectAnswer("Should use i < numbers.length");
debug.setExplanation("Using <= causes ArrayIndexOutOfBoundsException. Last valid index is length-1.");
debug.setPointValue(20);
```

---

## Creating Custom Achievements

### In Achievement.java, add to AchievementFactory:

```java
public static Achievement[] getAllAchievements() {
    return new Achievement[] {
        // ... existing achievements ...
        
        // Your custom achievements
        createAchievement("project_complete", "Project Master", 
            "Complete your first JavaFX project", "🚀", AchievementTier.PLATINUM),
            
        createAchievement("bug_hunter", "Bug Hunter", 
            "Successfully debug 10 code examples", "🐛", AchievementTier.SILVER),
            
        createAchievement("speed_reader", "Speed Reader", 
            "Complete a chapter in one day", "📖", AchievementTier.BRONZE),
            
        createAchievement("weekend_warrior", "Weekend Warrior", 
            "Study for 3 hours on a weekend", "⚔️", AchievementTier.GOLD)
    };
}
```

### Add Achievement Checker in GamificationEngine:

```java
class ProjectAchievementChecker implements AchievementChecker {
    @Override
    public List<String> check(UserProgress progress) {
        List<String> unlocked = new ArrayList<>();
        
        // Custom logic to check if user completed a project
        // You might track this in UserProgress
        if (progress.getCompletedProjects() >= 1) {
            unlocked.add("project_complete");
        }
        
        if (progress.getDebuggedExamples() >= 10) {
            unlocked.add("bug_hunter");
        }
        
        return unlocked;
    }
}

// Register in initializeAchievementCheckers()
achievementCheckers.add(new ProjectAchievementChecker());
```

---

## Modifying the UI

### Changing Colors (styles.css)

```css
/* Change primary color theme */
.menu-button {
    -fx-background-color: #9B59B6; /* Purple instead of blue */
    -fx-text-fill: white;
}

.menu-button:hover {
    -fx-background-color: #8E44AD;
}

/* Change header color */
.header {
    -fx-background-color: #34495E; /* Darker blue-gray */
}
```

### Adding New Menu Items (JavaLearningApp.java)

```java
private VBox createNavigationMenu() {
    VBox menu = new VBox(10);
    menu.setPadding(new Insets(20));
    menu.setPrefWidth(200);
    menu.setStyle("-fx-background-color: #34495E;");
    
    // ... existing buttons ...
    
    // Add your custom button
    Button myCustomBtn = createMenuButton("🎨 Custom Feature");
    myCustomBtn.setOnAction(e -> mainLayout.setCenter(createCustomView()));
    
    menu.getChildren().addAll(
        dashboardBtn, dictionaryBtn, studyBtn, practiceBtn, 
        quizBtn, skillTreeBtn, achievementsBtn,
        myCustomBtn // Add your button
    );
    
    return menu;
}

// Create your custom view
private VBox createCustomView() {
    VBox view = new VBox(20);
    view.setPadding(new Insets(30));
    
    Label title = new Label("🎨 My Custom Feature");
    title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");
    
    // Add your content here
    Label description = new Label("This is my custom feature!");
    
    view.getChildren().addAll(title, description);
    return view;
}
```

### Adding New Dashboard Widgets

```java
private VBox createDashboard() {
    VBox dashboard = new VBox(20);
    dashboard.setPadding(new Insets(30));
    
    // ... existing widgets ...
    
    // Add custom widget
    VBox customWidget = createCustomWidget();
    
    dashboard.getChildren().addAll(title, subtitle, customWidget);
    return dashboard;
}

private VBox createCustomWidget() {
    VBox widget = new VBox(10);
    widget.setStyle("-fx-background-color: white; " +
                   "-fx-padding: 20px; " +
                   "-fx-background-radius: 8px; " +
                   "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.1), 10, 0, 0, 2);");
    
    Label widgetTitle = new Label("📊 My Statistics");
    widgetTitle.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
    
    Label stat1 = new Label("Custom Metric: 42");
    Label stat2 = new Label("Another Metric: 100%");
    
    widget.getChildren().addAll(widgetTitle, stat1, stat2);
    return widget;
}
```

---

## Best Practices

### 1. Keep Content Organized
- Group related topics together
- Use clear, descriptive IDs
- Maintain consistent naming conventions

### 2. Balance Difficulty
- Provide a mix of easy, medium, and hard questions
- Gradually increase complexity
- Include hints for challenging problems

### 3. Test Your Content
- Verify all code examples compile
- Test practice problems have correct answers
- Check UML diagrams display properly

### 4. Document Your Additions
- Add comments explaining custom features
- Update README with new capabilities
- Create examples for other developers

### 5. Save Frequently
- Test changes incrementally
- Back up before major modifications
- Use version control (git)

---

## Example: Complete Custom Feature

Here's a complete example adding a "Code Snippet Library":

```java
// 1. Create data structure
class CodeSnippet {
    String id;
    String title;
    String code;
    String description;
    List<String> tags;
    
    public CodeSnippet(String id, String title, String code, String description) {
        this.id = id;
        this.title = title;
        this.code = code;
        this.description = description;
        this.tags = new ArrayList<>();
    }
}

// 2. Add to CourseContent
Map<String, CodeSnippet> snippetLibrary = new HashMap<>();

// 3. Populate with snippets
snippetLibrary.put("for_loop", new CodeSnippet(
    "for_loop",
    "Standard For Loop",
    """
    for (int i = 0; i < array.length; i++) {
        System.out.println(array[i]);
    }
    """,
    "Basic for loop to iterate through an array"
));

// 4. Add UI in JavaLearningApp
Button snippetsBtn = createMenuButton("💾 Code Snippets");
snippetsBtn.setOnAction(e -> mainLayout.setCenter(createSnippetsView()));

// 5. Create view method
private VBox createSnippetsView() {
    VBox view = new VBox(20);
    view.setPadding(new Insets(30));
    
    Label title = new Label("💾 Code Snippet Library");
    title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");
    
    // Add snippets here...
    
    view.getChildren().add(title);
    return view;
}
```

---

## Need Help?

- Review existing code for examples
- Check Demo.java for usage patterns
- Read JavaFX documentation for UI components
- Test changes with small modifications first

Happy customizing! 🎨
