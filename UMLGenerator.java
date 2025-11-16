import java.util.*;
import java.util.regex.*;

/**
 * Generates UML class diagrams and ClassDefinition objects from Java source code
 */
public class UMLGenerator {
    
    /**
     * Parse Java source code and generate a ClassDefinition
     */
    public static ClassDefinition parseJavaClass(String sourceCode) {
        ClassDefinition classDef = null;
        
        // Extract class name and description
        String className = extractClassName(sourceCode);
        String classDescription = extractClassJavadoc(sourceCode);
        
        if (className != null) {
            classDef = new ClassDefinition(className, 
                classDescription != null ? classDescription : "");
            
            // Extract package
            String packageName = extractPackage(sourceCode);
            if (packageName != null) {
                classDef.setPackageName(packageName);
            }
            
            // Extract superclass
            String superclass = extractSuperclass(sourceCode);
            if (superclass != null) {
                classDef.setSuperclass(superclass);
            }
            
            // Extract interfaces
            List<String> interfaces = extractInterfaces(sourceCode);
            for (String iface : interfaces) {
                classDef.addInterface(iface);
            }
            
            // Extract fields
            List<ClassDefinition.Field> fields = extractFields(sourceCode);
            for (ClassDefinition.Field field : fields) {
                classDef.addField(field);
            }
            
            // Extract constructors
            List<ClassDefinition.Constructor> constructors = extractConstructors(sourceCode, className);
            for (ClassDefinition.Constructor constructor : constructors) {
                classDef.addConstructor(constructor);
            }
            
            // Extract methods
            List<ClassDefinition.Method> methods = extractMethods(sourceCode);
            for (ClassDefinition.Method method : methods) {
                classDef.addMethod(method);
            }
            
            // Generate UML diagram
            classDef.setUMLDiagram(classDef.generateTextUML());
        }
        
        return classDef;
    }
    
    private static String extractClassName(String sourceCode) {
        // Match: public class ClassName, class ClassName, public abstract class ClassName, etc.
        Pattern pattern = Pattern.compile(
            "(?:public\\s+)?(?:abstract\\s+)?(?:final\\s+)?class\\s+(\\w+)");
        Matcher matcher = pattern.matcher(sourceCode);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return null;
    }
    
    private static String extractClassJavadoc(String sourceCode) {
        // Match javadoc comment before class declaration
        Pattern pattern = Pattern.compile(
            "/\\*\\*([^*]|\\*(?!/))*\\*/\\s*(?:public\\s+)?(?:abstract\\s+)?(?:final\\s+)?class");
        Matcher matcher = pattern.matcher(sourceCode);
        if (matcher.find()) {
            String javadoc = matcher.group(0);
            // Extract just the description
            javadoc = javadoc.replaceAll("/\\*\\*", "")
                           .replaceAll("\\*/.*", "")
                           .replaceAll("\\*", "")
                           .trim();
            return javadoc.split("\n")[0]; // Get first line
        }
        return null;
    }
    
    private static String extractPackage(String sourceCode) {
        Pattern pattern = Pattern.compile("package\\s+([\\w.]+);");
        Matcher matcher = pattern.matcher(sourceCode);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return null;
    }
    
    private static String extractSuperclass(String sourceCode) {
        Pattern pattern = Pattern.compile("class\\s+\\w+\\s+extends\\s+(\\w+)");
        Matcher matcher = pattern.matcher(sourceCode);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return null;
    }
    
    private static List<String> extractInterfaces(String sourceCode) {
        List<String> interfaces = new ArrayList<>();
        Pattern pattern = Pattern.compile("implements\\s+([\\w,\\s]+)");
        Matcher matcher = pattern.matcher(sourceCode);
        if (matcher.find()) {
            String interfacesList = matcher.group(1);
            for (String iface : interfacesList.split(",")) {
                interfaces.add(iface.trim());
            }
        }
        return interfaces;
    }
    
    private static List<ClassDefinition.Field> extractFields(String sourceCode) {
        List<ClassDefinition.Field> fields = new ArrayList<>();
        
        // Match field declarations
        Pattern pattern = Pattern.compile(
            "(private|public|protected)\\s+(static\\s+)?(final\\s+)?([\\w<>]+)\\s+(\\w+)\\s*(?:=\\s*([^;]+))?;");
        Matcher matcher = pattern.matcher(sourceCode);
        
        while (matcher.find()) {
            String visibility = matcher.group(1);
            boolean isStatic = matcher.group(2) != null;
            boolean isFinal = matcher.group(3) != null;
            String type = matcher.group(4);
            String name = matcher.group(5);
            String defaultValue = matcher.group(6);
            
            ClassDefinition.Field field = new ClassDefinition.Field(visibility, type, name);
            field.isStatic = isStatic;
            field.isFinal = isFinal;
            if (defaultValue != null) {
                field.defaultValue = defaultValue.trim();
            }
            fields.add(field);
        }
        
        return fields;
    }
    
