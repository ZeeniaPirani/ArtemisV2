package org.firstinspires.ftc.teamcode;

import com.pedropathing.ivy.CommandBuilder;
import com.qualcomm.robotcore.hardware.Gamepad;

import java.util.Set;

import static com.pedropathing.ivy.groups.Groups.parallel;

import dev.nextftc.robot.Mechanism;
import dev.nextftc.robot.NextRobot;

public class Robot implements NextRobot {

    public final Transfer transfer = new Transfer();
    public final Shooter shooter = new Shooter();
    public final Drivetrain drivetrain = new Drivetrain();

    public enum State {
        IDLE,
        INTAKE,
        SHOOT,
        UNJAM
    }

    private State currentState = State.IDLE;
    private boolean previousX = false;

    @Override
    public Set<Mechanism> getMechanisms() {
        return Set.of(drivetrain, transfer, shooter);
    }

    public void resetControls() {
        currentState = State.IDLE;
        previousX = false;
        idle().schedule();
    }

    public void updateControls(Gamepad gamepad1) {
        State nextState;

        if (gamepad1.a) {
            nextState = State.UNJAM;
        } else if (gamepad1.right_bumper) {
            nextState = State.SHOOT;
        } else if (gamepad1.left_bumper) {
            nextState = State.INTAKE;
        } else {
            nextState = State.IDLE;
        }

        if (nextState != currentState) {
            currentState = nextState;

            switch (currentState) {
                case INTAKE:
                    intake().schedule();
                    break;

                case SHOOT:
                    shoot().schedule();
                    break;

                case UNJAM:
                    unjam().schedule();
                    break;

                case IDLE:
                    idle().schedule();
                    break;
            }
        }

        // Reset FOC once per X button press
        if (gamepad1.x && !previousX) {
            drivetrain.resetFOC().schedule();
        }

        previousX = gamepad1.x;
    }

    public State getState() {
        return currentState;
    }

    public CommandBuilder intake() {
        return parallel(
                transfer.intake(),
                shooter.idle()
        );
    }

    public CommandBuilder idle() {
        return parallel(
                transfer.idle(),
                shooter.idle()
        );
    }

    public CommandBuilder unjam() {
        return parallel(
                transfer.unjam(),
                shooter.idle()
        );
    }

    public CommandBuilder shoot() {
        return parallel(
                transfer.intake(),
                shooter.shoot()
        );
    }


}
