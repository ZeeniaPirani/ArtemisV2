package org.firstinspires.ftc.teamcode;

import com.pedropathing.ivy.CommandBuilder;

import dev.nextftc.hardware.actuators.NextMotor;
import dev.nextftc.robot.Mechanism;

public class Shooter implements Mechanism {

    NextMotor shooter = new NextMotor("shooter");


    public Shooter() {
        shooter.setDirection(NextMotor.Direction.FORWARD);
        shooter.setZeroPowerBehavior(NextMotor.ZeroPowerBehavior.FLOAT);
    }

    @Override
    public void periodic() {

    }

    public CommandBuilder idle() {
        return instant(() -> {
            shooter.setThrottle(0);
        });
    }

    public CommandBuilder shoot() {
        return instant(() -> {
            shooter.setThrottle(1);
        });
    }

}
