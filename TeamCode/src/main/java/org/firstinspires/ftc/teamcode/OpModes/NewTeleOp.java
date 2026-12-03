package org.firstinspires.ftc.teamcode.OpModes;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Util.Gamepad.GamepadInput;

@TeleOp(name = "New TeleOp")
public class NewTeleOp extends CustomOpMode {
    boolean autoAim = false;
    boolean slow = false;

    enum DriveMode { FIELD_CENTRIC, ROBOT_CENTRIC }
    DriveMode driveMode = DriveMode.FIELD_CENTRIC;
    double headingOffset = 0.0;

    @Override
    protected void onLoop() {
        // Chassis
        if (gm1.isJustDown(GamepadInput.Start)) {
            if (driveMode == DriveMode.FIELD_CENTRIC) driveMode = DriveMode.ROBOT_CENTRIC;
            else driveMode = DriveMode.FIELD_CENTRIC;
        }

        if (gm1.isJustDown(GamepadInput.Back))
            headingOffset = robot.pinpoint.getHeading();

        if (gm1.isJustDown(GamepadInput.LeftStickButton))
            slow = !slow;

        double inputY = -gm1.getStickPos(GamepadInput.LeftStickY);
        double inputX = gm1.getStickPos(GamepadInput.LeftStickX);
        double inputRotation = gm1.getStickPos(GamepadInput.RightStickX);
        double speed = slow ? 0.3 : 1.0;
        switch (driveMode) {
            case FIELD_CENTRIC:
                robot.chassis.driveFieldCentric(
                        inputY,
                        inputX,
                        inputRotation,
                        speed,
                        robot.pinpoint.getHeading() - headingOffset
                );
                break;
            case ROBOT_CENTRIC:
                robot.chassis.driveRobotCentric(
                        inputY,
                        inputX,
                        inputRotation,
                        speed
                );
                break;
        }

        logger.debug(
                "Chassis: x=%.2f y=%.2f rotation=%.2f driveMode=%s",
                inputX, inputY, inputRotation, driveMode.toString()
        );

        if (robot.pinpoint.isAvailable()) {
            logger.debug(
                    "Pinpoint: x=%.2f y=%.2f heading=%.2f",
                    robot.pinpoint.getX(),
                    robot.pinpoint.getY(),
                    robot.pinpoint.getHeading()
            );
        }

        // Turret
        if (robot.turret.isAvailable()) {
            if (gm2.isJustDown(GamepadInput.A))
                autoAim = !autoAim;
            if (autoAim && !robot.pinpoint.isAvailable())
                autoAim = false;

            if (autoAim) {
                robot.turret.autoAim(
                        robot.pinpoint.getX(),
                        robot.pinpoint.getY(),
                        robot.pinpoint.getHeading()
                );
            } else {
                robot.turret.resetAutoAim();

                double turretDir = -1 * gm2.getStickPos(GamepadInput.LeftStickX);
                robot.turret.setRotationSpeed(0.5 * turretDir);

                int hoodDir = gm2.getDirectionDown(GamepadInput.DpadUp, GamepadInput.DpadDown);
                robot.turret.adjustHood(0.01 * hoodDir);
            }

            logger.debug(
                    "Turret Rotation: ticks=%d angle=%.2f° autoAim=%s",
                    robot.turret.getRotationTicks(),
                    robot.turret.getTurretAngleDeg(),
                    autoAim ? "ON" : "OFF"
            );

            logger.debug(
                    "Turret Hood: position=%.3f",
                    robot.turret.getHoodPosition()
            );
        }

        // Intake
        if (robot.intake.isAvailable()) {
            if (gm2.isJustDown(GamepadInput.LeftBumper))
                robot.intake.toggle();
            if (gm2.isJustDown(GamepadInput.RightBumper))
                robot.intake.toggleFlowerIntake();

            logger.debug(
                    "Intake: power=%.2f flowerPosition=%.2f",
                    robot.intake.getPower(),
                    robot.intake.getFlowerIntakePosition()
            );
        }
    }
}
