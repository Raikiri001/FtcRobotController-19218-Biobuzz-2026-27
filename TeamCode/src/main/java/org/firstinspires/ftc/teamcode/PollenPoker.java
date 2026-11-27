package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.Servo;

public class PollenPoker {
    private static final double UP_POSITION = 1.0;
    private static final double OUT_POSITION = 0.0;

    private final Servo pollenServo;

    public PollenPoker(Servo pollenServo) {
        this.pollenServo = pollenServo;
    }

    public void pokeUp() {
        pollenServo.setPosition(UP_POSITION);
    }

    public void pokeDown() {
        pollenServo.setPosition(OUT_POSITION);
    }
    public String getDirection() {
        if (pollenServo.getPosition() == OUT_POSITION) {
            return "DOWN";
        } else {
            return "UP";
        }
    }
}