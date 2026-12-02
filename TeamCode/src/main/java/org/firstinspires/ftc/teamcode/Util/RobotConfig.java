package org.firstinspires.ftc.teamcode.Util;

public final class RobotConfig {
    private RobotConfig() {}

    public enum TeamColor {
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
    public static TeamColor TEAM_COLOR = TeamColor.BLUE;

    public static final String SOFTWARE_VERSION = "0.1.0";
    public static SoftwareType SOFTWARE_TYPE = SoftwareType.DEBUG;

    public static final String FRONT_LEFT = "frontLeft";
    public static final String BACK_LEFT = "backLeft";
    public static final String FRONT_RIGHT = "frontRight";
    public static final String BACK_RIGHT = "backRight";
    public static final String INTAKE_MOTOR = "intake";
    public static final String TURRET_MOTOR = "turretMotor";
    public static final String TURRET_MOTOR1 = "turretMotor1";
    public static final String ROTATION_MOTOR = "rotationMotor";
    public static final String HOOD_SERVO = "hoodServo";
    public static final String PINPOINT = "pinpoint";

    public static String description() {
        return String.format(
                "FTC Team %d | %s | %s Alliance | %s Build | v%s",
                TEAM_NUMBER,
                TEAM_NAME,
                TEAM_COLOR,
                SOFTWARE_TYPE,
                SOFTWARE_VERSION
        );
    }
}
