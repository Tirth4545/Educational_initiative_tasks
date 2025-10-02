package entities;

public class Assignment {
    private String title;
    private String details;
    private boolean submitted;

    public Assignment(String title, String details) {
        this.title = title;
        this.details = details;
        this.submitted = false;
    }

    public void markSubmitted() { this.submitted = true; }
    public boolean isSubmitted() { return submitted; }

    @Override
    public String toString() {
        return "Assignment[Title=" + title + ", Submitted=" + submitted + "]";
    }
}

