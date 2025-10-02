interface Device {
    void powerOn();
    void powerOff();
}

class TV implements Device {
    public void powerOn() { System.out.println("TV is ON"); }
    public void powerOff() { System.out.println("TV is OFF"); }
}

class Projector implements Device {
    public void powerOn() { System.out.println("Projector is ON"); }
    public void powerOff() { System.out.println("Projector is OFF"); }
}

abstract class Remote {
    protected Device device;
    public Remote(Device device) { this.device = device; }
    abstract void togglePower();
}

class SimpleRemote extends Remote {
    private boolean on = false;
    public SimpleRemote(Device device) { super(device); }
    public void togglePower() {
        if (on) { device.powerOff(); }
        else { device.powerOn(); }
        on = !on;
    }
}

public class BridgeDemo {
    public static void main(String[] args) {
        Remote remote = new SimpleRemote(new TV());
        remote.togglePower();
        remote.togglePower();

        Remote remote2 = new SimpleRemote(new Projector());
        remote2.togglePower();
    }
}

