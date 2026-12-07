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
@com.qualcomm.robotcore.eventloop.opmode.TeleOp(name="Arm code");
public class ArmFlower(){
        //Subsystem instance
        private DifferentialWrist wrist = new DifferentialWrist();

       //Remaining single servos
       private Servo bucket;
        // Linear Slide Encoder Target Positions
        private boolean prevBucket = false;
        private boolean bucketClosed = false;

        private final double PRESET_BUCKET_POSITION =0.7;
    }

    public void init() {
    // 1. Initialize the differential wrist and claw
        wrist.init(harwareMap);

        //2. Initialize remaining standalone servos
        bucket = hardwareMap.get(Servo.class, "bucket");
        bucket.setPosition(PRESET_BUCKET_POSITION);

        telemetry.addData("Status", "Initialized");

    }
    public void update(Gamepad gamepad) {
    //1. differential Wrist Control
     //Reads gamepad2 right stick for Pitch and Roll
     double pitchInput = -gamepad.right_stick_y//invert stick(change if needed)
     double rollInput = gamepad.roght_stick_x;

     wrist.setWrist(pitchInput, rollInput);

     //2 claw control
        if (gamepad.a) {
            wrist.closeClaw();
        } else if (gamepad.b) {
            wrist.openClaw();
        }

        // --- 3. Bucket Control (Toggle example) ---
        if (gamepad2.x && !prevBucket) {
            bucketClosed = !bucketClosed;
            bucket.setPosition(bucketClosed ? 0.2 : PRESET_BUCKET_POSITION);
        }
        prevBucket = gamepad.x;

        // Telemetry feedback
        telemetry.addData("Pitch Input", pitchInput);
        telemetry.addData("Roll Input", rollInput);
    }



    }
}