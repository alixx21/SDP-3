package Assign3;

import Assign3.console.Console;
import Assign3.console.IConsole;
import Assign3.joystick.JoystickAdapter;
import Assign3.joystick.NewJoystick;
import Assign3.joystick.OldJoystick;

public class Main {
    public static void main(String[] args) {
        OldJoystick oldJoy = new OldJoystick();
        IConsole console = new Console();

        System.out.println("Old:");
        console.connectOldJoystick(oldJoy);
        console.play();
        console.stop();
        console.disconnectJoystick();

        System.out.println("\nWith Adapter (New):");

        NewJoystick newJoy = new NewJoystick();
        OldJoystick adapter = new JoystickAdapter(newJoy);

        console.connectOldJoystick(adapter);
        console.play();
        console.stop();
        console.disconnectJoystick();
    }
}
