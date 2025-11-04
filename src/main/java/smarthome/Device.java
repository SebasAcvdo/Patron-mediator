package smarthome;

public abstract class Device {
    protected SmartHomeHub hub;
    protected String name;

    public Device(SmartHomeHub hub, String name) {
        this.hub = hub;
        this.name = name;
        this.hub.registerDevice(this);
    }

    public String getName() {
        return name;
    }
}
