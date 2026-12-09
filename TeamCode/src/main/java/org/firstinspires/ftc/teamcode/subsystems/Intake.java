package org.firstinspires.ftc.teamcode.subsystems;

import  com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.seattlesolvers.solverslib.command.Command;
import com.seattlesolvers.solverslib.command.CommandBase;
import com.seattlesolvers.solverslib.command.SubsystemBase;

import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;
import org.firstinspires.ftc.teamcode.pedro.Constants;

import Ori.Coval.Logging.Logger.KoalaLog;


public class Intake extends SubsystemBase {

    private final DcMotorEx intake;
    public static double INTAKE_POWER = 0.7;
    private double intakePower = 0;
    private final BallDetector ballDetector;

    public Intake(HardwareMap hardwareMap, BallDetector ballDetector1) {
        intake = hardwareMap.get(DcMotorEx.class, "intake");
        intake.setDirection(DcMotorSimple.Direction.REVERSE);
        this.ballDetector = ballDetector1;
    }


    public void periodic() {
        KoalaLog.log("Intake/Power", intakePower, true);
        KoalaLog.log("Intake/Speed", intake.getVelocity(), true);
        if (Constants.LOG_CURRENTS) {
            KoalaLog.log("Intake/Current", intake.getCurrent(CurrentUnit.AMPS), true);
        }
    }

    public void spin(double power) {
        intakePower = power;
        intake.setPower(power);
    }
    public Command inCommand() {
         return startEnd(
              () -> spin(INTAKE_POWER),
              () -> spin(0)
        );
    }

    public Command outCommand() {
        return startEnd(
            () -> spin(-INTAKE_POWER),
            () -> spin(0)
        );
    }

    public Command stopCommand() {
        return startEnd(
            () -> spin(0),
            () -> {}
        );
    }

    public Command instantInCommand() {
        return runOnce(
            () -> spin(INTAKE_POWER)
        );
    }

    public Command instantOutCommand() {
        return runOnce(
            () -> spin(-INTAKE_POWER)
        );
    }

    public Command instantStopCommand() {
        return runOnce(
            () -> spin(0)
        );
    }

    public Command smartInCommand() {
        return new SmartIn();
    }
    class SmartIn extends CommandBase{
        private final ElapsedTime timer = new ElapsedTime();

        public SmartIn() {
            addRequirements(Intake.this);
        }

        @Override
        public void initialize() {
            timer.reset();
            spin(INTAKE_POWER);
        }

        @Override
        public void execute() {
            if (ballDetector.getBallCount() >= 4 && timer.seconds() > 1.0) {
                spin(-INTAKE_POWER);
            } else if (ballDetector.getBallCount() < 4) {
                timer.reset();
                spin(INTAKE_POWER);
            }
        }

        @Override
        public void end(boolean interrupted) {
            spin(0);
        }
    }

}
