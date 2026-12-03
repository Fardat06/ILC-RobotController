package org.firstinspires.ftc.teamcode.Util;

public final class World {
    private World() { }

    // TODO: Multiple based on alliance / tipped

    public static final double START_X = 22;
    public static final double START_Y = 132;

    public static final double START_X_R_Close = 55.4;
    public static final double START_Y_R_Close = 8.5;


//    START POSE - FAR, PT CA E FLOWER, ROBOTUL O SA FIE LANGA FLOWER PE ACC TILE, DAR DOAR PE AL 3 LEA
    public static final double START_X_R_Far = 62;
    public static final double START_Y_R_Far = 133;


    public static final double START_X_B_Close = 86;
    public static final double START_Y_B_Close = 133;


    public static final double START_X_B_Far =79;
    public static final double START_Y_B_Far = 8.5;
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
