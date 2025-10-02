javac Task1_DesignPatterns/behavioral/ChainOfResponsibilityDemo.javaimport java.util.Scanner;

public class VirtualClassroomApp {
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        ClassroomManager manager = ClassroomManager.getInstance();
        boolean running = true;

        while (running) {
            System.out.println("\n==== Virtual Classroom Manager ====");
            System.out.println("1. Add Classroom");
            System.out.println("2. Add Student");
            System.out.println("3. Add Assignment");
            System.out.println("4. Submit Assignment");
            System.out.println("5. List Classrooms");
            System.out.println("6. List Students");
            System.out.println("7. List Assignments");
            System.out.println("0. Exit");
            System.out.print("Choose: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter classroom name: ");
                    manager.addClassroom(sc.nextLine());
                    break;
                case 2:
                    System.out.print("Enter classroom name: ");
                    String cName = sc.nextLine();
                    System.out.print("Enter student ID: ");
                    String id = sc.nextLine();
                    System.out.print("Enter student Name: ");
                    String name = sc.nextLine();
                    manager.addStudent(cName, id, name);
                    break;
                case 3:
                    System.out.print("Enter classroom name: ");
                    String cl = sc.nextLine();
                    System.out.print("Enter assignment title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter assignment details: ");
                    String details = sc.nextLine();
                    manager.addAssignment(cl, title, details);
                    break;
                case 4:
                    System.out.print("Enter classroom name: ");
                    String c2 = sc.nextLine();
                    System.out.print("Enter student ID: ");
                    String sId = sc.nextLine();
                    System.out.print("Enter assignment title: ");
                    String t = sc.nextLine();
                    manager.submitAssignment(c2, sId, t);
                    break;
                case 5:
                    manager.listClassrooms();
                    break;
                case 6:
                    System.out.print("Enter classroom name: ");
                    manager.listStudents(sc.nextLine());
                    break;
                case 7:
                    System.out.print("Enter classroom name: ");
                    manager.listAssignments(sc.nextLine());
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        }
        System.out.println("Exiting... Goodbye!");
    }
}

