package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.DcMotor;

public class Intake {
    private static final double IN_POWER = 1.0;
    private static final double OUT_POWER = -1.0;
    private static final double STOPPED_POWER = 0.0;

    private final DcMotor intakeMotor;

    public Intake(DcMotor intakeMotor) {
        this.intakeMotor = intakeMotor;
    }

    public void intakeIn() {
        intakeMotor.setPower(IN_POWER);
    }

    public void intakeOut() {
        intakeMotor.setPower(OUT_POWER);
    }

    public void intakeStop() {
        intakeMotor.setPower(STOPPED_POWER);
    }

    public String getDirection() {
        double power = intakeMotor.getPower();

        if (power > 0) {
            return "IN";
        } else if (power < 0) {
            return "OUT";
        } else {
            return "STOPPED";
        }
    }
}