package org.firstinspires.ftc.teamcode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp

public class MainTeleop extends LinearOpMode {

    private GamepadInputManager gamepadIM;
    private DriveTrain driveTrain;
    private Intake intake;
    private Launcher launcher;
    private PollenPoker pollenPoker;

    @Override
    public void runOpMode() {
        gamepadIM = new GamepadInputManager(gamepad1);

        driveTrain = new DriveTrain(
                hardwareMap.get(DcMotor.class, "leftDrive"),
                hardwareMap.get(DcMotor.class, "rightDrive")
        );

        intake = new Intake(hardwareMap.get(DcMotor.class, "intakeMotor"));

        launcher = new Launcher(
                hardwareMap.get(DcMotorEx.class, "flywheel"),
                hardwareMap.get(CRServo.class, "crServo")
        );

        pollenPoker = new PollenPoker(hardwareMap.get(Servo.class, "pollenServo"));

        waitForStart();

        if (opModeIsActive()) {
            pollenPoker.pokeUp();

            while (opModeIsActive()) {

                controlComponents();
                updateTelemetry();
            }
        }
    }

    private void controlComponents(){
        controlIntake();

        controlPollenPoker();

        controlDriveTrain();

        controlLauncher();
    }

    private void controlIntake() {
        if (gamepadIM.rightBumperHeld()) {
            intake.intakeIn();

        } else if (gamepadIM.rightTriggerHeld()) {
            intake.intakeOut();

        } else {
            intake.intakeStop();
        }
    }

    private void controlPollenPoker() {

        boolean pokeDown = gamepadIM.aIsToggle();

        if (pokeDown) {
            pollenPoker.pokeDown();
        } else {
            pollenPoker.pokeUp();
        }
    }

    private void controlDriveTrain() {
        double x = gamepad1.left_stick_x;
        double y = -gamepad1.left_stick_y;
        driveTrain.drive(y, x);
    }

    private void controlLauncher() {
        if (gamepadIM.yHeld()) {
            launcher.flywheelOn();

        } else if (gamepadIM.xHeld()) {
            launcher.flywheelReverse();

        } else if (gamepadIM.leftBumperHeld()) {
            launcher.flywheelOn();

            // Re-check every loop so the feeder pauses while the flywheel recovers after a shot.
            if (launcher.isAtSpeed()) {
                launcher.feederOn();
            } else {
                launcher.feederOff();
            }

        } else if (gamepadIM.dPadUpHeld()) {
            launcher.feederOn();
        } else if (gamepadIM.dPadDownHeld()) {
            launcher.feederReverse();
        } else {

            launcher.allOff();
        }

        boolean speedUp = gamepadIM.dPadRightIsPressed();
        boolean speedDown = gamepadIM.dPadLeftIsPressed();

        if (speedUp) {
            launcher.speedUp();
        } else if (speedDown) {
            launcher.speedDown();
        }

    }
    private void updateTelemetry() {
        telemetry.addLine("--- LAUNCHER ---");
        telemetry.addData("Flywheel Direction", launcher.getFlywheelDirection());
        telemetry.addData("Feeder Direction", launcher.getFeederDirection());
        telemetry.addLine("");

        telemetry.addData("Current Velocity", "%.0f", launcher.getVelocity());
        telemetry.addData("Target Velocity", "%.0f", launcher.getTargetVelocity());
        telemetry.addLine("");
        telemetry.addLine("");


        telemetry.addData("At Speed", launcher.isAtSpeed());
        telemetry.addLine("");
        telemetry.addLine("");


        telemetry.addLine("--- INTAKE ---");
        telemetry.addData("Intake Direction", intake.getDirection());
        telemetry.addLine("");
        telemetry.addLine("");


        telemetry.addLine("--- POKER ---");
        telemetry.addData("Poker Direction", pollenPoker.getDirection());
        telemetry.addLine("");
        telemetry.addLine("");


        telemetry.addLine("--- DRIVE ---");
        telemetry.addData("Left Power", "%.2f", driveTrain.getLeftPower());
        telemetry.addData("Right Power", "%.2f", driveTrain.getRightPower());

        telemetry.update();
    }
}