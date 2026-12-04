package org.firstinspires.ftc.teamcode.Util;

public final class World {  
    private World() { }

    public enum MatchPhase {
        AUTO,
        TELE_OP
    }

    public MatchPhase matchPhase = MatchPhase.AUTO;

    public static final double START_X_R_Close = 55.4;
    public static final double START_Y_R_Close = 8.5;


    public static final double START_X_R_Far = 62;
    public static final double START_Y_R_Far = 133;


    public static final double START_X_B_Close = 86;
    public static final double START_Y_B_Close = 133;

    public static final double START_X_B_Far =79;
    public static final double START_Y_B_Far = 8.5;
    public static final double START_HEADING_DEG = -90.0;

    public static double getStartX() {
        if (RobotConfig.ALLIANCE == RobotConfig.Alliance.RED) {
            return RobotConfig.START_POSITION == RobotConfig.StartPosition.CLOSE
                    ? START_X_R_Close
                    : START_X_R_Far;
        }
        return RobotConfig.START_POSITION == RobotConfig.StartPosition.CLOSE
                ? START_X_B_Close
                : START_X_B_Far;
    }

    public static double getStartY() {
        if (RobotConfig.ALLIANCE == RobotConfig.Alliance.RED) {
            return RobotConfig.START_POSITION == RobotConfig.StartPosition.CLOSE
                    ? START_Y_R_Close
                    : START_Y_R_Far;
        }
        return RobotConfig.START_POSITION == RobotConfig.StartPosition.CLOSE
                ? START_Y_B_Close
                : START_Y_B_Far;
    }

    public static double getStartHeadingDeg() {
        return START_HEADING_DEG;
    }


    public static final double TARGET_X_R_Close = 57.5;
    public static final double TARGET_Y_R_Close = 52.0;

    public static final double TARGET_X_R_Far = 57.5;
    public static final double TARGET_Y_R_Far = 82.0;

    public static final double TARGET_X_B_Close = 86.5;
    public static final double TARGET_Y_B_Close = 92.0;

    public static final double TARGET_X_B_Far = 86.5;
    public static final double TARGET_Y_B_Far = 52.0;

    public static double getTargetX(double robotX) {
        if (RobotConfig.ALLIANCE == RobotConfig.Alliance.RED) {
            return Math.abs(robotX - TARGET_Y_R_Close) <= Math.abs(robotX - TARGET_Y_R_Far)
                    ? TARGET_X_R_Close
                    : TARGET_X_R_Far;
        }
        return Math.abs(robotX - TARGET_Y_B_Close) <= Math.abs(robotX - TARGET_Y_B_Far)
                ? TARGET_X_B_Close
                : TARGET_X_B_Far;
    }

    public static double getTargetY(double robotY) {
        if (RobotConfig.ALLIANCE == RobotConfig.Alliance.RED) {
            return Math.abs(robotY - TARGET_Y_R_Close) <= Math.abs(robotY - TARGET_Y_R_Far)
                    ? TARGET_Y_R_Close
                    : TARGET_Y_R_Far;
        }
        return Math.abs(robotY - TARGET_Y_B_Close) <= Math.abs(robotY - TARGET_Y_B_Far)
                ? TARGET_Y_B_Close
                : TARGET_Y_B_Far;
    }

    public static double getTargetX() {
        if (RobotConfig.ALLIANCE == RobotConfig.Alliance.RED) {
            return RobotConfig.START_POSITION == RobotConfig.StartPosition.CLOSE
                    ? TARGET_X_R_Close
                    : TARGET_X_R_Far;
        }
        return RobotConfig.START_POSITION == RobotConfig.StartPosition.CLOSE
                ? TARGET_X_B_Close
                : TARGET_X_B_Far;
    }

    public static double getTargetY() {
        if (RobotConfig.ALLIANCE == RobotConfig.Alliance.RED) {
            return RobotConfig.START_POSITION == RobotConfig.StartPosition.CLOSE
                    ? TARGET_Y_R_Close
                    : TARGET_Y_R_Far;
        }
        return RobotConfig.START_POSITION == RobotConfig.StartPosition.CLOSE
                ? TARGET_Y_B_Close
                : TARGET_Y_B_Far;
    }
}
