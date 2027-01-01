package org.firstinspires.ftc.teamcode;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.gamepad1;

import com.pedropathing.algorithm.Foresight;
import com.pedropathing.follower.Follower;
import com.pedropathing.follower.ManualDrive;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.CommandBuilder;
import com.pedropathing.ivy.commands.Commands;
import com.pedropathing.math.Pose;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.pedro.Constants;

import dev.nextftc.robot.Mechanism;

public class Drivetrain implements Mechanism {

    public Follower follower;
    public Gamepad g1;
    private Double driverForwardHeading = null;

    public void initiaize(HardwareMap hardwareMap, Gamepad gamepad) {
        follower = new Follower(
                new PinpointLocalizer(hardwareMap, Constants.localizerConfig),
                new Mecanum(hardwareMap, Constants.drivetrainConfig),
                new Foresight(Constants.foresightConfig));

        g1 = gamepad;

        driverForwardHeading = null;
    }

    @Override
    public void periodic() {
        if (follower != null) {
            follower.update();
        }
    }

    public CommandBuilder hold(Pose pose) {
        return instant(() -> {
            follower.hold(pose);
        });
    }

    public CommandBuilder drive(Utils.Alliance alliance) {
        return infinite(() -> {
            double forwardHeading = alliance == Utils.Alliance.BLUE
                    ? Math.PI : 0.0;

            if (driverForwardHeading != null) {
                forwardHeading = driverForwardHeading;
            }

            double heading = follower.pose().heading() - forwardHeading;

            follower.manual(ManualDrive.fieldCentric(
                    -g1.left_stick_y,
                    g1.left_stick_x,
                    g1.right_stick_x,
                    heading
            ));
        }).setEnd(condition -> follower.manual(0, 0, 0));
    }
    public Command resetFOC() {
        return Commands.instant(() -> {
            driverForwardHeading = follower.pose().heading();
        });
    }

}
