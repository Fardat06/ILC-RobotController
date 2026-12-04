package org.firstinspires.ftc.teamcode.OpModes.Testing;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Subsystems.TurretSubsystem;
import org.firstinspires.ftc.teamcode.Util.Gamepad.GamepadInput;
import org.firstinspires.ftc.teamcode.Util.Gamepad.GamepadManager;
import org.firstinspires.ftc.teamcode.Util.Logger;

@TeleOp(name = "Turret", group = "Test")
public class Turret extends OpMode {
    Logger logger;
    TurretSubsystem turretSubsystem;
    GamepadManager gamepad;

    @Override
    public void init() {
        logger = new Logger(telemetry);
        gamepad = new GamepadManager(gamepad1);

        logger.infoLine("Initializing subsystems");
        turretSubsystem = new TurretSubsystem(hardwareMap, logger);
        turretSubsystem.init();

        telemetry.update();
    }

    @Override
    public void loop() {
        if (turretSubsystem.isAvailable()) {
            if (gamepad.isJustDown(GamepadInput.DpadLeft))
                turretSubsystem.adjustRpm(-100);
            if (gamepad.isJustDown(GamepadInput.DpadRight))
                turretSubsystem.adjustRpm(100);

            double hoodAdjustment = -1 * gamepad.getStickPos(GamepadInput.RightStickY);
            turretSubsystem.adjustHood(hoodAdjustment * 0.3);

            turretSubsystem.loop();
            logger.debug("speed=%.2f, hood=%.2f", turretSubsystem.getFlywheelRpm(), turretSubsystem.getHoodPosition());
        }

        gamepad.update();
        telemetry.update();
    }
}
