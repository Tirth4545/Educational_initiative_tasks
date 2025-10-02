import java.util.*;

interface AirTrafficControl {
    void requestLanding(Airplane airplane);
    void notifyLandingCompleted(Airplane airplane);
}

class ControlTower implements AirTrafficControl {
    private Queue<Airplane> queue = new LinkedList<>();
    private boolean runwayFree = true;

    public void requestLanding(Airplane airplane) {
        if (runwayFree) {
            System.out.println("ATC: " + airplane.getName() + " cleared to land.");
            runwayFree = false;
        } else {
            System.out.println("ATC: Runway busy. " + airplane.getName() + " added to queue.");
            queue.add(airplane);
        }
    }

    public void notifyLandingCompleted(Airplane airplane) {
        System.out.println(airplane.getName() + " has landed successfully.");
        runwayFree = true;
        if (!queue.isEmpty()) {
            Airplane next = queue.poll();
            requestLanding(next);
        }
    }
}

class Airplane {
    private String name;
    private AirTrafficControl atc;

    public Airplane(String name, AirTrafficControl atc) {
        this.name = name; this.atc = atc;
    }
    public String getName() { return name; }
    public void requestLanding() { atc.requestLanding(this); }
    public void landingCompleted() { atc.notifyLandingCompleted(this); }
}

public class MediatorDemo {
    public static void main(String[] args) {
        ControlTower tower = new ControlTower();
        Airplane a1 = new Airplane("Flight A1", tower);
        Airplane a2 = new Airplane("Flight B2", tower);
        Airplane a3 = new Airplane("Flight C3", tower);

        a1.requestLanding();
        a2.requestLanding();
        a1.landingCompleted();
        a3.requestLanding();
        a2.landingCompleted();
    }
}

