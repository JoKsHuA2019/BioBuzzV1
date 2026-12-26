package org.firstinspires.ftc.teamcode.shootertuning;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.config.reflection.ReflectionConfig;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.VoltageSensor;
import com.qualcomm.robotcore.util.Range;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Storage.Storage;

@Config(ShooterTuning.CONFIG_NAME)
@TeleOp(name = "BioBuzz Shooter Tuning", group = "Tuning")
public class ShooterTuning extends OpMode {
    static final String CONFIG_NAME = "BioBuzzShooter";
    public static volatile double targetTicksPerSecond = Storage.SHOOTER_TARGET_TICKS_PER_SECOND;
    public static volatile double P = Storage.SHOOTER_P;
    public static volatile double I = Storage.SHOOTER_I;
    public static volatile double D = Storage.SHOOTER_D;
    public static volatile double kV = Storage.SHOOTER_KV;
    public static volatile double kS = Storage.SHOOTER_KS;

    private DcMotorEx shooter;
    private VoltageSensor battery;
    private Telemetry dashboardTelemetry;
    private double lastTime, lastTarget, lastError, integral;
    private double lastReportTime = -1;

    @Override
    public void init() {
        shooter = hardwareMap.get(DcMotorEx.class, "shooter");
        shooter.setPower(0);
        shooter.setDirection(DcMotor.Direction.FORWARD);
        shooter.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        shooter.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        battery = hardwareMap.voltageSensor.iterator().next();
        FtcDashboard dashboard = FtcDashboard.getInstance();
        dashboard.withConfigRoot(root ->
                root.putVariable(CONFIG_NAME, ReflectionConfig.createVariableFromClass(getClass())));
        dashboardTelemetry = dashboard.getTelemetry();
    }

    @Override
    public void init_loop() {
        telemetry.addLine("Motor off until START");
        report(targetTicksPerSecond, shooter.getVelocity(), 0, battery.getVoltage());
    }

    @Override
    public void loop() {
        if (gamepad1.b) {
            shooter.setPower(0);
            requestOpModeStop();
            return;
        }

        double target = targetTicksPerSecond;
        double velocity = shooter.getVelocity();
        double volts = battery.getVoltage();
        double power = pidfPower(target, velocity, volts);
        shooter.setPower(power);
        report(target, velocity, power, volts);
        telemetry.addLine("B stops the shooter");
    }

    private void report(double target, double velocity, double power, double volts) {
        addReadings(telemetry, target, velocity, power, volts);
        if (time >= lastReportTime && time - lastReportTime < 0.05) return;
        lastReportTime = time;
        addReadings(dashboardTelemetry, target, velocity, power, volts);
        dashboardTelemetry.update();
    }

    private void addReadings(Telemetry output, double target, double velocity, double power, double volts) {
        output.addData("Target ticks/s", target);
        output.addData("Measured ticks/s", velocity);
        output.addData("Motor RPM", velocity * 60 / 28);
        output.addData("Error ticks/s", target - velocity);
        output.addData("Power", power);
        output.addData("Battery V", volts);
        output.addData("P", P);
        output.addData("I", I);
        output.addData("D", D);
        output.addData("kV", kV);
        output.addData("kS", kS);
    }

    private double pidfPower(double target, double velocity, double volts) {
        double elapsed = target == lastTarget ? time - lastTime : 0;
        double error = target - velocity;
        if (elapsed <= 0 || I == 0) {
            integral = 0;
        } else {
            integral = Range.clip(integral + error * elapsed, -1, 1);
        }
        double derivative = elapsed > 0 ? (error - lastError) / elapsed : 0;

        lastTime = time;
        lastTarget = target;
        lastError = error;
        if (target <= 0 || volts <= 0) return 0;

        double feedforward = (kV * target + kS) * Math.max(14 / volts, 1);
        double power = P * error + I * integral + D * derivative + feedforward;
        return Double.isFinite(power) ? Range.clip(power, 0, 1) : 0;
    }

    @Override
    public void stop() {
        if (shooter != null) shooter.setPower(0);
    }
}
