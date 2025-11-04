package smarthome;

public interface SmartHomeHub {
    void registerDevice(Device device);
    void notify(Device sender, String event);
}
