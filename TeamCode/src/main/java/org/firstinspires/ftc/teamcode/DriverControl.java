package org.firstinspires.ftc.teamcode;

import com.pedropathing.api.PoseFactory;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.seattlesolvers.solverslib.command.InstantCommand;
import com.seattlesolvers.solverslib.command.button.Trigger;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;
import org.firstinspires.ftc.teamcode.subsystems.Shooter;

import java.util.function.BooleanSupplier;

import Ori.Coval.Logging.Logger.KoalaLog;

@TeleOp
public class DriverControl extends CommonOpMode {
    private boolean autoStart = true;
    @Override
    public void initialize() {
        //setup subsystems
        super.initialize();
        PoseFactory p = PoseFactory.degrees();

        // 1. Wrap the gamepads
        GamepadEx driver = new GamepadEx(gamepad1);
        GamepadEx operater = new GamepadEx(gamepad2);



        // 2. Bind buttons to commands

        //Driver
        drive.setDefaultCommand(
                drive.manualDrive(gamepad1)
        );
        driver.getGamepadButton(GamepadKeys.Button.LEFT_BUMPER).whenPressed(flowerCollector.wristDownCommand());
        driver.getGamepadButton(GamepadKeys.Button.RIGHT_BUMPER).whenPressed(flowerCollector.wristUpCommand());
//        FIXME: this doesn't work as intended since initialize runs once at op mode init, not in a loop
//        if (ballDetector.getBallCount() >= 4) {
//            intake.instantOutCommand();
//        }

        // These triggers stay true until all d-pad buttons are released
        Trigger cornerLeft  = dpadLatch(() -> gamepad1.dpad_down && gamepad1.dpad_left);
        Trigger cornerRight = dpadLatch(() -> gamepad1.dpad_down && gamepad1.dpad_right);
        Trigger farLeft  = dpadLatch(() -> gamepad1.dpad_up && gamepad1.dpad_left);
        Trigger farRight = dpadLatch(() -> gamepad1.dpad_up && gamepad1.dpad_right);
        Trigger middleLeft  = new Trigger(() -> gamepad1.dpad_left  && !gamepad1.dpad_down).and(cornerLeft.negate()).and(farLeft.negate());
        Trigger middleRight = new Trigger(() -> gamepad1.dpad_right && !gamepad1.dpad_down).and(cornerRight.negate()).and(farRight.negate());

        cornerLeft.whileActiveOnce(drive.assist(p.of(41,119.5,115)).alongWith(shooter.instantShootCommand(() -> Shooter.SPEED1)));
        cornerRight.whileActiveOnce(drive.assist(p.of(39,22.5,-115)).alongWith(shooter.instantShootCommand(() -> Shooter.SPEED1)));
        farLeft.whileActiveOnce(drive.assist(p.of(83,119.5,65)).alongWith(shooter.instantShootCommand(() -> Shooter.SPEED1)));
        farRight.whileActiveOnce(drive.assist(p.of(81,22.5,-65)).alongWith(shooter.instantShootCommand(() -> Shooter.SPEED1)));
        middleLeft.whileActiveOnce(drive.assist(p.of(62,129,90)).alongWith(shooter.instantShootCommand(() -> Shooter.SPEED2)));
        middleRight.whileActiveOnce(drive.assist(p.of(60,11,-90)).alongWith(shooter.instantShootCommand(() -> Shooter.SPEED2)));


        driver.getGamepadButton(GamepadKeys.Button.PS).whenPressed(new InstantCommand(() -> drive.resetFieldCentric()));
        driver.getGamepadButton(GamepadKeys.Button.BACK).whenPressed(new InstantCommand(() -> drive.resetPose()));


        //Operator

        operater.getGamepadButton(GamepadKeys.Button.DPAD_DOWN).whenPressed(intake.outCommand().alongWith(transfer.outCommand()));
        operater.getGamepadButton(GamepadKeys.Button.DPAD_UP).whenPressed(intake.inCommand().alongWith(transfer.inCommand()));
        operater.getGamepadButton(GamepadKeys.Button.DPAD_LEFT).whenPressed(intake.stopCommand().alongWith(transfer.stopCommand()));
        operater.getGamepadButton(GamepadKeys.Button.DPAD_RIGHT).whenPressed(intake.outCommand().alongWith(transfer.inCommand()));

        operater.getGamepadButton(GamepadKeys.Button.Y).whenPressed(shooter.stopCommand());
        operater.getGamepadButton(GamepadKeys.Button.X).whenPressed(shooter.shootCommand(() -> Shooter.SPEED1));
        operater.getGamepadButton(GamepadKeys.Button.A).whenPressed(shooter.shootCommand(() -> Shooter.SPEED2));
        operater.getGamepadButton(GamepadKeys.Button.B).whenPressed(shooter.shootCommand(() -> Shooter.SPEED3));
        operater.getGamepadButton(GamepadKeys.Button.BACK).whenPressed(shooter.smartShoot());


        operater.getGamepadButton(GamepadKeys.Button.RIGHT_BUMPER).whenHeld(gate.gateOpenCommand()).whenReleased(gate.gateCloseCommand());
    }

    // Turns on when `on` is true, stays on until all d-pad buttons are released
    private Trigger dpadLatch(BooleanSupplier on) {
        boolean[] state = {false};
        return new Trigger(() -> {
            boolean anyDpad = gamepad1.dpad_down || gamepad1.dpad_up || gamepad1.dpad_left || gamepad1.dpad_right;
            if (on.getAsBoolean()) {
                state[0] = true;
            } else if (!anyDpad) {
                state[0] = false;
            }
            return state[0];
        });
    }

    @Override
    public void initialize_loop() {
        super.initialize_loop();
        if(gamepad1.start || gamepad2.start){
            autoStart = false;
        }
        telemetry.addData( "autoStart", autoStart);
        telemetry.update();
    }

    @Override
    public void preRun() {
        super.preRun();
        if(autoStart) {
            schedule(cheeseS.inSideCommand());
            schedule(gate.gateCloseCommand());
            schedule(shooter.shootCommand(() -> Shooter.SPEED2));
            schedule(intake.inCommand());
            schedule(transfer.inCommand());
        }

    }

    @Override
    public void end() {
        super.end();
        KoalaLog.stop();
    }
}