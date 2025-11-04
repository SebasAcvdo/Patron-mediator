package smarthome;

public class Door extends Device {
    private boolean open = false;

    public Door(SmartHomeHub hub, String name) {
        super(hub, name);
    }

    public void open() {
        if (!open) {
            open = true;
            System.out.println("[Door] -> Puerta abierta");
        }
    }

    public void close() {
        if (open) {
            open = false;
            System.out.println("[Door] -> Puerta cerrada");
        }
    }
}
