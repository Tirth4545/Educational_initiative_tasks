class DNA implements Cloneable {
    private String sequence;

    public DNA(String sequence) {
        this.sequence = sequence;
    }

    public String getSequence() { return sequence; }

    public DNA clone() {
        try {
            return (DNA) super.clone();
        } catch (CloneNotSupportedException e) {
            return null;
        }
    }

    public String toString() {
        return "DNA Sequence: " + sequence;
    }
}

public class PrototypeDemo {
    public static void main(String[] args) {
        DNA original = new DNA("ATCGGCTA");
        DNA clone1 = original.clone();
        DNA clone2 = original.clone();

        System.out.println("Original: " + original);
        System.out.println("Clone 1: " + clone1);
        System.out.println("Clone 2: " + clone2);
    }
}
