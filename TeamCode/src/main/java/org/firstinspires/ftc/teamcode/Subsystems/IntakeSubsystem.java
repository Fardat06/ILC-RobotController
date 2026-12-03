package org.firstinspires.ftc.teamcode.Subsystems;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.Util.Algebra;
import org.firstinspires.ftc.teamcode.Util.Logger;
import org.firstinspires.ftc.teamcode.Util.RobotConfig;

public class IntakeSubsystem extends Subsystem {
    public static double DESIRED_POWER = 1.0;

    public static double FLOWER_MIN = 0.15;
    public static double FLOWER_MAX = 1.0;

    private final DcMotor intakeMotor;
    private final Servo flowerIntake;

    private double power = 0.0;
    private double flowerIntakePosition = 0.0;

    public IntakeSubsystem(HardwareMap hardwareMap, Logger logger) {
        super(hardwareMap, logger);
        logger.infoLine("Initializing Intake subsystem");
        intakeMotor = getHardware(DcMotor.class, RobotConfig.INTAKE_MOTOR);
        flowerIntake = getHardware(Servo.class, RobotConfig.FLOWER_INTAKE_SERVO);
    }

    @Override
    public void onInit() {
        intakeMotor.setDirection(DcMotor.Direction.FORWARD);
        intakeMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        intakeMotor.setPower(0);

        flowerIntake.setDirection(Servo.Direction.REVERSE);
        setFlowerIntakePosition(FLOWER_MIN);
    }

    @Override
    public void onLoop() {
        intakeMotor.setPower(power);
        flowerIntake.setPosition(flowerIntakePosition);
    }

    @Override
    public void onStop() {
        power = 0.0;
        intakeMotor.setPower(0);
    }

    public void toggle() {
        if (!isAvailable())
            return;

        setPower(power != 0.0 ? 0.0 : DESIRED_POWER);
    }

    public void toggleFlowerIntake() {
        if (!isAvailable())
            return;

        boolean isAtMin = Math.abs(flowerIntakePosition - FLOWER_MIN) < 0.001;
        setFlowerIntakePosition(isAtMin ? FLOWER_MAX : FLOWER_MIN);
    }

    public double getFlowerIntakePosition() {
        return flowerIntakePosition;
    }

    public void setFlowerIntakePosition(double newPos) {
        if (!isAvailable())
            return;

        flowerIntakePosition = Algebra.clamp(FLOWER_MIN, FLOWER_MAX, newPos);
    }

    public void adjustPower(double increment) {
        setPower(power + increment);
    }

    public double getPower() {
        return power;
    }

    public void setPower(double newPower) {
        power = Algebra.clamp(-1.0, 1.0, newPower);
    }
}
