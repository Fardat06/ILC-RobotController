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

    private double maxIntegralOutput = Double.MAX_VALUE;

    public void setMaxIntegralOuput(double max) {
        this.maxIntegralOutput = max;
    }

    public void setPID(double kp, double ki, double kd) {
        this.kP = kp;
        this.kI = ki;
        this.kD = kd;
    }

    public double calculate(double target, double current) {
        double error = target - current;

        long currentTime = System.nanoTime();
        double dt = (currentTime - lastTime) / 1e9;

        integral += error * dt;
        if (kI != 0) {
            double limit = maxIntegralOutput / Math.abs(kI);
            integral = Math.max(-limit, Math.min(limit, integral));
        }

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
