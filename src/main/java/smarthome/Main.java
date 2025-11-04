package smarthome;

public class Main {
    public static void main(String[] args) {
        SmartHomeHub hub = new SmartHomeHubImpl();

        Sensor sensor = new Sensor(hub, "Sensor1");
        new Light(hub, "Luz1");
        new Door(hub, "Puerta1");
        new AirConditioner(hub, "Aire1");

        sensor.detectMotion();
        sensor.noMotion();
    }
}
