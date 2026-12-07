package org.firstinspires.ftc.teamcode;

import static java.lang.Thread.sleep;

import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.hardware.bosch.BNO055IMU;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.internal.system.Deadline;

import java.util.concurrent.TimeUnit;

@com.qualcomm.robotcore.eventloop.opmode.TeleOp(name="Drive Train code");

public class MainTeleOp extends LinearOpMode{
    private boolean lastBackButton = false;
    public void runOpMode(){
        DriveTrain drivetrain = new Drivetrain(hardwareMap);
        ArmFlower armflower = new ArmFlower(hardwareMap);
        telemetry.addData("Status", "Initialized");

        waitForStart();

        while (opModeIsActive()) {
            // 1. Drivetrain joystick inputs
            double y = -gamepad1.left_stick_y;
            double x = gamepad1.left_stick_x;
            double rx = gamepad1.right_stick_x;

            // 2. Toggle Mode (Back Button) with edge detection
            if (gamepad1.back && !lastBackButton) {
                drivetrain.toggleFieldCentric();
            }
            lastBackButton = gamepad1.back;

            // 3. Reset heading calibration (Start Button)
            if (gamepad1.start) {
                drivetrain.resetHeading();
            }

            // 4. Drive execution
            drivetrain.drive(x, y, rx);

            //5. Arm execution
            armflower.update(gamepad2);

            // 5. Driver feedback
            telemetry.addData("Drive Mode", drivetrain.isFieldCentric() ? "FIELD-CENTRIC" : "ROBOT-CENTRIC");
            telemetry.addData("Robot Heading", "%.1f deg", drivetrain.getHeadingDegrees());
            telemetry.update();


        }
    }

    }
}