package smarthome;

public class AirConditioner extends Device {
    private boolean active = false;

    public AirConditioner(SmartHomeHub hub, String name) {
        super(hub, name);
    }

    public void activate() {
        if (!active) {
            active = true;
            System.out.println("[Air] -> Aire activado");
        }
    }

    public void deactivate() {
        if (active) {
            active = false;
            System.out.println("[Air] -> Aire desactivado");
        }
    }
}
