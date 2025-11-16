import java.util.*;

/**
 * Contains all course content from Liang's Introduction to Java Programming, 13e
 * Chapters 1-19, omitting Chapter 17 as per curriculum
 */
public class CourseContent {
    private Map<Integer, Chapter> chapters;
    private Map<String, Topic> topicIndex;
    private Map<String, ClassDefinition> classDictionary;
    
    public CourseContent() {
        this.chapters = new HashMap<>();
        this.topicIndex = new HashMap<>();
        this.classDictionary = new HashMap<>();
        initializeContent();
    }
    
    private void initializeContent() {
        // Initialize all chapters (1-19, omitting 17)
        initializeChapter1();
        initializeChapter2();
        initializeChapter3();
        initializeChapter4();
        initializeChapter5();
        initializeChapter6();
        initializeChapter7();
        initializeChapter8();
        initializeChapter9();
        initializeChapter10();
        initializeChapter11();
        initializeChapter12();
        initializeChapter13();
        initializeChapter14();
        initializeChapter15();
        initializeChapter16();
        initializeChapter18();
        initializeChapter19();
        
        // Build topic index for quick lookup
        buildTopicIndex();
    }
    
    private void initializeChapter1() {
        Chapter ch = new Chapter(1, "Introduction to Computers, Programs, and Java",
            "Fundamental concepts of programming and introduction to Java");
        ch.unlock();
        
        ch.addKeyConcept("What is a Computer?");
        ch.addKeyConcept("Programming Languages");
        ch.addKeyConcept("Operating Systems");
        ch.addKeyConcept("Java, World Wide Web, and Beyond");
        ch.addKeyConcept("The Java Language Specification, API, JDK, and IDE");
        ch.addKeyConcept("A Simple Java Program");
        ch.addKeyConcept("Creating, Compiling, and Executing a Java Program");
        
        Topic t1 = new Topic("ch1_intro", "Introduction to Java", 
            "Understanding the basics of Java programming");
        t1.setContent("Java is a high-level, object-oriented programming language...");
        ch.addTopic(t1);
        
        chapters.put(1, ch);
    }
    
    private void initializeChapter2() {
        Chapter ch = new Chapter(2, "Elementary Programming",
            "Variables, operators, and expressions");
        ch.unlock();
        
        ch.addKeyConcept("Variables and Primitive Data Types");
        ch.addKeyConcept("Reading Input from Console");
        ch.addKeyConcept("Identifiers");
        ch.addKeyConcept("Constants");
        ch.addKeyConcept("Numeric Operators");
        ch.addKeyConcept("Numeric Literals and Type Casting");
        ch.addKeyConcept("Software Development Process");
        
        chapters.put(2, ch);
    }
    
    private void initializeChapter3() {
        Chapter ch = new Chapter(3, "Selections",
            "Conditional statements and boolean logic");
        ch.unlock();
        
        ch.addKeyConcept("Boolean Data Type");
        ch.addKeyConcept("if Statements");
        ch.addKeyConcept("if-else Statements");
        ch.addKeyConcept("Nested if and Multi-Way if-else");
        ch.addKeyConcept("Logical Operators");
        ch.addKeyConcept("switch Statements");
        ch.addKeyConcept("Conditional Expressions");
        
        chapters.put(3, ch);
    }
    
    private void initializeChapter4() {
        Chapter ch = new Chapter(4, "Mathematical Functions, Characters, and Strings",
            "Working with Math class, characters, and strings");
        ch.unlock();
        
        ch.addKeyConcept("Common Mathematical Functions");
        ch.addKeyConcept("Character Data Type and Operations");
        ch.addKeyConcept("The String Type");
        ch.addKeyConcept("Case Studies");
        
        chapters.put(4, ch);
    }
    
    private void initializeChapter5() {
        Chapter ch = new Chapter(5, "Loops",
            "Repetition control structures");
        ch.unlock();
        
        ch.addKeyConcept("The while Loop");
        ch.addKeyConcept("The do-while Loop");
        ch.addKeyConcept("The for Loop");
        ch.addKeyConcept("Nested Loops");
        ch.addKeyConcept("Minimizing Numeric Errors");
        ch.addKeyConcept("Keywords break and continue");
        
        chapters.put(5, ch);
    }
    
    private void initializeChapter6() {
        Chapter ch = new Chapter(6, "Methods",
            "Defining and using methods");
        ch.unlock();
        
        ch.addKeyConcept("Defining Methods");
        ch.addKeyConcept("Calling Methods");
        ch.addKeyConcept("void vs. Value-Returning Methods");
        ch.addKeyConcept("Passing Parameters");
        ch.addKeyConcept("Overloading Methods");
        ch.addKeyConcept("Variable Scope");
        ch.addKeyConcept("Method Abstraction and Stepwise Refinement");
        
        chapters.put(6, ch);
    }
    
