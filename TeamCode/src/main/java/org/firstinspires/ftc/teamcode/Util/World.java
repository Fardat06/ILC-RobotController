package org.firstinspires.ftc.teamcode.Util;

public final class World {
    private World() { }

    // TODO: Multiple based on alliance / tipped

    public static final double START_X = 22;
    public static final double START_Y = 132;
    public static final double START_HEADING_DEG = -90.0;

    public static double getStartX() {
        return  START_X;
    }
    public static double getStartY() {
        return START_Y;
    }
    public static double getStartHeadingDeg() {
        return START_HEADING_DEG;
    }


    public static final double TARGET_X = 57.0;
    public static final double TARGET_Y = 85.0;

    public static double getTargetX() {
        return TARGET_X;
    }
    public static double getTargetY() {
        return TARGET_Y;
    }
}
