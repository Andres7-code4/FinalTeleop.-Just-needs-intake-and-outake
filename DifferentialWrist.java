package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class DifferentialWrist {
    private Servo leftServo;
    private Servo rightServo;
    private Servo clawServo;

    // Adjustable calibration values
    private double leftCenter = 0.5;
    private double rightCenter = 0.5;
    private double scale = 0.35; // Prevents over-rotation/mechanical binding

    // Preset positions for the claw
    public static final double CLAW_OPEN_POS = 0.2;
    public static final double CLAW_CLOSE_POS = 0.8;

    /**
     * Initializes hardware devices from the hardware map.
     */
    public void init(HardwareMap hardwareMap) {
        leftServo = hardwareMap.get(Servo.class, "left_wrist");
        rightServo = hardwareMap.get(Servo.class, "right_wrist");
        clawServo = hardwareMap.get(Servo.class, "claw");

        // Set optional reverse direction if servos face opposite each other
        // leftServo.setDirection(Servo.Direction.REVERSE);

        // Move to default starting position
        setWrist(0.0, 0.0);
        openClaw();
    }

    /**
     * Sets joint positions using differential math.
     * @param pitch Input from -1.0 (down) to 1.0 (up)
     * @param roll Input from -1.0 (left) to 1.0 (right)
     */
    public void setWrist(double pitch, double roll) {
        double leftPos = leftCenter + (pitch + roll) * scale;
        double rightPos = rightCenter + (pitch - roll) * scale;

        // Clamp values safely between 0.0 and 1.0
        leftServo.setPosition(clamp(leftPos));
        rightServo.setPosition(clamp(rightPos));
    }

    public void openClaw() {
        clawServo.setPosition(CLAW_OPEN_POS);
    }

    public void closeClaw() {
        clawServo.setPosition(CLAW_CLOSE_POS);
    }

    private double clamp(double val) {
        return Math.max(0.0, Math.min(1.0, val));
    }
}