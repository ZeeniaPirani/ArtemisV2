package org.firstinspires.ftc.teamcode;

import com.pedropathing.ivy.CommandBuilder;

import dev.nextftc.hardware.actuators.NextMotor;
import dev.nextftc.robot.Mechanism;

public class Transfer implements Mechanism {

    NextMotor leftTransfer = new NextMotor("transfer1");
    NextMotor rightTransfer = new NextMotor("transfer2");

    public Transfer() {
        leftTransfer.setDirection(NextMotor.Direction.FORWARD);
        rightTransfer.setDirection(NextMotor.Direction.REVERSE);

        leftTransfer.setZeroPowerBehavior(NextMotor.ZeroPowerBehavior.FLOAT);
        rightTransfer.setZeroPowerBehavior(NextMotor.ZeroPowerBehavior.FLOAT);
    }

    public CommandBuilder idle() {
        return instant(() -> {
            leftTransfer.setThrottle(0);
            rightTransfer.setThrottle(0);
        });
    }

    public CommandBuilder intake() {
        return instant(() -> {
           leftTransfer.setThrottle(1);
           rightTransfer.setThrottle(1);
        });
    }

    public CommandBuilder unjam() {
        return instant(() -> {
            leftTransfer.setThrottle(-1);
            rightTransfer.setThrottle(-1);
        });
    }
}
