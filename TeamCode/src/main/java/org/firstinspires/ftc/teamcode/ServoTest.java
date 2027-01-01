package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp
public class ServoTest extends LinearOpMode {

    public Servo servo;

    @Override
    public void runOpMode() throws InterruptedException {

        servo = hardwareMap.get(Servo.class, "servo");
        servo.setDirection(Servo.Direction.FORWARD);
        servo.setPosition(0);

        waitForStart();

        while (opModeIsActive()) {

            double currentPosition = servo.getPosition();

            if (gamepad1.aWasPressed()) {
                servo.setPosition(currentPosition + 0.01);
            } else if (gamepad1.bWasPressed()) {
                servo.setPosition(currentPosition - 0.01);
            }

            telemetry.addData("servo position", servo.getPosition());
            telemetry.update();
        }

    }
}
