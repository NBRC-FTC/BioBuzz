package org.firstinspires.ftc.teamcode.subsystems;

import static com.pedropathing.ivy.commands.Commands.instant;
import static com.pedropathing.ivy.commands.Commands.waitMs;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.DigitalChannel;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Led {
   // private final DcMotorEx motor;
    private final DigitalChannel led1redCh;
    private final DigitalChannel led2redCh;
    private final DigitalChannel led1greenCh;
    private final DigitalChannel led2greenCh;
    public Led(HardwareMap hardwareMap){

        led1redCh = hardwareMap.get(DigitalChannel.class,"LED1red");
        led1greenCh = hardwareMap.get(DigitalChannel.class,"LED1green");
        led1redCh.setMode(DigitalChannel.Mode.OUTPUT);
        led1greenCh.setMode(DigitalChannel.Mode.OUTPUT);

        led2redCh = hardwareMap.get(DigitalChannel.class,"LED2red");
        led2greenCh = hardwareMap.get(DigitalChannel.class,"LED2green");
        led2redCh.setMode(DigitalChannel.Mode.OUTPUT);
        led2greenCh.setMode(DigitalChannel.Mode.OUTPUT);

        //motor = hardwareMap.get(DcMotorEx.class, "tube_motor");
    }
    public void showRed(){
        led1redCh.setState(false);
        led1greenCh.setState(true);
        led2redCh.setState(false);
        led2greenCh.setState(true);
    }
    public void showGreen(){
        led1redCh.setState(true);
        led1greenCh.setState(false);
        led2redCh.setState(true);
        led2greenCh.setState(false);
    }
    public void showAmber(){
        led1redCh.setState(true);
        led1greenCh.setState(true);
        led2redCh.setState(true);
        led2greenCh.setState(true);
    }
    public void showOff(){
        led1redCh.setState(false);
        led1greenCh.setState(false);
        led2redCh.setState(false);
        led2greenCh.setState(false);
    }
}

