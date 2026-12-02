package org.firstinspires.ftc.teamcode.Util;

public class PIDController {
    private double kP;
    private double kI;
    private double kD;

    private double integral;
    private double lastError;

    private long lastTime;

    public PIDController(double kP, double kI, double kD) {
        this.kP = kP;
        this.kI = kI;
        this.kD = kD;

        reset();
    }

    public double calculate(double target, double current) {
        double error = target - current;

        long currentTime = System.nanoTime();
        double dt = (currentTime - lastTime) / 1e9;

        integral += error * dt;

        double derivative = 0;
        if (dt > 0) {
            derivative = (error - lastError) / dt;
        }

        double output = kP * error + kI * integral + kD * derivative;
        lastError = error;
        lastTime = currentTime;

        return output;
    }

    public void reset() {
        integral = 0;
        lastError = 0;
        lastTime = System.nanoTime();
    }
}
