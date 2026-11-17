package Backend;

import java.util.Collection;

import de.gurkenlabs.input4j.InputDevices;
import de.gurkenlabs.input4j.InputDevice;
import de.gurkenlabs.input4j.InputDevicePlugin;
import de.gurkenlabs.input4j.components.DualShock4;
import de.gurkenlabs.input4j.components.XInput;

public class JoystickController {

    private Collection<InputDevice> controllers;
    private InputDevice device;

    public void init() {
        InputDevicePlugin devicePlugin = InputDevices.init();

        controllers = devicePlugin.getAll();
        device = controllers.stream().findFirst().orElse(null);

        System.out.println("Controles encontrados: " + controllers.size());

        devicePlugin.onDeviceConnected(connectedDevice -> {
            device = connectedDevice;
            System.out.println("Control conectado: " + connectedDevice.getDisplayName());
        });
    }

    public void movimiento() {
        InputDevicePlugin devicePlugin = InputDevices.init();

        if (device == null) {
            return;
        }

        device.onButtonPressed(XInput.A, () -> {
            System.out.println("Se presiono A");
        });
        device.onButtonPressed(DualShock4.CIRCLE, () -> {
            System.out.println("Se presiono A");
        });
    }
}
