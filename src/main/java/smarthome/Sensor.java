package smarthome;

public class Sensor extends Device {
    public Sensor(SmartHomeHub hub, String name) {
        super(hub, name);
    }

    public void detectMotion() {
        System.out.println("[Sensor] -> Movimiento detectado");
        hub.notify(this, "motion");
    }

    public void noMotion() {
        System.out.println("[Sensor] -> Sin movimiento");
        hub.notify(this, "no-motion");
    }
}
