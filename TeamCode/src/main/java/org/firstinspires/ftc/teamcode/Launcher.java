package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

public class Launcher {
    private static final double FLYWHEEL_REVERSE_POWER = -0.55;
    private static final double FEEDER_ON_POWER = 1.0;
    private static final double FEEDER_REVERSE_POWER = -1.0;
    private static final double OFF_POWER = 0.0;
    private static final double VELOCITY_TOLERANCE = 50; // same window as MainAuto

    private static final double[] TARGET_VELOCITIES = {900, 1160, 1400};
    private int velocityIndex = 1;

    private final DcMotorEx flywheel;
    private final CRServo feeder;

    public Launcher(DcMotorEx flywheel, CRServo feeder) {
        this.flywheel = flywheel;
        this.feeder = feeder;

        this.flywheel.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }

    public void flywheelOn() {
        double targetVelocity = getTargetVelocity();

        flywheel.setVelocity(targetVelocity);
    }

    public void flywheelReverse() {
        flywheel.setPower(FLYWHEEL_REVERSE_POWER);
    }

    public void flywheelOff() {
        flywheel.setPower(OFF_POWER);
    }

    public double getVelocity() {
        return flywheel.getVelocity();
    }

    public boolean isAtSpeed() {
        double currentVelocity = flywheel.getVelocity();
        double targetVelocity = getTargetVelocity();

        return currentVelocity >= targetVelocity - VELOCITY_TOLERANCE && currentVelocity <= targetVelocity + VELOCITY_TOLERANCE;
    }

    public void speedUp() {
        if (velocityIndex < TARGET_VELOCITIES.length - 1) {
            velocityIndex++;
        }
    }

    public void speedDown() {
        if (velocityIndex > 0) {
            velocityIndex--;
        }
    }

    public double getTargetVelocity() {
        return TARGET_VELOCITIES[velocityIndex];
    }

    // Feeder
    public void feederOn() {
        feeder.setPower(FEEDER_ON_POWER);
    }

    public void feederReverse() {
        feeder.setPower(FEEDER_REVERSE_POWER);
    }

    public void feederOff() {
        feeder.setPower(OFF_POWER);
    }

    public void allOff() {
        flywheelOff();
        feederOff();
    }

    public String getFlywheelDirection() {
        double power = flywheel.getPower();

        if (power > 0) {
            return "FORWARD";
        } else if (power < 0) {
            return "REVERSE";
        } else {
            return "OFF";
        }
    }

    public String getFeederDirection() {
        double power = feeder.getPower();

        if (power > 0) {
            return "FORWARD";
        } else if (power < 0) {
            return "REVERSE";
        } else {
            return "OFF";
        }
    }
}