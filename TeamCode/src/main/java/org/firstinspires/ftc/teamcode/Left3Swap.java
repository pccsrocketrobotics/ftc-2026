package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.seattlesolvers.solverslib.command.Command;
import com.seattlesolvers.solverslib.command.ParallelDeadlineGroup;
import com.seattlesolvers.solverslib.command.SequentialCommandGroup;
import com.seattlesolvers.solverslib.command.WaitCommand;

import org.firstinspires.ftc.teamcode.subsystems.Shooter;

import Ori.Coval.Logging.Logger.KoalaLog;

@Autonomous(preselectTeleOp = "DriverControl")
public class Left3Swap extends CommonOpMode {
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
                new WaitCommand(3000),
                drive.follow(paths.flower1Left())
            ),
            intake.instantStopCommand(),
            drive.follow(paths.flowertoSetup()),
            flowerCollector.instantWristUpCommand(),
            drive.follow(paths.shootToParkSetup()),
            vision.hiveTipped().withTimeout(5000),
            gate.gateOpenCommand(),
            new WaitCommand(3000),
            gate.gateCloseCommand(),
            intake.instantStopCommand(),
            transfer.instantStopCommand(),
            drive.follow(paths.shootToParkSetup()),
            drive.follow(paths.splitToPark())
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
