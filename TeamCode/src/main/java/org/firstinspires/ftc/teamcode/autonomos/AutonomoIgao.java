package org.firstinspires.ftc.teamcode.autonomos;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.util.ElapsedTime;

@Autonomous (group = "Autonomous", name = "AutonomoIgao")
public class AutonomoIgao extends LinearOpMode {

    private final ElapsedTime runtime = new ElapsedTime();

    public DcMotor FrenteD, FrenteE, TrasE, TrasD, Intake;

    public DcMotorEx Shooter1,Shooter2;

    public CRServo servo1, servo2;

    //setar o hardwareMap dos motores
    public void HardwareMap(com.qualcomm.robotcore.hardware.HardwareMap hardwareMap) {
        FrenteD = hardwareMap.get(DcMotor.class, "direita");
        FrenteE = hardwareMap.get(DcMotor.class, "esquerda");
        TrasD = hardwareMap.get(DcMotor.class, "trasD");
        TrasE = hardwareMap.get(DcMotor.class, "trasE");
        Shooter1 = hardwareMap.get(DcMotorEx.class, "shooter1");
        Shooter2 = hardwareMap.get(DcMotorEx.class, "shooter2");
        Intake = hardwareMap.get(DcMotor.class, "intake");


        ///set run using encoder dos motores
        FrenteD.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        FrenteE.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        TrasE.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        TrasD.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        ///set brake nos motores
        FrenteD.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        FrenteE.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        TrasD.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        TrasE.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        Intake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        ///set runToPosition nos motores
        FrenteD.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        FrenteE.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        TrasE.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        TrasD.setMode(DcMotor.RunMode.RUN_TO_POSITION);

        ///set stopAndResetEncoder
        FrenteE.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        FrenteD.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        TrasE.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        TrasD.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        ///set direção motores
        FrenteE.setDirection(DcMotorSimple.Direction.FORWARD);
        FrenteD.setDirection(DcMotorSimple.Direction.FORWARD);
        TrasD.setDirection(DcMotorSimple.Direction.FORWARD);
        TrasE.setDirection(DcMotorSimple.Direction.FORWARD);
        Intake.setDirection(DcMotorSimple.Direction.FORWARD);

    }


    ///config pro autonomo
    public void autonomous(int Dfrente, int Efrente, int trasD, int trasE,double Dpower, double Epower, double intake, double shooter1, double shooter2, int sleep) {


        //set power
        Intake.setPower(intake);
        FrenteE.setPower(Epower);
        TrasE.setPower(Epower);
        FrenteD.setPower(Dpower);
        TrasD.setPower(Dpower);

        ///set motores com nome do autonomo
        FrenteD.setTargetPosition(Dfrente);
        FrenteE.setTargetPosition(Efrente);
        TrasD.setTargetPosition(trasD);
        TrasE.setTargetPosition(trasE);
    }


    ///set stopMotors
    public void stopMotors() {
        FrenteD.setPower(0);
        FrenteE.setPower(0);
        TrasD.setPower(0);
        TrasE.setPower(0);
    }

    public void stopResetMotors() {
        FrenteD.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        FrenteE.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        TrasD.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        TrasE.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
    }


    ///calculo shooter PID
    public void Shooter(double shooter1,double shooter2) {

        Shooter1.setVelocity(shooter1);
        Shooter2.setVelocity(shooter2);

    }

    public void stopShooter() {

        Shooter1.setVelocity(0);
        Shooter2.setVelocity(0);

    }

    public boolean ShooterReady(double shooter1, double shooter2) {

        return Math.abs(Shooter1.getVelocity() - shooter1) < 50 &&
                Math.abs(Shooter2.getVelocity() - shooter2) < 50;

    }

    public void ShooterRPM(double rpm) {

        double ticksPorVolta = 28; // Exemplo!
        double shooter1 = (rpm * ticksPorVolta) / 60.0;
        double shooter2 = (rpm * ticksPorVolta) / 60.0;

        Shooter1.setVelocity(shooter1);
        Shooter2.setVelocity(shooter2);

    }


    ///WaitForStart
    public void runOpMode() {
        HardwareMap(hardwareMap);
        waitForStart();
    }

}
