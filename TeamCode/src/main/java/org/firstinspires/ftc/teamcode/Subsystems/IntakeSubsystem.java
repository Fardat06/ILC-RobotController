package org.firstinspires.ftc.teamcode.Subsystems;
import com.bylazar.configurables.annotations.Configurable;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.Util.Algebra;
import org.firstinspires.ftc.teamcode.Util.Logger;
import org.firstinspires.ftc.teamcode.Util.RobotConfig;

@Configurable
public class IntakeSubsystem extends Subsystem {
    public static double DESIRED_POWER = 1.0;

    public static final double FLOWER_ON = 0.0;
    public static final double FLOWER_OFF = 0.8;
    public static final double FLOWER_COMPACT = 1.0;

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

//        flowerIntakePosition = FLOWER_COMPACT;
//        flowerIntake.setPosition(flowerIntakePosition);
    }

    @Override
    public void onStart() {
        flowerIntakePosition = FLOWER_ON;
        flowerIntake.setPosition(flowerIntakePosition);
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
        flowerIntake.setPosition(FLOWER_COMPACT);
    }

    public void toggle() {
        if (!isAvailable())
            return;

        setPower(power != 0.0 ? 0.0 : DESIRED_POWER);
    }

    public void toggleFlowerIntake() {
        if (!isAvailable())
            return;

        boolean isOn = Math.abs(flowerIntakePosition - FLOWER_ON) < 0.001;
        setFlowerIntakePosition(isOn ? FLOWER_OFF : FLOWER_ON);
    }

    public double getFlowerIntakePosition() {
        return flowerIntakePosition;
    }

    public void setFlowerIntakePosition(double newPos) {
        if (!isAvailable())
            return;

        flowerIntakePosition = Algebra.clamp(0.0, 1.0, newPos);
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
