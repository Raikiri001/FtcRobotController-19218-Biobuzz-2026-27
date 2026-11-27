package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.Gamepad;

public class GamepadInputManager {
    private final Gamepad GamePad;

    private static final float TRIGGER_ACTION_THRESHOLD = 0.5f;

    // Variables for if a button is pressed once
    private boolean xPrev;
    private boolean aPrev;
    private boolean bPrev;
    private boolean yPrev;

    private boolean dPadLeftPrev;
    private boolean dPadRightPrev;
    private boolean dPadUpPrev;
    private boolean dPadDownPrev;

    private boolean leftBumperPrev;
    private boolean rightBumperPrev;

    private boolean leftTriggerPrev;
    private boolean rightTriggerPrev;

    private boolean leftStickButtonPrev;
    private boolean rightStickButtonPrev;

    private boolean startPrev;
    private boolean backPrev;

    // stores the previous states of each button for IsToggle.
    private boolean xTogglePrev;
    private boolean aTogglePrev;
    private boolean bTogglePrev;
    private boolean yTogglePrev;

    private boolean dPadLeftTogglePrev;
    private boolean dPadRightTogglePrev;
    private boolean dPadUpTogglePrev;
    private boolean dPadDownTogglePrev;

    private boolean leftBumperTogglePrev;
    private boolean rightBumperTogglePrev;

    private boolean leftTriggerTogglePrev;
    private boolean rightTriggerTogglePrev;

    private boolean leftStickButtonTogglePrev;
    private boolean rightStickButtonTogglePrev;

    private boolean startTogglePrev;
    private boolean backTogglePrev;

    // Variables for if a button is toggled

    private boolean xToggle;
    private boolean aToggle;
    private boolean bToggle;
    private boolean yToggle;

    private boolean dPadLeftToggle;
    private boolean dPadRightToggle;
    private boolean dPadUpToggle;
    private boolean dPadDownToggle;

    private boolean leftBumperToggle;
    private boolean rightBumperToggle;

    private boolean leftTriggerToggle;
    private boolean rightTriggerToggle;

    private boolean leftStickButtonToggle;
    private boolean rightStickButtonToggle;

    private boolean startToggle;
    private boolean backToggle;

    public GamepadInputManager(Gamepad gamepad) {
        GamePad = gamepad;
    }

    // Checks if button is pressed once
    public boolean xIsPressed() {
        boolean now = GamePad.x;
        boolean isPressed = now && !xPrev;
        xPrev = now;
        return isPressed;
    }
    public boolean aIsPressed() {
        boolean now = GamePad.a;
        boolean isPressed = now && !aPrev;
        aPrev = now;
        return isPressed;
    }
    public boolean bIsPressed() {
        boolean now = GamePad.b;
        boolean isPressed = now && !bPrev;
        bPrev = now;
        return isPressed;
    }
    public boolean yIsPressed() {
        boolean now = GamePad.y;
        boolean isPressed = now && !yPrev;
        yPrev = now;
        return isPressed;
    }
    public boolean dPadLeftIsPressed() {
        boolean now = GamePad.dpad_left;
        boolean isPressed = now && !dPadLeftPrev;
        dPadLeftPrev = now;
        return isPressed;
    }
    public boolean dPadRightIsPressed() {
        boolean now = GamePad.dpad_right;
        boolean isPressed = now && !dPadRightPrev;
        dPadRightPrev = now;
        return isPressed;
    }
    public boolean dPadUpIsPressed() {
        boolean now = GamePad.dpad_up;
        boolean isPressed = now && !dPadUpPrev;
        dPadUpPrev = now;
        return isPressed;
    }
    public boolean dPadDownIsPressed() {
        boolean now = GamePad.dpad_down;
        boolean isPressed = now && !dPadDownPrev;
        dPadDownPrev = now;
        return isPressed;
    }
    public boolean leftBumperIsPressed() {
        boolean now = GamePad.left_bumper;
        boolean isPressed = now && !leftBumperPrev;
        leftBumperPrev = now;
        return isPressed;
    }
    public boolean rightBumperIsPressed() {
        boolean now = GamePad.right_bumper;
        boolean isPressed = now && !rightBumperPrev;
        rightBumperPrev = now;
        return isPressed;
    }
    public boolean leftTriggerIsPressed() {
        boolean now = GamePad.left_trigger > TRIGGER_ACTION_THRESHOLD;
        boolean isPressed = now && !leftTriggerPrev;
        leftTriggerPrev = now;
        return isPressed;
    }
    public boolean rightTriggerIsPressed() {
        boolean now = GamePad.right_trigger > TRIGGER_ACTION_THRESHOLD;
        boolean isPressed = now && !rightTriggerPrev;
        rightTriggerPrev = now;
        return isPressed;
    }
    public boolean leftStickButtonIsPressed() {
        boolean now = GamePad.left_stick_button;
        boolean isPressed = now && !leftStickButtonPrev;
        leftStickButtonPrev = now;
        return isPressed;
    }
    public boolean rightStickButtonIsPressed() {
        boolean now = GamePad.right_stick_button;
        boolean isPressed = now && !rightStickButtonPrev;
        rightStickButtonPrev = now;
        return isPressed;
    }
    public boolean startIsPressed() {
        boolean now = GamePad.start;
        boolean isPressed = now && !startPrev;
        startPrev = now;
        return isPressed;
    }
    public boolean backIsPressed() {
        boolean now = GamePad.back;
        boolean isPressed = now && !backPrev;
        backPrev = now;
        return isPressed;
    }


