package Assign3.joystick;

public class JoystickAdapter extends OldJoystick {
    private final NewJoystick newJoystick;

    public JoystickAdapter(NewJoystick newJoystick) {
        this.newJoystick = newJoystick;
    }

    @Override
    public void up() {
        newJoystick.moveUp();
    }

    @Override
    public void down() {
        newJoystick.moveDown();
    }
}
