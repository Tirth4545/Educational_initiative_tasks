import java.util.*;
import entities.*;

public class ClassroomManager {
    private static ClassroomManager instance;
    private Map<String, Classroom> classrooms = new HashMap<>();

    private ClassroomManager() {}

    public static ClassroomManager getInstance() {
        if (instance == null) {
            instance = new ClassroomManager();
        }
        return instance;
    }

    public void addClassroom(String name) {
        if (classrooms.containsKey(name)) {
            System.out.println("Classroom already exists!");
        } else {
            classrooms.put(name, EntityFactory.createClassroom(name));
            System.out.println("Classroom " + name + " created.");
        }
    }

    public void addStudent(String className, String id, String name) {
        Classroom c = classrooms.get(className);
        if (c == null) {
            System.out.println("Classroom not found!");
            return;
        }
        c.addStudent(EntityFactory.createStudent(id, name));
        System.out.println("Student " + name + " added to " + className);
    }

    public void addAssignment(String className, String title, String details) {
        Classroom c = classrooms.get(className);
        if (c == null) {
            System.out.println("Classroom not found!");
            return;
        }
        c.addAssignment(EntityFactory.createAssignment(title, details));
        System.out.println("Assignment '" + title + "' added to " + className);
    }

    public void submitAssignment(String className, String studentId, String title) {
        Classroom c = classrooms.get(className);
        if (c == null) {
            System.out.println("Classroom not found!");
            return;
        }
        for (Assignment a : c.getAssignments()) {
            if (a.toString().contains(title)) {
                a.markSubmitted();
                System.out.println("Student " + studentId + " submitted " + title);
                return;
            }
        }
        System.out.println("Assignment not found!");
    }

    public void listClassrooms() {
        if (classrooms.isEmpty()) {
            System.out.println("No classrooms available.");
            return;
        }
        for (Classroom c : classrooms.values()) {
            System.out.println(c);
        }
    }

    public void listStudents(String className) {
        Classroom c = classrooms.get(className);
        if (c == null) {
            System.out.println("Classroom not found!");
            return;
        }
        System.out.println("Students in " + className + ":");
        for (Student s : c.getStudents()) {
            System.out.println(s);
        }
    }

    public void listAssignments(String className) {
        Classroom c = classrooms.get(className);
        if (c == null) {
            System.out.println("Classroom not found!");
            return;
        }
        System.out.println("Assignments in " + className + ":");
        for (Assignment a : c.getAssignments()) {
            System.out.println(a);
        }
    }
}

