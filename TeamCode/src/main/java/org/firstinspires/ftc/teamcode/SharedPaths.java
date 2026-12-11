package org.firstinspires.ftc.teamcode;

import static com.pedropathing.api.Paths.*;

import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.paths.interpolator.Interpolator;

public class SharedPaths {

    private final PoseFactory poseFactory = PoseFactory.degrees();

    public final Pose startRight = poseFactory.of(54, 10.2, -90);
    public final Pose startShoot = poseFactory.of(60, 11, -90);
    public final Pose startLeft = poseFactory.of(31.8, 130.7, 90);
    private final Pose shoot1 = poseFactory.of(39, 22, -117);
    private final Pose parkAfterFlowerStart = poseFactory.of(14.9452, 47, 180);
    private final Pose parkAfterFlower = poseFactory.of(15, 92, -90);
    private final Pose parkAfterFlowerControl1 = poseFactory.of(40.7751, 56.4497, 0);
    private final Pose flower1 = poseFactory.of(14.9452, 47, 180);
    private final Pose flower1Control1 = poseFactory.of(37.675, 45.3132, 0);
    private final Pose shoot2Start = poseFactory.of(14.9452, 47, 180);
    private final Pose shoot2 = poseFactory.of(39, 120, 115);
    private final Pose shoot2Control1 = poseFactory.of(45.67, 36.74, 0);
    private final Pose shoot2Control2 = poseFactory.of(26.0809, 104.4305, 0);
    private final Pose parkAfterShoot2Start = poseFactory.of(39, 120, 115);
    private final Pose parkAfterShoot2 = poseFactory.of(15, 92, -90);
    private final Pose parkAfterShoot2Control1 = poseFactory.of(22.822, 84.27, 0);
    private final Pose flower2 = poseFactory.of(50, 128, 90);
    private final Pose flower2Control1 = poseFactory.of(50.4545, 94.8345, 0);
    private final Pose shoot3Start = poseFactory.of(50, 128, 90);
    private final Pose shoot3 = poseFactory.of(39, 120, 115);
    private final Pose shoot3Control1 = poseFactory.of(50.4545, 94.8345, 0);
    private final Pose shoot1Left = poseFactory.of(43, 120, 115);
    private final Pose flower1Left = poseFactory.of(50, 128, 90);
    private final Pose flower1LeftControl1 = poseFactory.of(46.8319, 104.1592, 0);
    private final Pose shoot2LeftStart = poseFactory.of(50, 128, 90);
    private final Pose shoot2Left = poseFactory.of(43, 120, 115);
    private final Pose shoot2LeftControl1 = poseFactory.of(46.5215, 103.3298, 0);
    private final Pose parkLeftStart = poseFactory.of(43, 120, 115);
    private final Pose parkLeft = poseFactory.of(15, 120, 90);

    private final Pose shoot2Under1 = poseFactory.of(25.8107, 45.7556, 180);
    private final Pose shoot2Under2Start = poseFactory.of(25.8107, 45.7556, 180);
    private final Pose shoot2Under2 = poseFactory.of(64, 41.101, 90);
    private final Pose shoot2Under2Control1 = poseFactory.of(41.829, 13.8395, 0);
    private final Pose shoot2Under3 = poseFactory.of(64, 117.3749, 90);
    private final Pose shoot2Under4 = poseFactory.of(39, 120, 115);

