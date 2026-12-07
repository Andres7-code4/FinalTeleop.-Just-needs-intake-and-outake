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
    @Test

    public class DriveTrain{
    public DcMotor frontLeftMotor, frontRightMotor, backLeftMotor, backRightMotor, vertical, horizontal;
    public IMU imu;
    public boolean isFieldCentric = true;

    public Drivetrain() {
        frontLeftMotor = hardwareMap.get(DcMotor.class, "front_left_motor");
        backLeftMotor = hardwareMap.get(DcMotor.class, "back_left_motor");
        frontRightMotor = hardwareMap.get(DcMotor.class, "front_right_motor");
        backRightMotor = hardwareMap.get(Dc
                Motor.class, "back_right_motor");

        frontLeftMotor.setDirection(DcMotor.Direction.REVERSE);
        backLeftMotor.setDirection(DcMotor.Direction.REVERSE);

        frontLeftMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        frontRightMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        backLeftMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        backRightMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        imu = hardwareMap.get(IMU.class, "imu");
        IMU.Parameters parameters = new IMU.Parameters(new RevHubOrientationOnRobot(
                //UP – The REV logo is pointing straight up toward the sky (default flat mounting on a horizontal surface).
                //DOWN – The REV logo is pointing straight down toward the ground (mounted upside down).
                //FORWARD – The REV logo points toward the front of the robot (mounted vertically).
                // BACKWARD – The REV logo points toward the back of the robot.
                // LEFT – The REV logo points toward the left side of the robot.
                // RIGHT – The REV logo points toward the right side of the robot.
                //For now I am gonna leave it like this, but I'll change when it is almost time for comp.
                RevHubOrientationOnRobot.LogoFacingDirection.RIGHT,
                RevHubOrientationOnRobot.UsbFacingDirection.UP
        ));
        imu.initialize(parameters);
    }

        public void drive(double x, double y, double rx){
            double rotX;
            double rotY = y;

            //Makes it turn into FieldCentricMecanumn drive given
            if(isFieldCentric) {
                double botHeading = imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.RADIANS);
                rotX = x * Math.cos(-botHeading) - y * Math.sin(-botHeading);
                rotY = x * Math.sin(-botHeading) + y * math.cos(-botHeading);
            }
            double denominator = Math.max(Math.abs(rotY)) + Math.abs(rotX) + Math.abs(rx), 1.0);
            frontLeft.setPower((rotY + rotX + rx) / denominator);
            backLeft.setPower((rotY - rotX + rx) / denominator);
            frontRight.setPower((rotY - rotX - rx) / denominator);
            backRight.setPower((rotY + rotX -rx) / denominator);

            public void toggleFieldCentric(){
                isFieldCentric = !isFieldCentric;
            }

            public void resetHeading(){
                imu.resetYaw();
            }

            public boolean isFieldCentric(){
                return isFieldCentric;
            }

            public double getHeadingDegrees() {
                return imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.DEGREES);
            }


            }
        }
}