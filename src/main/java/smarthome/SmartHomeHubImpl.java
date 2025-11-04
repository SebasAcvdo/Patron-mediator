package smarthome;

import java.util.ArrayList;
import java.util.List;

public class SmartHomeHubImpl implements SmartHomeHub {
    private final List<Device> devices = new ArrayList<>();

    @Override
    public void registerDevice(Device device) {
        devices.add(device);
    }

    @Override
    public void notify(Device sender, String event) {
        if (sender instanceof Sensor) {
            if ("motion".equals(event)) {
                System.out.println("[Hub] -> Encendiendo luz, abriendo puerta, activando aire");
                for (Device d : devices) {
                    if (d instanceof Light) ((Light) d).turnOn();
                    if (d instanceof Door) ((Door) d).open();
                    if (d instanceof AirConditioner) ((AirConditioner) d).activate();
                }
            } else if ("no-motion".equals(event)) {
                System.out.println("[Hub] -> Apagando luz, cerrando puerta, desactivando aire");
                for (Device d : devices) {
                    if (d instanceof Light) ((Light) d).turnOff();
                    if (d instanceof Door) ((Door) d).close();
                    if (d instanceof AirConditioner) ((AirConditioner) d).deactivate();
                }
            }
        }
    }
}
