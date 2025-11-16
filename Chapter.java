import java.util.*;

/**
 * Represents a chapter in the Liang Java textbook
 */
public class Chapter {
    private int chapterNumber;
    private String title;
    private String description;
    private List<Topic> topics;
    private List<String> keyConc epts;
    private List<PracticeExercise> exercises;
    private boolean unlocked;
    
    public Chapter(int chapterNumber, String title, String description) {
        this.chapterNumber = chapterNumber;
        this.title = title;
        this.description = description;
        this.topics = new ArrayList<>();
        this.keyConcepts = new ArrayList<>();
        this.exercises = new ArrayList<>();
        this.unlocked = false;
    }
    
    public void addTopic(Topic topic) {
        topics.add(topic);
    }
    
    public void addKeyConcept(String concept) {
        keyConcepts.add(concept);
    }
    
    public void addExercise(PracticeExercise exercise) {
        exercises.add(exercise);
    }
    
    // Getters
    public int getChapterNumber() { return chapterNumber; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public List<Topic> getTopics() { return topics; }
    public List<String> getKeyConcepts() { return keyConcepts; }
    public List<PracticeExercise> getExercises() { return exercises; }
    public boolean isUnlocked() { return unlocked; }
    
    public void unlock() { this.unlocked = true; }
    
    public String getFullTitle() {
        return "Chapter " + chapterNumber + ": " + title;
    }
    
    @Override
    public String toString() {
        return getFullTitle();
    }
}

/**
 * Represents a topic within a chapter
 */
class Topic {
    private String id;
    private String title;
    private String description;
    private String content;
    private List<String> codeExamples;
    private List<String> keyPoints;
    private String umlDiagram; // Path or text representation
    private DifficultyLevel difficulty;
    
    public enum DifficultyLevel {
        BEGINNER, INTERMEDIATE, ADVANCED
    }
    
    public Topic(String id, String title, String description) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.codeExamples = new ArrayList<>();
        this.keyPoints = new ArrayList<>();
        this.difficulty = DifficultyLevel.INTERMEDIATE;
    }
    
    public void setContent(String content) { this.content = content; }
    public void addCodeExample(String code) { codeExamples.add(code); }
    public void addKeyPoint(String point) { keyPoints.add(point); }
    public void setUMLDiagram(String diagram) { this.umlDiagram = diagram; }
    public void setDifficulty(DifficultyLevel difficulty) { this.difficulty = difficulty; }
    
    // Getters
    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getContent() { return content; }
    public List<String> getCodeExamples() { return codeExamples; }
    public List<String> getKeyPoints() { return keyPoints; }
    public String getUMLDiagram() { return umlDiagram; }
    public DifficultyLevel getDifficulty() { return difficulty; }
}

/**
 * Represents a practice exercise
 */
class PracticeExercise {
    private String id;
    private String question;
    private List<String> options; // For multiple choice
    private String correctAnswer;
    private String explanation;
    private ExerciseType type;
    private int pointValue;
    
    public enum ExerciseType {
        MULTIPLE_CHOICE,
        CODE_COMPLETION,
        DEBUG_CODE,
        WRITE_CODE,
        TRUE_FALSE
    }
    
    public PracticeExercise(String id, String question, ExerciseType type) {
        this.id = id;
        this.question = question;
        this.type = type;
        this.options = new ArrayList<>();
        this.pointValue = 10;
    }
    
    public void addOption(String option) { options.add(option); }
    public void setCorrectAnswer(String answer) { this.correctAnswer = answer; }
    public void setExplanation(String explanation) { this.explanation = explanation; }
    public void setPointValue(int points) { this.pointValue = points; }
    
    public boolean checkAnswer(String userAnswer) {
        return correctAnswer.equals(userAnswer);
    }
    
    // Getters
    public String getId() { return id; }
    public String getQuestion() { return question; }
    public List<String> getOptions() { return options; }
    public String getCorrectAnswer() { return correctAnswer; }
    public String getExplanation() { return explanation; }
    public ExerciseType getType() { return type; }
    public int getPointValue() { return pointValue; }
}
