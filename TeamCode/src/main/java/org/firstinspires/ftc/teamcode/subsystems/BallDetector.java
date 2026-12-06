package org.firstinspires.ftc.teamcode.subsystems;


import com.qualcomm.robotcore.hardware.DigitalChannel;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;

public class BallDetector extends SubsystemBase {
    private DigitalChannel ball1;
    private DigitalChannel ball2;
    private DigitalChannel ball3;
    private DigitalChannel ball4;

    private int ballCount = 0;

    public BallDetector(HardwareMap hardwareMap) {
        super();
        ball1 = hardwareMap.get(DigitalChannel.class, "ball1");
        ball2 = hardwareMap.get(DigitalChannel.class, "ball2");
        ball3 = hardwareMap.get(DigitalChannel.class, "ball3");
        ball4 = hardwareMap.get(DigitalChannel.class, "ball4");
    }

    @Override
    public void periodic() {
       boolean ball1Value = ball1.getState();
       boolean ball2Value = ball2.getState();

    }
}
