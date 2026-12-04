package org.firstinspires.ftc.teamcode.Util;

public final class World {  
    private World() { }

    public enum MatchPhase {
        AUTO,
        TELE_OP
    }

    public static final double FIELD_SIZE = 144;

    public MatchPhase matchPhase = MatchPhase.AUTO;

    public static final double START_X_RED_CLOSE = 55.4;
    public static final double START_Y_RED_CLOSE = 8.5;

    public static final double START_X_RED_FAR = 62;
    public static final double START_Y_RED_FAR = 133;

    public static final double START_X_BLUE_CLOSE = 86;
    public static final double START_Y_BLUE_CLOSE = 133;

    public static final double START_X_BLUE_FAR = 79;
    public static final double START_Y_BLUE_FAR = 8.0;

    public static double getStartX() {
        if (RobotConfig.ALLIANCE == RobotConfig.Alliance.RED) {
            return RobotConfig.START_POSITION == RobotConfig.StartPosition.CLOSE
                    ? START_X_RED_CLOSE
                    : START_X_RED_FAR;
        }
        return RobotConfig.START_POSITION == RobotConfig.StartPosition.CLOSE
                ? START_X_BLUE_CLOSE
                : START_X_BLUE_FAR;
    }

    public static double getStartY() {
        if (RobotConfig.ALLIANCE == RobotConfig.Alliance.RED) {
            return RobotConfig.START_POSITION == RobotConfig.StartPosition.CLOSE
                    ? START_Y_RED_CLOSE
                    : START_Y_RED_FAR;
        }
        return RobotConfig.START_POSITION == RobotConfig.StartPosition.CLOSE
                ? START_Y_BLUE_CLOSE
                : START_Y_BLUE_FAR;
    }

    public static double getStartHeadingDeg() {
        switch (RobotConfig.START_POSITION) {
            case CLOSE:
                if (RobotConfig.ALLIANCE == RobotConfig.Alliance.BLUE) return -90.0;
                return 90.0;
            case FAR:
                if (RobotConfig.ALLIANCE == RobotConfig.Alliance.BLUE) return 90.0;
                return -90.0;
        }

        return 0.0;
    }

    public static final double TARGET_X_RED_CLOSE = 57.5;
    public static final double TARGET_Y_RED_CLOSE = 58.0;

    public static final double TARGET_X_RED_FAR = 57.5;
    public static final double TARGET_Y_RED_FAR = 82.0;

    public static final double TARGET_X_BLUE_CLOSE = 84;
    public static final double TARGET_Y_BLUE_CLOSE = 82.0;

    public static final double TARGET_X_BLUE_FAR = 84;
    public static final double TARGET_Y_BLUE_FAR = 58.0;

    public static double getTargetX(double robotX) {
        if (RobotConfig.ALLIANCE == RobotConfig.Alliance.RED) {
            return Math.abs(robotX - TARGET_X_RED_CLOSE) <= Math.abs(robotX - TARGET_X_RED_FAR)
                    ? TARGET_X_RED_CLOSE
                    : TARGET_X_RED_FAR;
        }
        return Math.abs(robotX - TARGET_X_BLUE_CLOSE) <= Math.abs(robotX - TARGET_X_BLUE_FAR)
                ? TARGET_X_BLUE_CLOSE
                : TARGET_X_BLUE_FAR;
    }

    public static double getTargetY(double robotY) {
        if (RobotConfig.ALLIANCE == RobotConfig.Alliance.RED) {
            return Math.abs(robotY - TARGET_Y_RED_CLOSE) <= Math.abs(robotY - TARGET_Y_RED_FAR)
                    ? TARGET_Y_RED_CLOSE
                    : TARGET_Y_RED_FAR;
        }
        return Math.abs(robotY - TARGET_Y_BLUE_CLOSE) <= Math.abs(robotY - TARGET_Y_BLUE_FAR)
                ? TARGET_Y_BLUE_CLOSE
                : TARGET_Y_BLUE_FAR;
    }

    public static double getTargetX() {
        if (RobotConfig.ALLIANCE == RobotConfig.Alliance.RED) {
            return RobotConfig.START_POSITION == RobotConfig.StartPosition.CLOSE
                    ? TARGET_X_RED_CLOSE
                    : TARGET_X_RED_FAR;
        }
        return RobotConfig.START_POSITION == RobotConfig.StartPosition.CLOSE
                ? TARGET_X_BLUE_CLOSE
                : TARGET_X_BLUE_FAR;
    }

    public static double getTargetY() {
        if (RobotConfig.ALLIANCE == RobotConfig.Alliance.RED) {
            return RobotConfig.START_POSITION == RobotConfig.StartPosition.CLOSE
                    ? TARGET_Y_RED_CLOSE
                    : TARGET_Y_RED_FAR;
        }
        return RobotConfig.START_POSITION == RobotConfig.StartPosition.CLOSE
                ? TARGET_Y_BLUE_CLOSE
                : TARGET_Y_BLUE_FAR;
    }

    private static boolean hasEndPose = false;
    private static double endX, endY, endHeadingDeg;

    public static void saveEndPose(double x, double y, double headingRad) {
        endX = x;
        endY = y;
        endHeadingDeg = Math.toDegrees(headingRad);
        hasEndPose = true;
    }
    public static void clearEndPose() { hasEndPose = false; }
    public static boolean hasEndPose() { return hasEndPose; }
    public static double getEndX() { return endX; }
    public static double getEndY() { return endY; }
    public static double getEndHeadingDeg() { return endHeadingDeg; }
}
