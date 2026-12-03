package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.seattlesolvers.solverslib.command.Command;
import com.seattlesolvers.solverslib.command.ParallelCommandGroup;
import com.seattlesolvers.solverslib.command.ParallelDeadlineGroup;
import com.seattlesolvers.solverslib.command.SequentialCommandGroup;
import com.seattlesolvers.solverslib.command.WaitCommand;

import org.firstinspires.ftc.teamcode.subsystems.Shooter;

import Ori.Coval.Logging.Logger.KoalaLog;

@Autonomous(preselectTeleOp = "DriverControl")
public class Right2Under extends CommonOpMode{

    private Command auton;

    @Override
    public void initialize() {
        super.initialize();
        SharedPaths paths = new SharedPaths(drive.foresightConfig());
        setStartPose(paths.startRight);

        auton = new SequentialCommandGroup(
            shooter.instantShootCommand(() -> Shooter.AUTON_RIGHT),
            transfer.instantInCommand(),
            drive.follow(paths.shoot1()),
            flowerCollector.intstantWristDownCommand(),
            gate.gateOpenCommand(),
            new WaitCommand(Shooter.SHOOT_TIME),
            gate.gateCloseCommand(),
//            shooter.instantStopCommand(),
            intake.instantInCommand(),
            new ParallelDeadlineGroup(
                    new WaitCommand(4000),
                    drive.follow(paths.flower1())
            ),
            new ParallelCommandGroup(
                drive.follow(paths.shoot2Under()),
                new SequentialCommandGroup(
                    new WaitCommand(500),
                    flowerCollector.instantWristUpCommand(),
                    new WaitCommand(500),
                    intake.instantOutCommand()
                )
            ),
            flowerCollector.intstantWristDownCommand(),
            gate.gateOpenCommand(),
            new WaitCommand(Shooter.SHOOT_TIME),
            gate.gateCloseCommand(),
            intake.instantInCommand(),
            new ParallelDeadlineGroup(
                    new WaitCommand(4000),
                    drive.follow(paths.flower2())
            ),
            drive.follow(paths.shoot3()),
            flowerCollector.instantWristUpCommand(),
            gate.gateOpenCommand(),
            new WaitCommand(Shooter.SHOOT_TIME),
            gate.gateCloseCommand(),
            transfer.instantStopCommand(),
            intake.instantStopCommand(),
            drive.follow(paths.parkAfterShoot2())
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
