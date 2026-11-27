package frc.robot.subsystems.InteractonsSubsystems;


import java.lang.annotation.Target;

import com.revrobotics.RelativeEncoder;
import com.revrobotics.jni.RevJNIWrapper;
import com.revrobotics.spark.ClosedLoopSlot;
import com.revrobotics.spark.FeedbackSensor;
import com.revrobotics.spark.SparkBase.ControlType;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkMaxConfig;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.InstantCommand;
import edu.wpi.first.wpilibj2.command.StartEndCommand;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj2.command.WaitCommand;
import frc.robot.Constants;
public class ShooterSubsystem extends SubsystemBase {
    Constants.IDs id = new Constants.IDs();

    private final SparkMax shootermotor = new SparkMax(Constants.IDs.shooter, MotorType.kBrushless);
    private final SparkMax levator = new SparkMax(Constants.IDs.levator, MotorType.kBrushless);
    private final RelativeEncoder encoder = shootermotor.getEncoder();
    private final SparkClosedLoopController shooterpid = shootermotor.getClosedLoopController();

    private final double TOLERANCE_RPM = 100;
    private final double MIN_RPM = 5000;
    private final double MAX_RPM = 5500;

    private double shooterTargetRPM = 0;

    public ShooterSubsystem() {
        SparkMaxConfig config = new SparkMaxConfig();
        config.closedLoop.pid(0.002,0,0).velocityFF(1.0/5676.0);
        shootermotor.configure(config,com.revrobotics.ResetMode.kResetSafeParameters,com.revrobotics.PersistMode.kPersistParameters);

    }
    private void setShooterRPM(double rpm) {
        shooterTargetRPM = MathUtil.clamp(rpm,0.0,MAX_RPM);
        shooterpid.setReference(shooterTargetRPM, ControlType.kVelocity, ClosedLoopSlot.kSlot0);

    }
    private void stop() {
        shooterTargetRPM = 0;
        shootermotor.stopMotor();
    }
    public boolean atSpeed() {
        return shooterTargetRPM > 0 && Math.abs(encoder.getVelocity() - shooterTargetRPM) <TOLERANCE_RPM;
    }
    public Command shoot() {
        return Commands.sequence(
            new InstantCommand(() -> {

                shooterpid.setReference(shooterTargetRPM, SparkMax.ControlType.kVelocity);
            }, this),
            new WaitCommand(1),
            new StartEndCommand(
                () -> levator.set(1),
                () -> {
                    shootermotor.stopMotor();
                    levator.stopMotor();
                },
                this
            )
        );
    }
    public Command stopshoot() {
        return new InstantCommand(
            () -> {
                shootermotor.stopMotor();
                levator.stopMotor();
            },
            this
        );
    }

}

