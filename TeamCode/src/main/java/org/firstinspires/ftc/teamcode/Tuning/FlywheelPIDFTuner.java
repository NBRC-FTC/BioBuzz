package org.firstinspires.ftc.teamcode.Tuning;

import static java.lang.Thread.sleep;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.qualcomm.robotcore.util.ElapsedTime;

@TeleOp(name = "Flywheel PIDF Tuner", group = "Tuning")
public class FlywheelPIDFTuner extends OpMode {
    public DcMotorEx flywheelMotor;
    public double highVelocity = 1020;
    public double lowVelocity = 800;

    double curTargetVelocity = highVelocity;

    double F = 0;
    double P = 0;
    double[] stepSizes = {10.0, 1.0, 0.1, 0.001, 0.0001};
    private double loopTime = 0.0;

    private ElapsedTime runtime = new ElapsedTime();
    private boolean motorsRunning = false;
    private double maxError = 0;
    private double avgError = 0;
    private int sampleCount = 0;
    private double errorSum = 0;

    int stepIndex=1;

    @Override
    public void init() {
        flywheelMotor = hardwareMap.get(DcMotorEx.class, "launcher_motor");
        flywheelMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        flywheelMotor.setDirection(DcMotorSimple.Direction.REVERSE);

        PIDFCoefficients pidfCoefficients = new PIDFCoefficients(P,0,0,F);
        flywheelMotor.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);
        telemetry.addLine("Init complete");
    }

    @Override
    public void loop() {
//get all our gamepad comands
        //set target velociety
        //update telemetry

        if (gamepad1.xWasPressed()) {
            motorsRunning = !motorsRunning;
            if (motorsRunning) {
                runtime.reset();
                resetMetrics();
            } else {
                flywheelMotor.setVelocity(0);
            }
        }

        if(gamepad1.yWasPressed()) {
            if (curTargetVelocity == highVelocity) {
                curTargetVelocity = lowVelocity;
            } else {
                curTargetVelocity = highVelocity;
            }
            resetMetrics();
        }

        if (gamepad1.bWasPressed()) {
            stepIndex = (stepIndex + 1) % stepSizes.length;
        }

        if (gamepad1.dpadLeftWasPressed()) {
            F -= stepSizes[stepIndex];
        }
        if (gamepad1.dpadRightWasPressed()) {
            F += stepSizes[stepIndex];
        }
        if (gamepad1.dpadUpWasPressed()) {
            P += stepSizes[stepIndex];
        }
        if (gamepad1.dpadDownWasPressed()) {
            P -= stepSizes[stepIndex];
        }
        //set new PIDF coeffiecents
        PIDFCoefficients pidfCoefficients = new PIDFCoefficients(P,0,0,F);
        flywheelMotor.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);

   //set velocity
        flywheelMotor.setVelocity(curTargetVelocity);

        double curVelocity = flywheelMotor.getVelocity();
        double error = Math.abs(curTargetVelocity - curVelocity);
        double errorPercent = (error / curTargetVelocity) * 100.0;

        if (motorsRunning) {
            errorSum += error;
            sampleCount++;
            avgError = errorSum / sampleCount;
            maxError = Math.max(maxError, error);
        }

        telemetry.addData( "Target Velocity", curTargetVelocity);
        telemetry.addData( "Current Velocity", "%.2f", curVelocity);
        telemetry.addData( "Error", "%.2f", error);
        telemetry.addData("Error Percent", errorPercent);
        telemetry.addLine( "-----------------------------");
        telemetry.addData( "Tuning P", "%.4f (D-Pad U/D)", P);
        telemetry.addData( "Tuning F", "%.4f (D-Pad L/R)", F);
        telemetry.addData( "Step Size", "%.4f (B Button)", stepSizes [stepIndex]);
        telemetry.addData( "Step Size", "%.4f (B Button)", stepSizes [stepIndex]);
        telemetry.addLine("X: Start/Stop Motors");
        telemetry.addData("Max Error", maxError);
        telemetry.addData("Avg Error", avgError);
        telemetry.addData("Motors Running", motorsRunning);
        telemetry.addData("Runtime", runtime.seconds());
        telemetry.addData("Loop Hz", getHz());

        String stability = errorPercent < 1 ? "EXCELLENT" :
                errorPercent < 2 ? "GOOD" :
                        errorPercent < 5 ? "ACCEPTABLE" : "POOR";
        telemetry.addData("Stability", stability);
    }
    private void resetMetrics() {
        maxError = 0;
        avgError = 0;
        sampleCount = 0;
        errorSum = 0;
    }
    public double getHz() {
        double loop = System.nanoTime();
        double hz = 1000000000 / (loop - loopTime);
        loopTime = loop;
        return hz;
    }
}