    private void initializeChapter7() {
        Chapter ch = new Chapter(7, "Single-Dimensional Arrays",
            "Arrays and array operations");
        ch.unlock();
        
        ch.addKeyConcept("Array Basics");
        ch.addKeyConcept("Copying Arrays");
        ch.addKeyConcept("Passing Arrays to Methods");
        ch.addKeyConcept("Returning Arrays from Methods");
        ch.addKeyConcept("Command-Line Arguments");
        ch.addKeyConcept("Searching Arrays");
        ch.addKeyConcept("Sorting Arrays");
        
        chapters.put(7, ch);
    }
    
    private void initializeChapter8() {
        Chapter ch = new Chapter(8, "Multidimensional Arrays",
            "Two-dimensional and multi-dimensional arrays");
        ch.unlock();
        
        ch.addKeyConcept("Declaring and Creating Two-Dimensional Arrays");
        ch.addKeyConcept("Obtaining Lengths and Accessing Elements");
        ch.addKeyConcept("Ragged Arrays");
        ch.addKeyConcept("Passing Two-Dimensional Arrays to Methods");
        
        chapters.put(8, ch);
    }
    
    private void initializeChapter9() {
        Chapter ch = new Chapter(9, "Objects and Classes",
            "Object-oriented programming fundamentals");
        ch.unlock();
        
        ch.addKeyConcept("Defining Classes for Objects");
        ch.addKeyConcept("Constructors");
        ch.addKeyConcept("Accessing Objects via Reference Variables");
        ch.addKeyConcept("Using Classes from Java Library");
        ch.addKeyConcept("Static Variables, Constants, and Methods");
        ch.addKeyConcept("Instance and Static Members");
        ch.addKeyConcept("Data Field Encapsulation");
        
        chapters.put(9, ch);
    }
    
    private void initializeChapter10() {
        Chapter ch = new Chapter(10, "Object-Oriented Thinking",
            "Advanced OOP concepts");
        ch.unlock();
        
        ch.addKeyConcept("Class Abstraction and Encapsulation");
        ch.addKeyConcept("Thinking in Objects");
        ch.addKeyConcept("Class Relationships");
        ch.addKeyConcept("Designing Classes");
        ch.addKeyConcept("Processing Primitive Data Type Values as Objects");
        ch.addKeyConcept("Automatic Conversion Between Primitive Types and Wrapper Classes");
        
        chapters.put(10, ch);
    }
    
    private void initializeChapter11() {
        Chapter ch = new Chapter(11, "Inheritance and Polymorphism",
            "Inheritance hierarchies and polymorphism");
        ch.unlock();
        
        ch.addKeyConcept("Superclasses and Subclasses");
        ch.addKeyConcept("Using the super Keyword");
        ch.addKeyConcept("Overriding Methods");
        ch.addKeyConcept("The Object Class and Its Methods");
        ch.addKeyConcept("Polymorphism and Dynamic Binding");
        ch.addKeyConcept("Casting Objects");
        ch.addKeyConcept("The ArrayList Class");
        ch.addKeyConcept("Protected Data and Methods");
        
        chapters.put(11, ch);
    }
    
    private void initializeChapter12() {
        Chapter ch = new Chapter(12, "Exception Handling and Text I/O",
            "Handling exceptions and file operations");
        ch.unlock();
        
        ch.addKeyConcept("Exception-Handling Overview");
        ch.addKeyConcept("Exception Types");
        ch.addKeyConcept("More on Exception Handling");
        ch.addKeyConcept("The File Class");
        ch.addKeyConcept("File Input and Output");
        ch.addKeyConcept("Reading Data from the Web");
        
        chapters.put(12, ch);
    }
    
    private void initializeChapter13() {
        Chapter ch = new Chapter(13, "Abstract Classes and Interfaces",
            "Abstract classes and interface design");
        ch.unlock();
        
        ch.addKeyConcept("Abstract Classes");
        ch.addKeyConcept("Interfaces");
        ch.addKeyConcept("The Comparable Interface");
        ch.addKeyConcept("The Cloneable Interface");
        ch.addKeyConcept("Interfaces vs. Abstract Classes");
        ch.addKeyConcept("Designing Classes and Interfaces");
        
        chapters.put(13, ch);
    }
    
    private void initializeChapter14() {
        Chapter ch = new Chapter(14, "JavaFX Basics",
            "Introduction to GUI programming with JavaFX");
        ch.unlock(); // Currently working on this
        
        ch.addKeyConcept("JavaFX: A Brief History");
        ch.addKeyConcept("The Basic Structure of a JavaFX Program");
        ch.addKeyConcept("Panes, UI Controls, and Shapes");
        ch.addKeyConcept("Property Binding");
        ch.addKeyConcept("Common Properties and Methods for Nodes");
        ch.addKeyConcept("The Color Class");
        ch.addKeyConcept("The Font Class");
        ch.addKeyConcept("Rotating, Scaling, and Animations");
        
        chapters.put(14, ch);
    }
    
