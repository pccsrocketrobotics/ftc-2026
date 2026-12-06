package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
import com.seattlesolvers.solverslib.command.SubsystemBase;

public class RGBlights extends SubsystemBase {
   private static final double OFF = 0.0;
    private static final double YELLOW = 0.388;
    private final BallDetector ballDetector;
    private final Servo light1;
    private final Servo light2;
    private final Servo light3;
    private final Servo light4;
    public RGBlights(HardwareMap hardwareMap, BallDetector ballDetector) {
        super();
        this.ballDetector = ballDetector;

        light1 = hardwareMap.get(Servo.class, "light1");
        light2 = hardwareMap.get(Servo.class, "light2");
        light3 = hardwareMap.get(Servo.class, "light3");
        light4 = hardwareMap.get(Servo.class, "light4");
}

    public void periodic() {
        int ballCount = ballDetector.getBallCount();

        light1.setPosition(ballCount >= 1 ? YELLOW : OFF);
        light2.setPosition(ballCount >= 2 ? YELLOW : OFF);
        light3.setPosition(ballCount >= 3 ? YELLOW : OFF);
        light4.setPosition(ballCount >= 4 ? YELLOW : OFF);
    }
}
