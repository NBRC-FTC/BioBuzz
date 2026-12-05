package org.firstinspires.ftc.teamcode;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.subsystems.Launcher;
import org.firstinspires.ftc.teamcode.subsystems.TubeMotor;

@Autonomous(name = "AutoPlay5", group = "Autonomous", preselectTeleOp = "TeleOp - Field Ort")
public class AutoPlay5 extends LinearOpMode {

    private Follower follower;
    private final PoseFactory poseFactory = PoseFactory.degrees();
    private final Pose startingPoint5 = poseFactory.of(58, 135, 270);
    private final Pose startingMidPoint5 = poseFactory.of(58, 120, 270);
    private final Pose loadingZoneA = poseFactory.of(20, 130, 0);
    private final Pose launchingToLoadingZoneControl1 = poseFactory.of(20.456, 23.0935, 0);
    private Launcher launcher;
    private TubeMotor tubeMotor;
    private Intake intake;
    // Autonomous routine
    public Command autoRoutine() {
        return sequential(
//                waitMs(18000),

                launcher.on(),
                waitMs(10500),
                follow(follower, startingSpot5ToLoadingZoneMidPoint5()),
                waitMs(6500),
                intake.on(),
                tubeMotor.on(),
                waitMs(250),
                tubeMotor.off(),
                waitMs(1000),
                tubeMotor.on(),
                waitMs(250),
                tubeMotor.off(),
                waitMs(1000),
                tubeMotor.on(),
                waitMs(250),
                tubeMotor.off(),
                waitMs(1000),
                tubeMotor.on(),
                waitMs(1000),
                tubeMotor.off(),
                waitMs(1000),
                intake.off(),
                launcher.off(),
                follow(follower, startingMidPointSpot5ToLoadingZoneA())
        );
    }

    @Override
    public void runOpMode() {
        Scheduler.reset();
        follower = Constants.create(hardwareMap);
        follower.setPose(startingPoint5);
        follower.update();
        launcher = new Launcher(hardwareMap);
        tubeMotor = new TubeMotor(hardwareMap);
        intake = new Intake(hardwareMap);
        waitForStart();
        schedule(autoRoutine());

        while (opModeIsActive()) {
            follower.update();
            Scheduler.execute();

            telemetry.addData("x", follower.pose().x());
            telemetry.addData("y", follower.pose().y());
            telemetry.addData("heading", follower.pose().heading());

            if (follower.currentPath() != null) {
                telemetry.addData("Current path distance remaining", follower.distanceToEndpoint());
                telemetry.addData("Path number", follower.pathIndex());
            }
            telemetry.update();
        }
    }

    public Path startingSpot5ToLoadingZoneMidPoint5() {
        return Paths.line(startingPoint5, startingMidPoint5).linear(startingPoint5, startingMidPoint5)
                .with(Constants.foresightConfig.maxPathSpeed.at(0.3) );
        //return Paths.curve(startingPoint, launchingToLoadingZoneControl1, loadingZoneB).linear(startingPoint, loadingZoneB);
    }
     public Path startingMidPointSpot5ToLoadingZoneA() {
        return Paths.line(startingMidPoint5, loadingZoneA).linear(startingPoint5, loadingZoneA);
        //return Paths.curve(startingPoint, launchingToLoadingZoneControl1, loadingZoneB).linear(startingPoint, loadingZoneB);
    }
}

