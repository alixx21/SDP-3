package Assign3.console;

import Assign3.joystick.OldJoystick;

public interface IConsole {
    void connectOldJoystick(OldJoystick joystick);
    void disconnectJoystick();
    void play();
    void stop();
}
