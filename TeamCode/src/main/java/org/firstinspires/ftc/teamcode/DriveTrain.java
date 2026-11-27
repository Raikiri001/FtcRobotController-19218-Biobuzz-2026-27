package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.DcMotor;

public class DriveTrain {
    private final DcMotor leftDrive;
    private final DcMotor rightDrive;

    public DriveTrain(DcMotor leftDrive, DcMotor rightDrive) {
        this.leftDrive = leftDrive;
        this.rightDrive = rightDrive;

        this.rightDrive.setDirection(DcMotor.Direction.REVERSE);
    }


    public void drive(double forward, double turn) {
        leftDrive.setPower(forward + turn);
        rightDrive.setPower(forward - turn);
    }

    public void stop() {
        leftDrive.setPower(0);
        rightDrive.setPower(0);
    }

    public double getLeftPower() {
        return leftDrive.getPower();
    }

    public double getRightPower() {
        return rightDrive.getPower();
    }
}