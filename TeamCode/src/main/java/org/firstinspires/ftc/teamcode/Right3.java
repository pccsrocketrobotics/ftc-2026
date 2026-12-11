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
public class Right3 extends CommonOpMode{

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
            intake.instantInCommand(),
            new ParallelDeadlineGroup(
                new WaitCommand(4000),
                drive.follow(paths.garden())
            ),
            drive.follow(paths.shoot2Right()),
            new ParallelDeadlineGroup(
                new WaitCommand(18000),
                new SequentialCommandGroup(
                    vision.hiveTipped(),
                    gate.gateOpenCommand(),
                    new WaitCommand(Shooter.SHOOT_TIME),
                    gate.gateCloseCommand(),
                    intake.instantInCommand(),
                    new ParallelDeadlineGroup(
                        new WaitCommand(3500),
                        drive.follow(paths.flower1Second())
                    ),
                    drive.follow(paths.shoot3Right()),
                    flowerCollector.instantWristUpCommand(),
                    gate.gateOpenCommand(),
                    new WaitCommand(Shooter.SHOOT_TIME),
                    gate.gateCloseCommand()
                )
            ),
            transfer.instantStopCommand(),
            intake.instantStopCommand(),
            drive.follow(paths.parkAfterShoot3())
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
