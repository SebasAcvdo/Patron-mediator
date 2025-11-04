package smarthome;

public class Light extends Device {
    private boolean on = false;

    public Light(SmartHomeHub hub, String name) {
        super(hub, name);
    }

    public void turnOn() {
        if (!on) {
            on = true;
            System.out.println("[Light] -> Luz encendida");
        }
    }

    public void turnOff() {
        if (on) {
            on = false;
            System.out.println("[Light] -> Luz apagada");
        }
    }
}