    private void initializeChapter15() {
        Chapter ch = new Chapter(15, "Event-Driven Programming and Animations",
            "Handling events and creating animations");
        ch.unlock(); // Currently working on this
        
        ch.addKeyConcept("Events and Event Sources");
        ch.addKeyConcept("Registering Handlers and Handling Events");
        ch.addKeyConcept("Inner Classes");
        ch.addKeyConcept("Anonymous Inner Class Handlers");
        ch.addKeyConcept("Simplifying Event Handling Using Lambda Expressions");
        ch.addKeyConcept("Mouse Events");
        ch.addKeyConcept("Key Events");
        ch.addKeyConcept("Listeners for Observable Objects");
        ch.addKeyConcept("Animation");
        
        chapters.put(15, ch);
    }
    
    private void initializeChapter16() {
        Chapter ch = new Chapter(16, "JavaFX UI Controls and Multimedia",
            "Advanced JavaFX controls and multimedia");
        // Not unlocked yet - future content
        
        ch.addKeyConcept("Labeled and Label");
        ch.addKeyConcept("Button");
        ch.addKeyConcept("CheckBox");
        ch.addKeyConcept("RadioButton");
        ch.addKeyConcept("TextField");
        ch.addKeyConcept("TextArea");
        ch.addKeyConcept("ComboBox");
        ch.addKeyConcept("ListView");
        ch.addKeyConcept("ScrollBar");
        ch.addKeyConcept("Slider");
        ch.addKeyConcept("Playing Audio and Video");
        
        chapters.put(16, ch);
    }
    
    private void initializeChapter18() {
        Chapter ch = new Chapter(18, "Recursion",
            "Recursive algorithms and problem solving");
        // Not unlocked yet
        
        ch.addKeyConcept("Computing Factorials");
        ch.addKeyConcept("Computing Fibonacci Numbers");
        ch.addKeyConcept("Problem Solving Using Recursion");
        ch.addKeyConcept("Recursive Helper Methods");
        ch.addKeyConcept("Tower of Hanoi");
        ch.addKeyConcept("Fractals");
        ch.addKeyConcept("Recursion vs. Iteration");
        ch.addKeyConcept("Tail Recursion");
        
        chapters.put(18, ch);
    }
    
    private void initializeChapter19() {
        Chapter ch = new Chapter(19, "Generics",
            "Generic programming and type parameters");
        // Not unlocked yet
        
        ch.addKeyConcept("Motivations and Benefits");
        ch.addKeyConcept("Defining Generic Classes and Interfaces");
        ch.addKeyConcept("Generic Methods");
        ch.addKeyConcept("Raw Types and Backward Compatibility");
        ch.addKeyConcept("Wildcard Generic Types");
        ch.addKeyConcept("Erasure and Restrictions on Generics");
        
        chapters.put(19, ch);
    }
    
    private void buildTopicIndex() {
        for (Chapter chapter : chapters.values()) {
            for (Topic topic : chapter.getTopics()) {
                topicIndex.put(topic.getId(), topic);
            }
        }
    }
    
    // Getter methods
    public Chapter getChapter(int chapterNumber) {
        return chapters.get(chapterNumber);
    }
    
    public Topic getTopic(String topicId) {
        return topicIndex.get(topicId);
    }
    
    public List<Chapter> getAllChapters() {
        List<Chapter> chapterList = new ArrayList<>(chapters.values());
        chapterList.sort((c1, c2) -> Integer.compare(c1.getChapterNumber(), c2.getChapterNumber()));
        return chapterList;
    }
    
    public List<Chapter> getCompletedChapters(Set<Integer> completedChapterNumbers) {
        List<Chapter> completed = new ArrayList<>();
        for (int num : completedChapterNumbers) {
            if (chapters.containsKey(num)) {
                completed.add(chapters.get(num));
            }
        }
        return completed;
    }
    
    public List<Chapter> getCurrentChapters(Set<Integer> currentChapterNumbers) {
        List<Chapter> current = new ArrayList<>();
        for (int num : currentChapterNumbers) {
            if (chapters.containsKey(num)) {
                current.add(chapters.get(num));
            }
        }
        return current;
    }
    
    public void addClassDefinition(String className, ClassDefinition def) {
        classDictionary.put(className, def);
    }
    
    public ClassDefinition getClassDefinition(String className) {
        return classDictionary.get(className);
    }
    
    public Map<String, ClassDefinition> getClassDictionary() {
        return classDictionary;
    }
    
    /**
     * Search for topics by keyword
     */
    public List<Topic> searchTopics(String keyword) {
        List<Topic> results = new ArrayList<>();
        String lowerKeyword = keyword.toLowerCase();
        
        for (Topic topic : topicIndex.values()) {
            if (topic.getTitle().toLowerCase().contains(lowerKeyword) ||
                topic.getDescription().toLowerCase().contains(lowerKeyword)) {
                results.add(topic);
            }
        }
        
        return results;
    }
}
