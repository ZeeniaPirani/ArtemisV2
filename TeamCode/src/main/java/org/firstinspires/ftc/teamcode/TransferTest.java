package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp
public class TransferTest extends LinearOpMode {

    public DcMotor transfer1, transfer2;
    public Servo servo;

    @Override
    public void runOpMode() throws InterruptedException {

        transfer1 = hardwareMap.get(DcMotor.class, "transfer1");
        transfer2 = hardwareMap.get(DcMotor.class, "transfer2");
        servo = hardwareMap.get(Servo.class, "servo");

        transfer1.setDirection(DcMotorSimple.Direction.FORWARD);
        transfer2.setDirection(DcMotorSimple.Direction.REVERSE);
        servo.setDirection(Servo.Direction.FORWARD);

        transfer1.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        transfer2.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);

        servo.setPosition(0);

        waitForStart();

        while (opModeIsActive()) {

            if (gamepad1.left_bumper) {
                transfer1.setPower(1);
                transfer2.setPower(1);
            } else if (gamepad1.right_bumper) {
                transfer1.setPower(-1);
                transfer2.setPower(-1);
            } else {
                transfer1.setPower(0);
                transfer2.setPower(0);
            }

            if (gamepad1.aWasPressed()) {
                servo.setPosition(0.2);
            } else if (gamepad1.bWasPressed()) {
                servo.setPosition(0);
            }

        }
    }
}
