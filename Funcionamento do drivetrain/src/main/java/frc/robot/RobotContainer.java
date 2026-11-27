// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import frc.robot.Constants.OperatorConstants;
import frc.robot.commands.Autos;
import frc.robot.commands.ExampleCommand;
import frc.robot.subsystems.ExampleSubsystem;
import frc.robot.subsystems.DriveTrain.SwerveSubsystem;
import frc.robot.subsystems.InteractonsSubsystems.ShooterSubsystem;
import edu.wpi.first.math.MathUtil;
import edu.wpi.first.wpilibj.Joystick;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.button.Trigger;


public class RobotContainer {

  private final SwerveSubsystem swervedrive = new SwerveSubsystem();
  private final ShooterSubsystem shooter = new ShooterSubsystem();
  private final double deadBand = Constants.Controle.deadBand;

  private final Joystick player =
      new Joystick(Constants.Controle.Player);


  public RobotContainer() {
    configureBindings();
  }


  private void configureBindings() {
    swervedrive.setDefaultCommand(swervedrive.driveCommand(
      () -> MathUtil.applyDeadband(player.getY(), deadBand),
      () -> MathUtil.applyDeadband(player.getX(), deadBand),
      () -> MathUtil.applyDeadband(-player.getRawAxis(2), deadBand) 
      ));
    new Trigger(() -> player.getRawButton(1))
    .whileTrue(shooter.shoot())
    .onFalse(shooter.stopshoot());

  }
  public Command getAutonomousCommand() {
    return null;

  }
}
