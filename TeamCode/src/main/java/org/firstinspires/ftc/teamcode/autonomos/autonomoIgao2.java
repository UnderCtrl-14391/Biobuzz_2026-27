package org.firstinspires.ftc.teamcode.autonomos;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

@Autonomous
public class autonomoIgao2 extends AutonomoIgao{


    public void autonomous ( int Dfrente, int Efrente, int trasD, int trasE, double Dpower,
                             double Epower, double intake, double shooter1, double shooter2, int sleep) {
        super.autonomous(Dfrente, Efrente, trasD, trasE, Dpower, Epower, intake, shooter1, shooter2, sleep);
    }
    @Override
    public void runOpMode() {
        HardwareMap(hardwareMap);
        waitForStart();

        if (opModeIsActive()) {


            autonomous(22000, 22000, 22000, 22000, 0.5, 0.5, 0.7, 0, 0, 4324000);
        }
    }
}
