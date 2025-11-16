import java.util.*;

/**
 * Represents a class definition with UML diagram and implementation details
 */
public class ClassDefinition {
    private String className;
    private String packageName;
    private String description;
    private String purpose;
    
    // Class structure
    private List<String> interfaces;
    private String superclass;
    private List<Field> fields;
    private List<Method> methods;
    private List<Constructor> constructors;
    
    // UML information
    private String umlDiagram;
    private String relationship; // inheritance, composition, aggregation, etc.
    
    // Learning materials
    private List<String> keyPoints;
    private List<String> commonMistakes;
    private List<String> bestPractices;
    private List<CodeExample> examples;
    
    // Metadata
    private int chapterIntroduced;
    private DifficultyLevel difficulty;
    
    public enum DifficultyLevel {
        BEGINNER, INTERMEDIATE, ADVANCED
    }
    
    public ClassDefinition(String className, String description) {
        this.className = className;
        this.description = description;
        this.interfaces = new ArrayList<>();
        this.fields = new ArrayList<>();
        this.methods = new ArrayList<>();
        this.constructors = new ArrayList<>();
        this.keyPoints = new ArrayList<>();
        this.commonMistakes = new ArrayList<>();
        this.bestPractices = new ArrayList<>();
        this.examples = new ArrayList<>();
        this.difficulty = DifficultyLevel.INTERMEDIATE;
    }
    
    // Inner classes for structure
    public static class Field {
        String visibility; // public, private, protected
        String type;
        String name;
        String defaultValue;
        boolean isStatic;
        boolean isFinal;
        