    private static List<ClassDefinition.Constructor> extractConstructors(String sourceCode, String className) {
        List<ClassDefinition.Constructor> constructors = new ArrayList<>();
        
        if (className == null) return constructors;
        
        // Match constructor declarations
        Pattern pattern = Pattern.compile(
            "(private|public|protected)\\s+" + className + "\\s*\\(([^)]*)\\)");
        Matcher matcher = pattern.matcher(sourceCode);
        
        while (matcher.find()) {
            String visibility = matcher.group(1);
            String params = matcher.group(2);
            
            ClassDefinition.Constructor constructor = 
                new ClassDefinition.Constructor(visibility, className);
            
            // Parse parameters
            if (params != null && !params.trim().isEmpty()) {
                String[] paramList = params.split(",");
                for (String param : paramList) {
                    param = param.trim();
                    String[] parts = param.split("\\s+");
                    if (parts.length >= 2) {
                        String type = parts[0];
                        String name = parts[1];
                        constructor.addParameter(type, name);
                    }
                }
            }
            
            constructors.add(constructor);
        }
        
        return constructors;
    }
    
    private static List<ClassDefinition.Method> extractMethods(String sourceCode) {
        List<ClassDefinition.Method> methods = new ArrayList<>();
        
        // Match method declarations
        Pattern pattern = Pattern.compile(
            "(private|public|protected)\\s+(static\\s+)?(abstract\\s+)?(final\\s+)?([\\w<>]+)\\s+(\\w+)\\s*\\(([^)]*)\\)");
        Matcher matcher = pattern.matcher(sourceCode);
        
        while (matcher.find()) {
            String visibility = matcher.group(1);
            boolean isStatic = matcher.group(2) != null;
            boolean isAbstract = matcher.group(3) != null;
            boolean isFinal = matcher.group(4) != null;
            String returnType = matcher.group(5);
            String methodName = matcher.group(6);
            String params = matcher.group(7);
            
            ClassDefinition.Method method = 
                new ClassDefinition.Method(visibility, returnType, methodName);
            method.isStatic = isStatic;
            method.isAbstract = isAbstract;
            method.isFinal = isFinal;
            
            // Parse parameters
            if (params != null && !params.trim().isEmpty()) {
                String[] paramList = params.split(",");
                for (String param : paramList) {
                    param = param.trim();
                    String[] parts = param.split("\\s+");
                    if (parts.length >= 2) {
                        String type = parts[0];
                        String name = parts[1];
                        method.addParameter(type, name);
                    }
                }
            }
            
            methods.add(method);
        }
        
        return methods;
    }
    
    /**
     * Generate a simple UML diagram from a ClassDefinition
     */
    public static String generateUMLDiagram(ClassDefinition classDef) {
        return classDef.generateTextUML();
    }
    
    /**
     * Example: Create a sample ClassDefinition for demonstration
     */
    public static ClassDefinition createSampleClass() {
        ClassDefinition classDef = new ClassDefinition("Student", 
            "Represents a student with name, ID, and GPA");
        
        classDef.setPackageName("edu.university.model");
        classDef.setSuperclass("Person");
        classDef.addInterface("Comparable<Student>");
        
        // Add fields
        ClassDefinition.Field idField = new ClassDefinition.Field("private", "String", "studentId");
        ClassDefinition.Field gpaField = new ClassDefinition.Field("private", "double", "gpa");
        ClassDefinition.Field nameField = new ClassDefinition.Field("private", "String", "name");
        
        classDef.addField(idField);
        classDef.addField(gpaField);
        classDef.addField(nameField);
        
        // Add constructor
        ClassDefinition.Constructor constructor = 
            new ClassDefinition.Constructor("public", "Student");
        constructor.addParameter("String", "studentId");
        constructor.addParameter("String", "name");
        constructor.addParameter("double", "gpa");
        classDef.addConstructor(constructor);
        
        // Add methods
        ClassDefinition.Method getGPA = 
            new ClassDefinition.Method("public", "double", "getGPA");
        classDef.addMethod(getGPA);
        
        ClassDefinition.Method setGPA = 
            new ClassDefinition.Method("public", "void", "setGPA");
        setGPA.addParameter("double", "gpa");
        classDef.addMethod(setGPA);
        
        ClassDefinition.Method compareTo = 
            new ClassDefinition.Method("public", "int", "compareTo");
        compareTo.addParameter("Student", "other");
        classDef.addMethod(compareTo);
        
        // Add learning materials
        classDef.addKeyPoint("Encapsulates student information");
        classDef.addKeyPoint("Implements Comparable for sorting");
        classDef.addKeyPoint("Extends Person for code reuse");
        
        classDef.addBestPractice("Use private fields with public getters/setters");
        classDef.addBestPractice("Implement equals() and hashCode() along with compareTo()");
        
        classDef.setChapterIntroduced(9);
        classDef.setDifficulty(ClassDefinition.DifficultyLevel.INTERMEDIATE);
        
        // Generate UML
        classDef.setUMLDiagram(classDef.generateTextUML());
        
        return classDef;
    }
}
