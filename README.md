# Java Learning Quest - Gamified Java Course Application

A comprehensive JavaFX application for learning Java programming through gamification, based on Liang's "Introduction to Java Programming and Data Structures" (13th Edition).

**NEW**: 👥 **Multi-User Support!** - Multiple students can now use the same installation with separate profiles and progress tracking.

## Features

### 📚 Class Dictionary & UML Reference
- Searchable dictionary of Java classes with UML diagrams
- Automatic UML generation from Java source code
- Detailed class descriptions, methods, and properties
- Code examples and best practices

### 📊 Progress Tracking
- Track completion across 17 chapters (Chapters 1-19, omitting 17)
- Monitor current progress and upcoming topics
- Detailed statistics on practice problems and accuracy
- Study time tracking

### 🎮 Gamification Elements
- **Experience Points (XP)**: Earn XP for completing chapters, practice problems, and daily activities
- **Leveling System**: Progress through levels with exponential XP requirements
- **Achievements**: Unlock 25+ achievements for various accomplishments
- **Daily Streak**: Maintain your learning momentum with daily streaks
- **Skill Tree**: Visualize your mastery across different Java topics

### 💪 Practice & Study Modes
- Multiple choice questions
- Code completion exercises
- Debug challenges
- Code writing practice
- Instant feedback and explanations

### 🎯 Daily Challenges
- Randomized challenges based on your progress
- Bonus XP rewards
- Keeps learning fresh and engaging

### 🏆 Achievement System
**Chapter Achievements:**
- Getting Started (1 chapter)
- Foundation Builder (5 chapters)
- Double Digits (10 chapters)
- Course Master (all chapters)

**Practice Achievements:**
- First Steps (1 problem)
- Dedicated Learner (10 problems)
- Practice Makes Perfect (50 problems)
- Centurion (100 problems)

**Accuracy Achievements:**
- Sharp Mind (80% accuracy)
- Near Perfection (90% accuracy)
- Flawless Victory (10 correct in a row)

**Streak Achievements:**
- Momentum (3 days)
- Week Warrior (7 days)
- Dedicated Scholar (30 days)
- Unstoppable (100 days)

## Course Coverage

### Completed (Chapters 1-13):
✅ Introduction to Computers, Programs, and Java  
✅ Elementary Programming  
✅ Selections  
✅ Mathematical Functions, Characters, and Strings  
✅ Loops  
✅ Methods  
✅ Single-Dimensional Arrays  
✅ Multidimensional Arrays  
✅ Objects and Classes  
✅ Object-Oriented Thinking  
✅ Inheritance and Polymorphism  
✅ Exception Handling and Text I/O  
✅ Abstract Classes and Interfaces  

### Current Focus (Chapters 14-15):
⏳ JavaFX Basics  
⏳ Event-Driven Programming and Animations  

### Upcoming (Chapters 16, 18-19):
🔒 JavaFX UI Controls and Multimedia  
🔒 Recursion  
🔒 Generics  

## Architecture

### Core Classes

**JavaLearningApp.java**
- Main application entry point
- UI layout and navigation
- Scene management

**UserProgress.java**
- Tracks user's learning progress
- Manages XP, levels, and achievements
- Handles daily streaks and statistics
- Save/load functionality

**CourseContent.java**
- Contains all chapter and topic data
- Organizes learning materials
- Provides search functionality

**Chapter.java / Topic.java / PracticeExercise.java**
- Data structures for course content
- Topic descriptions and code examples
- Practice problems and quizzes

**ClassDefinition.java**
- Represents Java classes with UML diagrams
- Stores methods, fields, constructors
- Learning materials and best practices

**UMLGenerator.java**
- Parses Java source code
- Generates UML class diagrams
- Extracts class structure automatically

**GamificationEngine.java**
- Manages achievement system
- Calculates levels and XP
- Generates daily challenges
- Skill tree visualization

