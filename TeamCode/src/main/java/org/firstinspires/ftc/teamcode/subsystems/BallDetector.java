package org.firstinspires.ftc.teamcode.subsystems;


import com.qualcomm.robotcore.hardware.DigitalChannel;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.util.MovingAverageFilter;

import Ori.Coval.Logging.Logger.KoalaLog;

public class BallDetector extends SubsystemBase {
    private DigitalChannel ball1;
    private DigitalChannel ball2;
    private DigitalChannel ball3;
    private DigitalChannel ball4;

    private int ballCount = 0;
    private int ballCountFiltered = 0;
    private final MovingAverageFilter filter = new MovingAverageFilter(20);

    public BallDetector(HardwareMap hardwareMap) {
        super();
        ball1 = hardwareMap.get(DigitalChannel.class, "ball1");
        ball2 = hardwareMap.get(DigitalChannel.class, "ball2");
        ball3 = hardwareMap.get(DigitalChannel.class, "ball3");
        ball4 = hardwareMap.get(DigitalChannel.class, "ball4");
    }

    @Override
    public void periodic() {
        boolean ball1Value = !ball1.getState();
        boolean ball2Value = !ball2.getState();
        boolean ball3Value = !ball3.getState();
        boolean ball4Value = !ball4.getState();
        ballCount = 0;
        if (ball1Value) {
            ballCount++;
        }
        if (ball2Value) {
            ballCount++;
        }
        if (ball3Value) {
            ballCount++;
        }
        if (ball4Value) {
            ballCount++;
        }
        filter.update(ballCount);
        if (Math.abs(ballCountFiltered - filter.get()) > 0.7) {
            ballCountFiltered = (int) Math.round(filter.get());
        }
        KoalaLog.log("Ball/Count", ballCount, true);
        KoalaLog.log("Ball/CountFilter", ballCountFiltered, true);
        KoalaLog.log("Ball/1", ball1Value, true);
        KoalaLog.log("Ball/2", ball2Value, true);
        KoalaLog.log("Ball/3", ball3Value, true);
        KoalaLog.log("Ball/4", ball4Value, true);
    }

    public int getBallCount() {
        return ballCountFiltered;
    }
}
