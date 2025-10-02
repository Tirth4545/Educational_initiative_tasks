
import java.util.ArrayList;
import java.util.List;

public class Classroom {
    private String name;
    private List<Student> students = new ArrayList<>();
    private List<Assignment> assignments = new ArrayList<>();

    public Classroom(String name) {
        this.name = name;
    }

    public String getName() { return name; }

    public void addStudent(Student s) { students.add(s); }
    public void addAssignment(Assignment a) { assignments.add(a); }

    public List<Student> getStudents() { return students; }
    public List<Assignment> getAssignments() { return assignments; }

    @Override
    public String toString() {
        return "Classroom[Name=" + name +
               ", Students=" + students.size() +
               ", Assignments=" + assignments.size() + "]";
    }
}
