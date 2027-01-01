package org.firstinspires.ftc.teamcode;

import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.ivy.pedro.PedroCommands;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.pedro.Constants;
import pathviz.PathVisualizer;


@Autonomous
public class AutoTest extends LinearOpMode {

    private final Robot robot = new Robot();

    @Override
    public void runOpMode() throws InterruptedException {

        Follower follower = Constants.create(hardwareMap);

        PathVisualizer.configure(
                () -> follower,
                follower::setPose,
                path -> PedroCommands.follow(follower, path),
                () -> true
        );

        PathVisualizer.registerNamedCommand("INTAKE", robot.intake());
        PathVisualizer.registerNamedCommand("IDLE", robot.idle());
        PathVisualizer.registerNamedCommand("UNJAM", robot.unjam());
        PathVisualizer.registerNamedCommand("SHOOT", robot.shoot());

        Scheduler.reset();

        waitForStart();

        PathVisualizer.buildAuto("Test", true).schedule();

        while(opModeIsActive()) {
            follower.update();
            Scheduler.execute();

        }
    }
}
