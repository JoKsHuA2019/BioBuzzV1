package org.firstinspires.ftc.teamcode.shootertuning;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.Range;

import org.firstinspires.ftc.teamcode.Storage.Storage;

@TeleOp(name = "BioBuzz Hood Tuning", group = "Tuning")
public class HoodTuning extends OpMode {
    private Servo hood;
    private int positionPercent;

    @Override
    public void init() {
        hood = hardwareMap.get(Servo.class, "hood");
    }

    @Override
    public void start() {
        gamepad1.resetEdgeDetection();
        setPosition(Storage.HOOD_START_PERCENT);
    }

    @Override
    public void loop() {
        if (gamepad1.dpadUpWasPressed()) setPosition(positionPercent + 1);
        if (gamepad1.dpadDownWasPressed()) setPosition(positionPercent - 1);

        telemetry.addData("Hood position", "%.2f", positionPercent / 100.0);
        telemetry.addLine("Up +0.01 higher arc | Down -0.01 lower arc");
    }

    private void setPosition(int percent) {
        positionPercent = Range.clip(percent, Storage.HOOD_MIN_PERCENT, Storage.HOOD_MAX_PERCENT);
        hood.setPosition(positionPercent / 100.0);
    }
}