    private final Pose shoot2RightStart = poseFactory.of(14.9452, 47, 180);
    private final Pose shoot2Right = poseFactory.of(39, 22, -117);
    private final Pose shoot2RightControl1 = poseFactory.of(37.67, 45.31, 0);
    private final Pose garden = poseFactory.of(8, 4, 180);
    private final Pose gardenControl1 = poseFactory.of(30, 5, 0);
    private final Pose halfwaySplit = poseFactory.of(61.1973, 105.986, 166.5847);
    private final Pose point2Control1 = poseFactory.of(48.4424, 109.0283, 0);
    private final Pose shoot2Swap1 = poseFactory.of(64.1021, 102.4137, 90);
    private final Pose shoot2Swap1Control1 = poseFactory.of(50.4835, 105.3687, 0);
    private final Pose shoot2ShootStart = poseFactory.of(64.1021, 102.4137, 90);
    private final Pose shoot2Shoot = poseFactory.of(60.1, 11, -90);
    private final Pose parkSwap = poseFactory.of(63.9578, 101.6272, -92.4375);
    private final Pose parkLeftSwapStart = poseFactory.of(63.9578, 101.6272, -92.4375);
    private final Pose garden1 = poseFactory.of(32, 6, 185);
    private final Pose garden2 = poseFactory.of(13, 6, 183);
    private final Pose shoot2RightSegment1Heading = poseFactory.of(39, 22, 180);
    private final Pose shoot2RightSegment2Heading = poseFactory.of(39, 22, -117);
    private final Pose flower1Second = poseFactory.of(14.9452, 47, 180);
    private final Pose flower1SecondControl1 = poseFactory.of(37.675, 45.3132, 0);
    private final Pose shoot3RightStart = poseFactory.of(14.9452, 47, 180);
    private final Pose shoot3Right = poseFactory.of(39, 22, -115);
    private final Pose shoot3RightControl1 = poseFactory.of(44.5636, 48.634, 0);
    private final Pose shoot3RightControl2 = poseFactory.of(33.3574, 29.2851, 0);
    private final Pose parkAfterShoot3Start = poseFactory.of(39, 22, -117);
    private final Pose parkAfterShoot3 = poseFactory.of(15, 92, -90);
    private final Pose parkAfterShoot3Control1 = poseFactory.of(20.3785, 42.4589, 0);
    private final Pose garden1Under = poseFactory.of(63.3773, 117.5216, 90);
    private final Pose garden2Under = poseFactory.of(64.203, 40.6056, 90.6151);
    private final Pose garden3Under = poseFactory.of(28.7851, 8.0499, 180);
    private final Pose garden4Under = poseFactory.of(9.7448, 8.0404, 180);
    private final Pose parkAfterGardenStart = poseFactory.of(9.7448, 8.0404, 180);
    private final Pose parkAfterGarden = poseFactory.of(15, 92, -90);
    private final Pose parkAfterGardenControl1 = poseFactory.of(22.9901, 7.2563, 0);
    private final Pose parkAfterGardenControl2 = poseFactory.of(36.6473, 57.2835, 0);
    private final Pose parkUnder1 = poseFactory.of(63.3773, 117.5216, 90);
    private final Pose parkUnder2 = poseFactory.of(63.5304, 33.0388, 90);
    private final Pose parkUnder3 = poseFactory.of(15, 92, 90);
    private final Pose parkUnder3Control1 = poseFactory.of(22.9901, 7.2563, 0);
    private final Pose parkUnder3Control2 = poseFactory.of(36.6473, 57.2835, 0);
    private ForesightConfig c;

    public SharedPaths(ForesightConfig config) {
        this.c = config;
    }


    public Path shoot1() {
        return Paths.line(startRight, shoot1).linear(startRight, shoot1);
    }

    public Path flower1() {
        return Paths.curve(shoot1, flower1Control1, flower1).constant(flower1).with(
            c.maxVelocityConstraint.at(30.0)
        );
    }

    public Path parkAfterFlower() {
        return Paths.curve(parkAfterFlowerStart, parkAfterFlowerControl1, parkAfterFlower).linear(parkAfterFlowerStart, parkAfterFlower);
    }

    public Path shoot2() {
        return Paths.curve(shoot2Start, shoot2Control1, shoot2Control2, shoot2).linear(shoot2Start, shoot2);
    }

    public Path flower2() {
        return Paths.curve(shoot2, flower2Control1, flower2).constant(flower2).with(
            c.maxVelocityConstraint.at(30.0)
        );
    }

    public Path shoot3() {
        return Paths.curve(shoot3Start, shoot3Control1, shoot3).linear(shoot3Start, shoot3);
    }

    public Path parkAfterShoot2() {
        return Paths.curve(parkAfterShoot2Start, parkAfterShoot2Control1, parkAfterShoot2).linear(parkAfterShoot2Start, parkAfterShoot2);
    }

