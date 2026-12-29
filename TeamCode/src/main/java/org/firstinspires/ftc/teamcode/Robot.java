package org.firstinspires.ftc.teamcode;

import com.pedropathing.ivy.CommandBuilder;
import com.pedropathing.ivy.pedro.PedroCommands;

import java.util.Set;

import static com.pedropathing.ivy.groups.Groups.parallel;

import dev.nextftc.robot.Mechanism;
import dev.nextftc.robot.NextRobot;
import pathviz.PathVisualizer;

public class Robot implements NextRobot {
    public final Transfer transfer = new Transfer();
    public final Shooter shooter = new Shooter();


    @Override
    public Set<Mechanism> getMechanisms() {
        return Set.of(transfer, shooter);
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


}
