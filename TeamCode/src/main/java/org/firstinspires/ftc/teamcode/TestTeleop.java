package org.firstinspires.ftc.teamcode;

import com.pedropathing.ivy.Scheduler;

import java.lang.annotation.Annotation;

import dev.nextftc.robot.opmode.BulkReadHook;
import dev.nextftc.robot.opmode.NextOpMode;
import dev.nextftc.robot.opmode.NextTeleop;
import dev.nextftc.robot.triggers.CommandGamepad;

@NextTeleop(name = "Test Teleop")
public class TestTeleop extends NextOpMode {

    public Robot robot;

    public TestTeleop(Robot robot) {
        super(robot, BulkReadHook.INSTANCE);
        this.robot = robot;

        robot.drivetrain.initiaize(hardwareMap, gamepad1);
    }

    @Override
    public void start() {
        robot.resetControls();
        robot.drivetrain.drive(Utils.Alliance.BLUE).schedule();
    }

    @Override
    public void periodic() {
        robot.updateControls(gamepad1);
    }
}
