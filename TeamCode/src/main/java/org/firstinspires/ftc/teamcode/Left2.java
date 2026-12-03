package org.firstinspires.ftc.teamcode;

import static com.pedropathing.api.Paths.curve;
import static com.pedropathing.api.Paths.line;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.seattlesolvers.solverslib.command.Command;
import com.seattlesolvers.solverslib.command.ParallelCommandGroup;
import com.seattlesolvers.solverslib.command.ParallelDeadlineGroup;
import com.seattlesolvers.solverslib.command.SelectCommand;
import com.seattlesolvers.solverslib.command.SequentialCommandGroup;
import com.seattlesolvers.solverslib.command.WaitCommand;

import org.firstinspires.ftc.teamcode.subsystems.Shooter;
import org.firstinspires.ftc.teamcode.subsystems.Vision;

import Ori.Coval.Logging.Logger.KoalaLog;
@Autonomous(preselectTeleOp = "DriverControl")
public class Left2 extends CommonOpMode {
    private Command auton;

    @Override
    public void initialize() {
        super.initialize();
        SharedPaths paths = new SharedPaths(drive.foresightConfig());
        setStartPose(paths.startLeft);

        auton = new SequentialCommandGroup(
                shooter.instantShootCommand(() -> Shooter.AUTON_RIGHT),
                transfer.instantInCommand(),
                drive.follow(paths.shoot1Left()),
                vision.hiveTipped().withTimeout(16000),
                flowerCollector.intstantWristDownCommand(),
                gate.gateOpenCommand(),
                new WaitCommand(Shooter.SHOOT_TIME),
                gate.gateCloseCommand(),
                intake.instantInCommand(),
                new ParallelDeadlineGroup(
                        new WaitCommand(4000),
                        drive.follow(paths.flower1Left())
                ),

                drive.follow(paths.shoot2Left()),
                flowerCollector.instantWristUpCommand(),
                gate.gateOpenCommand(),
                new WaitCommand(Shooter.SHOOT_TIME),
                gate.gateCloseCommand(),
                transfer.instantStopCommand(),
                intake.instantStopCommand(),
                drive.follow(paths.parkLeft())
        );
    }

    @Override
    public void preRun() {
        super.preRun();
        auton.schedule();
        KoalaLog.log("DS:autonomous", true, false);
    }

    @Override
    public void end() {
        super.end();
        KoalaLog.log("DS:autonomous", false, false);
    }
}
