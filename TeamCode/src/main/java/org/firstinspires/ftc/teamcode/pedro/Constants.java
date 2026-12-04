package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.algorithm.Foresight;
import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.controllers.Controller;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Matrix;
import com.pedropathing.math.Pose;
import com.pedropathing.math.Vector2D;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.drivetrains.MecanumConfig;
import com.pedropathing.revhub.localizers.OTOSConfig;
import com.pedropathing.revhub.localizers.OTOSLocalizer;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

public class Constants {

    public static MecanumConfig drivetrainConfig = new MecanumConfig(c -> {
        c.frontLeftName.set("front_left");
        c.frontRightName.set("front_right");
        c.backLeftName.set("back_left");
        c.backRightName.set("back_right");
        c.frontLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.frontRightDirection.set(DcMotorSimple.Direction.FORWARD);
        c.backLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.backRightDirection.set(DcMotorSimple.Direction.FORWARD);
    });
//    public static OTOSConfig localizerConfig = new OTOSConfig(c -> {
//        c.name.set("SparkFunOTOS");
//        //c.linearScalar.set(.922158);
//        //c.angularScalar.set(0.989);
//        c.linearScalar.set(1.0);
//        c.angularScalar.set(1.0);
//        //c.offset.set(new Pose(-4.2, 0.6,Math.toRadians(90)));
//        c.offset.set(new Pose(4.2, -0.6,Math.toRadians(-90)));
//        c.linearUnit.set(DistanceUnit.INCH);
//    });
    public static OTOSConfig localizerConfig = new OTOSConfig(c -> {
        c.name.set("SparkFunOTOS");
        c.linearScalar.set(0.9654602609956501);
        c.angularScalar.set(0.9880548725054085);
        c.offset.set(new Pose(-0.0, -0.0, -1.5707963267948966));
        c.linearUnit.set(DistanceUnit.INCH);
    });
    /*
    public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(0.24009745094258067);
                Controller secondaryTranslationalForward = Controller.proportional(0.08870959260123801);
                Controller primaryTranslationalLateral = Controller.proportional(0.3490706518803146);
                Controller secondaryTranslationalLateral = Controller.proportional(0.12897227853017393);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.013478751840393157));
                c.brake.set(Controller.proportionalFeedforward(0.011456939064334183));

                c.headingFeedback.set(Controller.proportional(4.280515947882444));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.25114964647742155, -0.06107300789997399));

                c.linearBrakeCoefficients.set(Matrix.diag(0.0698685109318734, 0.05140160740273773));
                c.quadraticBrakeCoefficients.set(Matrix.diag(0.0014936133382797414, 0.0017302075533975078));

                c.maxAchievableForwardVelocity.set(73.08142464654887);
                c.maxAchievableStrafeVelocity.set(52.439588199241676);
                c.naturalForwardDeceleration.set(31.82048042656783);
                c.naturalStrafeDeceleration.set(71.23764249273147);
            }
    );

     */

    public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(0.21643388107930342);
                Controller secondaryTranslationalForward = Controller.proportional(0.07996653583898908);
                Controller primaryTranslationalLateral = Controller.proportional(0.2090541048103808);
                Controller secondaryTranslationalLateral = Controller.proportional(0.07723990569887582);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.018326220669577807));
                c.brake.set(Controller.proportionalFeedforward(0.015577287569141136));

                c.headingFeedback.set(Controller.proportional(2.4275543908688917));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.06932485374056542, 0.0024117046414213516));

                c.linearBrakeCoefficients.set(Matrix.diag(0.06566874385454861, 0.06804011988128572));
                c.quadraticBrakeCoefficients.set(Matrix.diag(0.0017619447431695967, 0.0010088082449558014));

                c.maxAchievableForwardVelocity.set(59.09556144430985);
                c.maxAchievableStrafeVelocity.set(46.301969968481856);
                c.naturalForwardDeceleration.set(29.88484541299498);
                c.naturalStrafeDeceleration.set(72.7278701506202);
            }
    );
/*
    public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(0.24720219938859572);
                Controller secondaryTranslationalForward = Controller.proportional(0.09133460730966574);
                Controller primaryTranslationalLateral = Controller.proportional(0.41359897766198517);
                Controller secondaryTranslationalLateral = Controller.proportional(0.15281377067788074);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.013747385771038968));
                c.brake.set(Controller.proportionalFeedforward(0.011685277905383122));

                c.headingFeedback.set(Controller.proportional(3.641578630990228));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.2813803302361929, -0.07307297866683841));

                c.linearBrakeCoefficients.set(Matrix.diag(0.06539266357424336, 0.03436818139077524));
                c.quadraticBrakeCoefficients.set(Matrix.diag(0.0018399593272792304, 0.0020633645678502085));

                c.maxAchievableForwardVelocity.set(73.94834866292499);
                c.maxAchievableStrafeVelocity.set(56.78140608386756);
                c.naturalForwardDeceleration.set(29.70205447614791);
                c.naturalStrafeDeceleration.set(69.5223913218207);
            }
    );

 */
    public static Follower create(HardwareMap h) {

        return new Follower(
                new OTOSLocalizer(h, Constants.localizerConfig),
                new Mecanum(h, Constants.drivetrainConfig),
                new Foresight(Constants.foresightConfig)
        );
    }
}