**Achievement.java**
- Achievement definitions
- Tiered reward system (Bronze → Diamond)
- Unlock tracking

## Installation & Setup

### Prerequisites
- Java 11 or higher
- JavaFX SDK (if not included with your JDK)

### Running the Application

#### On Unix/Linux/Mac:
```bash
chmod +x run.sh
./run.sh
```

#### On Windows:
```bash
javac *.java
java JavaLearningApp
```

#### Manual Compilation:
```bash
# Compile all Java files
javac *.java

# Run the application
java JavaLearningApp
```

### If JavaFX is not included:
```bash
# Download JavaFX SDK from https://openjfx.io/
# Then run with module path:
java --module-path /path/to/javafx-sdk/lib --add-modules javafx.controls JavaLearningApp
```

## Usage Guide

### Navigation
- Use the left sidebar to navigate between different sections
- Click on any menu button to switch views

### Dashboard
- View your overall progress
- See current level and XP
- Check your daily streak
- View recent achievements

### Class Dictionary
- Search for Java classes
- View UML diagrams
- Read detailed descriptions
- Study code examples

### Study Mode
- Review chapter content
- Read key concepts
- View code examples
- Take notes

### Practice Mode
- Answer practice questions
- Get instant feedback
- Track your accuracy
- Earn XP for correct answers

### Daily Challenge
- Complete daily challenges for bonus XP
- Challenges based on your completed chapters
- New challenge every day

### Skill Tree
- Visualize your progress across topics
- See which skills are unlocked
- Track mastery percentage
- Plan your learning path

### Achievements
- View all available achievements
- See which ones you've unlocked
- Track progress toward locked achievements
- Earn XP rewards

## Customization

### Adding New Content
To add new topics or chapters, modify `CourseContent.java`:

```java
private void initializeChapterX() {
    Chapter ch = new Chapter(X, "Title", "Description");
    ch.addKeyConcept("Key concept 1");
    ch.addKeyConcept("Key concept 2");
    // Add topics, exercises, etc.
    chapters.put(X, ch);
}
```

### Adding Custom Classes to Dictionary
Use `UMLGenerator` to parse your own classes:

```java
String sourceCode = "public class MyClass { ... }";
ClassDefinition classDef = UMLGenerator.parseJavaClass(sourceCode);
courseContent.addClassDefinition("MyClass", classDef);
```

### Creating New Achievements
Add new achievements in `Achievement.AchievementFactory`:

```java
createAchievement("my_achievement", "Achievement Name", 
    "Description", "🎯", AchievementTier.GOLD)
```

## Data Persistence

User progress is automatically saved to `user_progress.dat` in the application directory.

To manually save/load:
```java
userProgress.save("user_progress.dat");
UserProgress loaded = UserProgress.load("user_progress.dat");
```

## Tips for Effective Learning

1. **Maintain Your Streak**: Log in daily to build momentum
2. **Complete Practice Problems**: Hands-on practice solidifies concepts
3. **Use the Dictionary**: Reference classes while coding
4. **Set Goals**: Use achievements as learning milestones
5. **Review Previous Chapters**: Revisit completed material for mastery

## Troubleshooting

**Issue**: Application won't start  
**Solution**: Ensure Java 11+ is installed and JavaFX is available

**Issue**: CSS not loading  
**Solution**: Make sure `styles.css` is in the same directory as the compiled classes

**Issue**: Progress not saving  
**Solution**: Check file permissions in the application directory

## Future Enhancements

- Export progress reports
- Code editor integration
- Peer challenge mode
- Custom quiz creation
- Mobile app version
- Integration with GitHub for project tracking

## Credits

Based on:
- "Introduction to Java Programming and Data Structures" by Y. Daniel Liang (13th Edition)
- Developed as a learning tool for intermediate Java programming courses

## License

Educational use only. Textbook content remains property of respective copyright holders.

---

**Version**: 1.0.0  
**Last Updated**: November 2025  
**Author**: Built with Claude AI for Java learning enhancement