        public Field(String visibility, String type, String name) {
            this.visibility = visibility;
            this.type = type;
            this.name = name;
            this.isStatic = false;
            this.isFinal = false;
        }
        
        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(visibility).append(" ");
            if (isStatic) sb.append("static ");
            if (isFinal) sb.append("final ");
            sb.append(type).append(" ").append(name);
            if (defaultValue != null) {
                sb.append(" = ").append(defaultValue);
            }
            return sb.toString();
        }
    }
    
    public static class Method {
        String visibility;
        String returnType;
        String name;
        List<Parameter> parameters;
        String description;
        boolean isStatic;
        boolean isAbstract;
        boolean isFinal;
        String implementation;
        
        public Method(String visibility, String returnType, String name) {
            this.visibility = visibility;
            this.returnType = returnType;
            this.name = name;
            this.parameters = new ArrayList<>();
            this.isStatic = false;
            this.isAbstract = false;
            this.isFinal = false;
        }
        
        public void addParameter(String type, String name) {
            parameters.add(new Parameter(type, name));
        }
        
        public String getSignature() {
            StringBuilder sb = new StringBuilder();
            sb.append(visibility).append(" ");
            if (isStatic) sb.append("static ");
            if (isAbstract) sb.append("abstract ");
            if (isFinal) sb.append("final ");
            sb.append(returnType).append(" ").append(name).append("(");
            
            for (int i = 0; i < parameters.size(); i++) {
                if (i > 0) sb.append(", ");
                sb.append(parameters.get(i));
            }
            sb.append(")");
            return sb.toString();
        }
    }
    
    public static class Constructor {
        String visibility;
        String className;
        List<Parameter> parameters;
        String description;
        String implementation;
        
        public Constructor(String visibility, String className) {
            this.visibility = visibility;
            this.className = className;
            this.parameters = new ArrayList<>();
        }
        
        public void addParameter(String type, String name) {
            parameters.add(new Parameter(type, name));
        }
        
        public String getSignature() {
            StringBuilder sb = new StringBuilder();
            sb.append(visibility).append(" ").append(className).append("(");
            
            for (int i = 0; i < parameters.size(); i++) {
                if (i > 0) sb.append(", ");
                sb.append(parameters.get(i));
            }
            sb.append(")");
            return sb.toString();
        }
    }
    
    public static class Parameter {
        String type;
        String name;
        
        public Parameter(String type, String name) {
            this.type = type;
            this.name = name;
        }
        
        @Override
        public String toString() {
            return type + " " + name;
        }
    }
    
    public static class CodeExample {
        String title;
        String code;
        String explanation;
        String output;
        
        public CodeExample(String title, String code, String explanation) {
            this.title = title;
            this.code = code;
            this.explanation = explanation;
        }
    }
    
    // Setters
    public void setPackageName(String packageName) { this.packageName = packageName; }
    public void setPurpose(String purpose) { this.purpose = purpose; }
    public void setSuperclass(String superclass) { this.superclass = superclass; }
    public void setUMLDiagram(String umlDiagram) { this.umlDiagram = umlDiagram; }
    public void setRelationship(String relationship) { this.relationship = relationship; }
    public void setChapterIntroduced(int chapter) { this.chapterIntroduced = chapter; }
    public void setDifficulty(DifficultyLevel difficulty) { this.difficulty = difficulty; }
    
    // Adders
    public void addInterface(String interfaceName) { interfaces.add(interfaceName); }
    public void addField(Field field) { fields.add(field); }
    public void addMethod(Method method) { methods.add(method); }
    public void addConstructor(Constructor constructor) { constructors.add(constructor); }
    public void addKeyPoint(String point) { keyPoints.add(point); }
    public void addCommonMistake(String mistake) { commonMistakes.add(mistake); }
    public void addBestPractice(String practice) { bestPractices.add(practice); }
    public void addExample(CodeExample example) { examples.add(example); }
    
    // Getters
    public String getClassName() { return className; }
    public String getPackageName() { return packageName; }
    public String getDescription() { return description; }
    public String getPurpose() { return purpose; }
    public List<String> getInterfaces() { return interfaces; }
    public String getSuperclass() { return superclass; }
    public List<Field> getFields() { return fields; }
    public List<Method> getMethods() { return methods; }
    public List<Constructor> getConstructors() { return constructors; }
    public String getUMLDiagram() { return umlDiagram; }
    public String getRelationship() { return relationship; }
    public List<String> getKeyPoints() { return keyPoints; }
    public List<String> getCommonMistakes() { return commonMistakes; }
    public List<String> getBestPractices() { return bestPractices; }
    public List<CodeExample> getExamples() { return examples; }
    public int getChapterIntroduced() { return chapterIntroduced; }
    public DifficultyLevel getDifficulty() { return difficulty; }
    
    /**
     * Generates a text-based UML representation
     */
    public String generateTextUML() {
        StringBuilder sb = new StringBuilder();
        
        sb.append("┌─────────────────────────────────────────┐\n");
        sb.append("│ ").append(className);
        if (packageName != null) {
            sb.append(" (").append(packageName).append(")");
        }
        sb.append("\n");
        sb.append("├─────────────────────────────────────────┤\n");
        
        // Fields
        if (!fields.isEmpty()) {
            for (Field field : fields) {
                String symbol = getVisibilitySymbol(field.visibility);
                sb.append("│ ").append(symbol).append(" ").append(field.name)
                  .append(": ").append(field.type).append("\n");
            }
            sb.append("├─────────────────────────────────────────┤\n");
        }
        
        // Methods
        if (!methods.isEmpty()) {
            for (Method method : methods) {
                String symbol = getVisibilitySymbol(method.visibility);
                sb.append("│ ").append(symbol).append(" ").append(method.name).append("(");
                for (int i = 0; i < method.parameters.size(); i++) {
                    if (i > 0) sb.append(", ");
                    sb.append(method.parameters.get(i).type);
                }
                sb.append("): ").append(method.returnType).append("\n");
            }
        }
        
        sb.append("└─────────────────────────────────────────┘\n");
        
        // Inheritance and interfaces
        if (superclass != null) {
            sb.append("\n    extends ").append(superclass);
        }
        if (!interfaces.isEmpty()) {
            sb.append("\n    implements ").append(String.join(", ", interfaces));
        }
        
        return sb.toString();
    }
    
    private String getVisibilitySymbol(String visibility) {
        switch (visibility.toLowerCase()) {
            case "public": return "+";
            case "private": return "-";
            case "protected": return "#";
            case "package": return "~";
            default: return " ";
        }
    }
    
    @Override
    public String toString() {
        return className + " - " + description;
    }
}
