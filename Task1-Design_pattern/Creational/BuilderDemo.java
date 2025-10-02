class Robot {
    private String head;
    private String body;
    private String legs;

    private Robot(RobotBuilder builder) {
        this.head = builder.head;
        this.body = builder.body;
        this.legs = builder.legs;
    }

    public String toString() {
        return "Robot [Head=" + head + ", Body=" + body + ", Legs=" + legs + "]";
    }

    static class RobotBuilder {
        private String head;
        private String body;
        private String legs;

        public RobotBuilder setHead(String head) { this.head = head; return this; }
        public RobotBuilder setBody(String body) { this.body = body; return this; }
        public RobotBuilder setLegs(String legs) { this.legs = legs; return this; }

        public Robot build() { return new Robot(this); }
    }
}

public class BuilderDemo {
    public static void main(String[] args) {
        Robot r1 = new Robot.RobotBuilder()
                        .setHead("AI Camera")
                        .setBody("Steel Frame")
                        .setLegs("Wheels")
                        .build();

        Robot r2 = new Robot.RobotBuilder()
                        .setHead("Sensor Head")
                        .setBody("Plastic Body")
                        .build();

        System.out.println(r1);
        System.out.println(r2);
    }
}


