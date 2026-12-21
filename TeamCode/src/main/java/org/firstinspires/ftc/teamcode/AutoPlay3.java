package org.firstinspires.ftc.teamcode;

import static com.pedropathing.api.Paths.*;
import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.*;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import android.graphics.Color;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.subsystems.ColorSelection;
import org.firstinspires.ftc.teamcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.subsystems.Launcher;
import org.firstinspires.ftc.teamcode.subsystems.TubeMotor;

@Autonomous(name = "AutoPlay3", group = "Autonomous", preselectTeleOp = "TeleOp - Field Ort")
public class AutoPlay3 extends LinearOpMode {

    private Follower follower;

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose startingPoint = poseFactory.of(58, 9, 90);
    private final Pose launchingPoint = poseFactory.of(58, 22, 90);
    //private final Pose startingSpot3ToShoot = poseFactory.of(57.9542, 24.1461, 90);
    //private final Pose launchingToLoadingZoneStart = poseFactory.of(57.9542, 24.1461, 90);
    private final Pose approachGardenPoint = poseFactory.of(15, 22, 75);
    private final Pose gardenPoint = poseFactory.of(9, 9, 90);
    private final Pose loadingZoneB = poseFactory.of(20, 80, 0);
    private final Pose launchingToLoadingZoneControl1 = poseFactory.of(20.456, 23.0935, 0);
    private Launcher launcher;
    private TubeMotor tubeMotor;
    private Intake intake;
    private ColorSelection colorSelection;

    public Command autoRoutine() {
        return sequential(
                launcher.on(),
                follow(follower, startingSpotToLaunchingPoint()),
                //waitMs(2000),
                launcher.waitForVelociety,
                intake.on(),
                //one ball
                tubeMotor.on(),
                waitMs(2500),

                launcher.off(),
                tubeMotor.off(),
                follow(follower, launchingPointToapproachGardenPoint()),
                follow(follower, approachGardenPointTogardenPoint()).raceWith(waitMs(5000)),
                waitMs(5000),
                intake.off(),
                follow(follower, startingSpotToLoadingZoneB())
        );
    }

    @Override
    public void runOpMode() {
        Scheduler.reset();
        follower = Constants.create(hardwareMap);
        follower.setPose(startingPoint);
        follower.update();
        launcher = new Launcher(hardwareMap);
        tubeMotor = new TubeMotor(hardwareMap);
        intake = new Intake(hardwareMap);
        colorSelection = new ColorSelection(this);

        colorSelection.selectColor();
        colorSelection.displayColor();

        waitForStart();
        schedule(autoRoutine());

        while (opModeIsActive()) {
            follower.update();
            Scheduler.execute();

            //telemetry.addData("End X", follower.currentPath().endPose().x());
            telemetry.addData("x", follower.pose().x());

            //telemetry.addData("End Y", follower.currentPath().endPose().y());
            telemetry.addData("y", follower.pose().y());
            telemetry.addData("heading", follower.pose().heading());
            telemetry.addData("Launcher velocity", launcher.getVelocity());

            if (follower.currentPath() != null) {
                telemetry.addData("Current path distance remaining", follower.distanceToEndpoint());
                telemetry.addData("Path number", follower.pathIndex());
            }

            telemetry.update();
        }
    }

    public Path startingSpotToLaunchingPoint() {
        return Paths.line(startingPoint, launchingPoint).linear(startingPoint, launchingPoint)
                .with(Constants.foresightConfig.maxPathSpeed.at(0.3));
    }

    public Path startingSpotToLoadingZoneB() {
        return Paths.curve(gardenPoint, launchingToLoadingZoneControl1, loadingZoneB).linear(gardenPoint, loadingZoneB);
    }

    public Path launchingPointToapproachGardenPoint() {
        return Paths.line(launchingPoint, approachGardenPoint).linear(launchingPoint, approachGardenPoint);
    }

    public Path approachGardenPointTogardenPoint() {
        return Paths.line(approachGardenPoint, gardenPoint).linear(approachGardenPoint, gardenPoint)
                .with(Constants.foresightConfig.maxPathSpeed.at(0.3));
    }
}
