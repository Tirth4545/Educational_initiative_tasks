abstract class Approver {
    protected Approver next;
    public void setNext(Approver next) { this.next = next; }
    public abstract void approve(String studentName, double score);
}

class ScreeningOfficer extends Approver {
    public void approve(String studentName, double score) {
        if (score >= 50) {
            System.out.println("Screening Officer approved " + studentName);
            if (next != null) next.approve(studentName, score);
        } else {
            System.out.println("Rejected by Screening Officer: " + studentName);
        }
    }
}

class DepartmentHead extends Approver {
    public void approve(String studentName, double score) {
        if (score >= 70) {
            System.out.println("Department Head approved " + studentName);
            if (next != null) next.approve(studentName, score);
        } else {
            System.out.println("Rejected by Department Head: " + studentName);
        }
    }
}

class Dean extends Approver {
    public void approve(String studentName, double score) {
        if (score >= 85) {
            System.out.println("Dean gave final approval for " + studentName);
        } else {
            System.out.println("Rejected by Dean: " + studentName);
        }
    }
}

public class ChainofResponsibilityDemo {
    public static void main(String[] args) {
        Approver screening = new ScreeningOfficer();
        Approver deptHead = new DepartmentHead();
        Approver dean = new Dean();

        screening.setNext(deptHead);
        deptHead.setNext(dean);

        screening.approve("Alice", 90);
        screening.approve("Bob", 65);
        screening.approve("Charlie", 40);
    }
}


public class ChainofResponsibilityDemo {
    public static void main(String[] args) {
        Approver screening = new ScreeningOfficer();
        Approver deptHead = new DepartmentHead();
        Approver dean = new Dean();

        screening.setNext(deptHead);
        deptHead.setNext(dean);

        screening.approve("Alice", 90);
        screening.approve("Bob", 65);
        screening.approve("Charlie", 40);
    }
}