    // Checks if button is toggled on or off
    public boolean xIsToggle() {
        boolean now = GamePad.x;
        if (now && !xTogglePrev) {
            xToggle = !xToggle;
        }
        xTogglePrev = now;
        return xToggle;
    }
    public boolean aIsToggle() {
        boolean now = GamePad.a;
        if (now && !aTogglePrev) {
            aToggle = !aToggle;
        }
        aTogglePrev = now;
        return aToggle;
    }
    public boolean bIsToggle() {
        boolean now = GamePad.b;
        if (now && !bTogglePrev) {
            bToggle = !bToggle;
        }
        bTogglePrev = now;
        return bToggle;
    }
    public boolean yIsToggle() {
        boolean now = GamePad.y;
        if (now && !yTogglePrev) {
            yToggle = !yToggle;
        }
        yTogglePrev = now;
        return yToggle;
    }
    public boolean dPadLeftIsToggle() {
        boolean now = GamePad.dpad_left;
        if (now && !dPadLeftTogglePrev) {
            dPadLeftToggle = !dPadLeftToggle;
        }
        dPadLeftTogglePrev = now;
        return dPadLeftToggle;
    }
    public boolean dPadRightIsToggle() {
        boolean now = GamePad.dpad_right;
        if (now && !dPadRightTogglePrev) {
            dPadRightToggle = !dPadRightToggle;
        }
        dPadRightTogglePrev = now;
        return dPadRightToggle;
    }
    public boolean dPadUpIsToggle() {
        boolean now = GamePad.dpad_up;
        if (now && !dPadUpTogglePrev) {
            dPadUpToggle = !dPadUpToggle;
        }
        dPadUpTogglePrev = now;
        return dPadUpToggle;
    }
    public boolean dPadDownIsToggle() {
        boolean now = GamePad.dpad_down;
        if (now && !dPadDownTogglePrev) {
            dPadDownToggle = !dPadDownToggle;
        }
        dPadDownTogglePrev = now;
        return dPadDownToggle;
    }
    public boolean leftBumperIsToggle() {
        boolean now = GamePad.left_bumper;
        if (now && !leftBumperTogglePrev) {
            leftBumperToggle = !leftBumperToggle;
        }
        leftBumperTogglePrev = now;
        return leftBumperToggle;
    }
    public boolean rightBumperIsToggle() {
        boolean now = GamePad.right_bumper;
        if (now && !rightBumperTogglePrev) {
            rightBumperToggle = !rightBumperToggle;
        }
        rightBumperTogglePrev = now;
        return rightBumperToggle;
    }
    public boolean leftTriggerIsToggle() {
        boolean now = GamePad.left_trigger > TRIGGER_ACTION_THRESHOLD;
        if (now && !leftTriggerTogglePrev) {
            leftTriggerToggle = !leftTriggerToggle;
        }
        leftTriggerTogglePrev = now;
        return leftTriggerToggle;
    }
    public boolean rightTriggerIsToggle() {
        boolean now = GamePad.right_trigger > TRIGGER_ACTION_THRESHOLD;
        if (now && !rightTriggerTogglePrev) {
            rightTriggerToggle = !rightTriggerToggle;
        }
        rightTriggerTogglePrev = now;
        return rightTriggerToggle;
    }
    public boolean leftStickButtonIsToggle() {
        boolean now = GamePad.left_stick_button;
        if (now && !leftStickButtonTogglePrev) {
            leftStickButtonToggle = !leftStickButtonToggle;
        }
        leftStickButtonTogglePrev = now;
        return leftStickButtonToggle;
    }
    public boolean rightStickButtonIsToggle() {
        boolean now = GamePad.right_stick_button;
        if (now && !rightStickButtonTogglePrev) {
            rightStickButtonToggle = !rightStickButtonToggle;
        }
        rightStickButtonTogglePrev = now;
        return rightStickButtonToggle;
    }
    public boolean startIsToggle() {
        boolean now = GamePad.start;
        if (now && !startTogglePrev) {
            startToggle = !startToggle;
        }
        startTogglePrev = now;
        return startToggle;
    }
    public boolean backIsToggle() {
        boolean now = GamePad.back;
        if (now && !backTogglePrev) {
            backToggle = !backToggle;
        }
        backTogglePrev = now;
        return backToggle;
    }


    // Checks if button is held down
    public boolean xHeld() {
        return GamePad.x;
    }
    public boolean aHeld() {
        return GamePad.a;
    }
    public boolean bHeld() {
        return GamePad.b;
    }
    public boolean yHeld() {
        return GamePad.y;
    }
    public boolean dPadLeftHeld()  {
        return GamePad.dpad_left;
    }
    public boolean dPadRightHeld() {
        return GamePad.dpad_right;
    }
    public boolean dPadUpHeld() {
        return GamePad.dpad_up;
    }
    public boolean dPadDownHeld() {
        return GamePad.dpad_down;
    }
    public boolean leftBumperHeld() {
        return GamePad.left_bumper;
    }
    public boolean rightBumperHeld() {
        return GamePad.right_bumper;
    }
    public boolean leftTriggerHeld() {
        return GamePad.left_trigger > TRIGGER_ACTION_THRESHOLD;
    }
    public boolean rightTriggerHeld() {
        return GamePad.right_trigger > TRIGGER_ACTION_THRESHOLD;
    }
    public boolean leftStickButtonHeld() {
        return GamePad.left_stick_button;
    }
    public boolean rightStickButtonHeld() {
        return GamePad.right_stick_button;
    }
    public boolean startHeld() {
        return GamePad.start;
    }
    public boolean backHeld() {
        return GamePad.back;
    }
}