    public Path shoot1Left() {
        return Paths.line(startLeft, shoot1Left).linear(startLeft, shoot1Left);
    }

    public Path flower1Left() {
        return Paths.curve(shoot1Left, flower1LeftControl1, flower1Left).constant(flower1Left).with(
            c.maxVelocityConstraint.at(30.0)
        );

    }
    public Path shoot2Left() {
        return Paths.curve(shoot2LeftStart, shoot2LeftControl1, shoot2Left).linear(shoot2LeftStart, shoot2Left);
    }

    public Path parkLeft() {
        return Paths.line(parkLeftStart, parkLeft).linear(parkLeftStart, parkLeft);
    }

    public Path shoot2Under1() {
        return Paths.line(flower1, shoot2Under1).constant(shoot2Under1);
    }

    public Path shoot2Under2() {
        return Paths.curve(shoot2Under2Start, shoot2Under2Control1, shoot2Under2).linear(shoot2Under2Start, shoot2Under2);
    }

    public Path shoot2Under3() {
        return Paths.line(shoot2Under2, shoot2Under3).constant(shoot2Under3);
    }

    public Path shoot2Under4() {
        return Paths.line(shoot2Under3, shoot2Under4).constant(shoot2Under4);
    }

    public Path shoot2Under() {
        return Paths.path(shoot2Under1(), shoot2Under2(), shoot2Under3(), shoot2Under4());
    }
    public Path shoot3Right() {
        return Paths.curve(shoot3RightStart, shoot3RightControl1, shoot3RightControl2, shoot3Right).linear(shoot3RightStart, shoot3Right);
    }

    public Path parkAfterShoot3() {
        return Paths.curve(parkAfterShoot3Start, parkAfterShoot3Control1, parkAfterShoot3).linear(parkAfterShoot3Start, parkAfterShoot3);
    }

    public Path flower2L2() {
        return Paths.curve(shoot2, shoot2Control1, shoot2Control2, flower1).linear(shoot2, flower1);
    }

    public Path parkAfterF2() {
        return Paths.curve(flower1, shoot2Control1, parkAfterShoot3).linear(flower1, parkAfterShoot3);
    }
    public Path shoot2Swap1() {
        return Paths.curve(flower1Left, shoot2Swap1Control1, shoot2Swap1).constant(shoot2Swap1);
    }

    public Path shoot2Shoot() {
        return Paths.line(shoot2ShootStart, shoot2Shoot).linear(shoot2ShootStart, shoot2Shoot);
    }

    public Path parkSwap() {
        return Paths.line(shoot2Shoot, parkSwap).reverseTangent();
    }

    public Path parkLeftSwap() {
        return Paths.line(parkLeftSwapStart, parkLeft).linear(parkLeftSwapStart, parkLeft);
    }
    public Path garden() {
        return Paths.path(
            Paths.line(shoot1, garden1).constant(garden1),
            Paths.line(garden1, garden2).constant(garden2).with(
                c.maxVelocityConstraint.at(40.0)
            )
        );
    }

    public Path shoot2Right() {
        return Paths.line(garden2, shoot2Right).heading(Interpolator.piecewise().until(0.5, Interpolator.constant(shoot2RightSegment1Heading)).until(1, Interpolator.constant(shoot2RightSegment2Heading)));
    }

    public Path flower1Second() {
        return Paths.curve(shoot2Right, flower1SecondControl1, flower1Second).constant(flower1Second);
    }

    public Path gardenSetup() {
        return Paths.path(
            Paths.line(shoot3, garden1Under).constant(garden1Under),
            Paths.line(garden1Under, garden2Under).reverseTangent(),
            Paths.line(garden2Under, garden3Under).constant(garden3Under),
            Paths.line(garden3Under, garden4Under).constant(garden4Under).with(
                c.maxVelocityConstraint.at(20.0)
            )
        );
    }
    public Path parkUnder() {
        return Paths.path(Paths.line(shoot3, parkUnder1).constant(parkUnder1), Paths.line(parkUnder1, parkUnder2).constant(parkUnder2), Paths.curve(parkUnder2, parkUnder3Control1, parkUnder3Control2, parkUnder3).constant(parkUnder3));
    }
}



