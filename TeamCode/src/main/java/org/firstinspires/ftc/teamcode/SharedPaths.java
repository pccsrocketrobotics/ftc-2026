package org.firstinspires.ftc.teamcode;

import static com.pedropathing.api.Paths.*;

import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

public class SharedPaths {

    private final PoseFactory poseFactory = PoseFactory.degrees();

    public final Pose startRight = poseFactory.of(54, 10.2, -90);
    private final Pose shoot1 = poseFactory.of(39, 22, -115);
    private final Pose flower1 = poseFactory.of(16.5898, 46.8421, 180);
    private final Pose parkAfterFlowerStart = poseFactory.of(16.5898, 46.8421, 180);
    private final Pose parkAfterFlower = poseFactory.of(12.6, 96.6, -90);
    private final Pose parkAfterFlowerControl1 = poseFactory.of(40.7751, 56.4497, 0);
    private  ForesightConfig c;

    public SharedPaths(ForesightConfig config){
        this.c = config;
    }


    public Path shoot1() {
        return Paths.line(startRight, shoot1).linear(startRight, shoot1);
    }

    public Path flower1() {
        return Paths.line(shoot1, flower1).constant(flower1).with(
                c.maxVelocityConstraint.at(30.0)
        );
    }

    public Path parkAfterFlower() {
        return Paths.curve(parkAfterFlowerStart, parkAfterFlowerControl1, parkAfterFlower).linear(parkAfterFlowerStart, parkAfterFlower);
    }
}

