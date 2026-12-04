package org.firstinspires.ftc.teamcode.Util;

import com.bylazar.configurables.annotations.Configurable;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Configurable
public class TurretConfig {
    // Rotation PID
    public static double ROT_KP = 0.4584;
    public static double ROT_KI = 0.0;
    public static double ROT_KD = 0.0;

    // Flywheel PID
    public static double FLY_KP = 0.0002;
    public static double FLY_KI = 0.0002;
    public static double FLY_KD = 0.0;

    // Hood Servo
    public static double HOOD_CENTER = 0.5;
    public static double HOOD_RANGE = 0.08;
    public static double HOOD_STEP = 0.01;
    public static double HOOD_MANUAL_OVERRIDE = -1.0; // >= 0 pentru testare manuală din Panels

    public static class ShootParam {
        public double distance;
        public double rpm;
        public double hood;

        public ShootParam() {}

        public ShootParam(double distance, double rpm, double hood) {
            this.distance = distance;
            this.rpm = rpm;
            this.hood = hood;
        }
    }

    // Shoot Table (LUT): intrările cu distance <= 0 sau rpm <= 0 (sau null) sunt ignorate
    public static List<ShootParam> SHOOT_TABLE = new ArrayList<>(Arrays.asList(
            new ShootParam(24, 1200, 0.47),
            new ShootParam(36, 1400, 0.48),
            new ShootParam(48, 1600, 0.50),
            new ShootParam(60, 1800, 0.52),
            new ShootParam(72, 2000, 0.54),
            new ShootParam(0, 0, 0),
            new ShootParam(0, 0, 0),
            new ShootParam(0, 0, 0),
            new ShootParam(0, 0, 0),
            new ShootParam(0, 0, 0),
            new ShootParam(0, 0, 0),
            new ShootParam(0, 0, 0),
            new ShootParam(0, 0, 0),
            new ShootParam(0, 0, 0),
            new ShootParam(0, 0, 0),
            new ShootParam(0, 0, 0),
            new ShootParam(0, 0, 0),
            new ShootParam(0, 0, 0),
            new ShootParam(0, 0, 0),
            new ShootParam(0, 0, 0),
            new ShootParam(0, 0, 0),
            new ShootParam(0, 0, 0),
            new ShootParam(0, 0, 0),
            new ShootParam(0, 0, 0),
            new ShootParam(0, 0, 0)
    ));
}
