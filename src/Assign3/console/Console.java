package Assign3.console;

import Assign3.joystick.OldJoystick;

public class Console implements IConsole {
    private OldJoystick joystick;

    @Override
    public void connectOldJoystick(OldJoystick joystick) {
        this.joystick = joystick;
        System.out.println("Connected");
    }

    @Override
    public void play() {
        System.out.println("Game started");
        joystick.up();
        joystick.down();
    }

    @Override
    public void stop() {
        System.out.println("Game stopped");
    }

    @Override
    public void disconnectJoystick() {
        this.joystick = null;
        System.out.println("Disconnected");
    }

}
