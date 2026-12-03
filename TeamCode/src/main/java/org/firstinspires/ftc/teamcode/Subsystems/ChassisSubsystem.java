package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.Util.Logger;
import org.firstinspires.ftc.teamcode.Util.RobotConfig;

public class ChassisSubsystem extends Subsystem {
    public static double STRAFE_MULTIPLIER = 1.1;
    public static double DEADZONE = 0.05;
    private static final double ACCEL_SMOOTHING = 0.2;
    private static final double DECEL_SMOOTHING = 0.8;
    private static final double DRIVE_EXPONENT = 2.0;
    private static final double ROTATION_EXPONENT = 1.5;
    private static final double MAX_DRIVE_POWER = 0.75;

    private double smoothY = 0;
    private double smoothX = 0;
    private double smoothRotation = 0;

    private final DcMotor frontLeft;
    private final DcMotor backLeft;
    private final DcMotor frontRight;
    private final DcMotor backRight;

    private double frontLeftPower = 0.0;
    private double backLeftPower = 0.0;
    private double frontRightPower = 0.0;
    private double backRightPower = 0.0;

    public ChassisSubsystem(HardwareMap hardwareMap, Logger logger) {
        super(hardwareMap, logger);
        logger.infoLine("Initializing Chassis subsystem");
        frontLeft = getHardware(DcMotor.class, RobotConfig.FRONT_LEFT);
        backLeft = getHardware(DcMotor.class,RobotConfig.BACK_LEFT);
        frontRight = getHardware(DcMotor.class, RobotConfig.FRONT_RIGHT);
        backRight = getHardware(DcMotor.class, RobotConfig.BACK_RIGHT);
    }

    @Override
    public void onInit() {
        frontLeft.setDirection(DcMotor.Direction.REVERSE);
        backLeft.setDirection(DcMotor.Direction.REVERSE);
        frontRight.setDirection(DcMotor.Direction.FORWARD);
        backRight.setDirection(DcMotor.Direction.FORWARD);

        frontLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        frontRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    }

    @Override
    public void onLoop() {
        frontLeft.setPower(frontLeftPower);
        backLeft.setPower(backLeftPower);
        frontRight.setPower(frontRightPower);
        backRight.setPower(backRightPower);
    }

    @Override
    public void onStop() {
        frontLeftPower = 0.0;
        backLeftPower = 0.0;
        frontRightPower = 0.0;
        backRightPower = 0.0;

        frontLeft.setPower(0.0);
        backLeft.setPower(0.0);
        frontRight.setPower(0.0);
        backRight.setPower(0.0);

        smoothY = 0.0;
        smoothX = 0.0;
        smoothRotation = 0.0;
    }

    public void driveRobotCentric(double y, double x, double rotation, double speedMultiplier) {
        if (!isAvailable())
            return;

        y = applyCurve(y, DRIVE_EXPONENT);
        x = applyCurve(x, DRIVE_EXPONENT);
        rotation = applyCurve(rotation, ROTATION_EXPONENT);

        setDrivePowers(y, x * STRAFE_MULTIPLIER, rotation, speedMultiplier);
    }

    public void driveFieldCentric(double y, double x, double rotation, double speedMultiplier, double robotHeading) {
        if (!isAvailable())
            return;

        y = applyCurve(applyDeadzone(y), DRIVE_EXPONENT);
        x = applyCurve(applyDeadzone(x), DRIVE_EXPONENT);
        rotation = applyCurve(applyDeadzone(rotation), ROTATION_EXPONENT);

        double cos = Math.cos(-robotHeading);
        double sin = Math.sin(-robotHeading);
        double robotX = x * cos - y * sin;
        double robotY = x * sin + y * cos;

        setDrivePowers(robotY, robotX * STRAFE_MULTIPLIER, rotation, speedMultiplier);
    }

    private void setDrivePowers(double y, double x, double rotation, double speedMultiplier) {
        smoothY = smooth(smoothY, y, Math.abs(y) < Math.abs(smoothY) || smoothY * y < 0 ? DECEL_SMOOTHING : ACCEL_SMOOTHING);
        smoothX = smooth(smoothX, x, Math.abs(x) < Math.abs(smoothX) || smoothX * x < 0 ? DECEL_SMOOTHING : ACCEL_SMOOTHING);
        smoothRotation = smooth(smoothRotation, rotation, Math.abs(rotation) < Math.abs(smoothRotation) || smoothRotation * rotation < 0 ? DECEL_SMOOTHING : ACCEL_SMOOTHING);

        double fl = smoothY + smoothX + smoothRotation;
        double bl = smoothY - smoothX + smoothRotation;
        double fr = smoothY - smoothX - smoothRotation;
        double br = smoothY + smoothX - smoothRotation;

        double denominator = Math.max(
                1.0,
                Math.max(
                        Math.max(Math.abs(fl), Math.abs(bl)),
                        Math.max(Math.abs(fr), Math.abs(br))
                )
        );

        frontLeftPower = fl / denominator * MAX_DRIVE_POWER * speedMultiplier;
        backLeftPower = bl / denominator * MAX_DRIVE_POWER * speedMultiplier;
        frontRightPower = fr / denominator * MAX_DRIVE_POWER * speedMultiplier;
        backRightPower = br / denominator * MAX_DRIVE_POWER * speedMultiplier;
    }

    private double smooth(double current, double target, double smoothing) {
        return smoothing * current + (1.0 - smoothing) * target;
    }

    private double applyCurve(double value, double exponent) {
        return Math.copySign(
                Math.pow(Math.abs(value), exponent),
                value
        );
    }

    private double applyDeadzone(double value) {
        if (Math.abs(value) < DEADZONE)
            return 0.0;

        return Math.copySign(
                (Math.abs(value) - DEADZONE) / (1.0 - DEADZONE),
                value
        );
    }
}
