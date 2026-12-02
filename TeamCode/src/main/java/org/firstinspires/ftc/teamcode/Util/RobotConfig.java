package org.firstinspires.ftc.teamcode.Util;

public final class RobotConfig {
    private RobotConfig() {}

    public enum Alliance {
        RED,
        BLUE
    }

    public enum SoftwareType {
        COMPETITION,
        PRACTICE,
        DEBUG
    }

    public static final int TEAM_NUMBER = 25145;
    public static final String TEAM_NAME = "ILC Robotix";
    public static Alliance ALLIANCE = Alliance.BLUE;

    public static final String SOFTWARE_VERSION = "0.1.0";
    public static SoftwareType SOFTWARE_TYPE = SoftwareType.DEBUG;

    public static void logShortInfo(Logger logger) {
        logger.info(
                "%s #%s | %s Build | v%s",
                TEAM_NAME,
                TEAM_NUMBER,
                SOFTWARE_TYPE,
                SOFTWARE_VERSION);
    }
}
