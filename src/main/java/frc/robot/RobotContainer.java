// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import frc.robot.Constants.OperatorConstants;
import frc.robot.commands.Autos;
import frc.robot.commands.ExampleCommand;
import frc.robot.subsystems.ExampleSubsystem;
import swervelib.encoders.CANCoderSwerve;
import edu.wpi.first.math.geometry.Translation2d;
import edu.wpi.first.math.kinematics.ChassisSpeeds;
import edu.wpi.first.wpilibj.ADXRS450_Gyro;
import edu.wpi.first.wpilibj.Joystick;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;

import edu.wpi.first.wpilibj2.command.button.Trigger;


public class RobotContainer extends SubsystemBase{

  private final ExampleSubsystem m_exampleSubsystem = new ExampleSubsystem();

  //Instanciação do objeto do seu controle
  //(coloque a classe correspondente ao seu tipo de controle)
  private final Joystick controlJoystick = new Joystick(0);

  //valores dos eixos X e Y do controle
  double velocidadeX = controlJoystick.getX();
  double velocidadeY = controlJoystick.getY();

  //valor do eixo de rotação (colocar o número do eixo)
  double rotaçao = controlJoystick.getRawAxis(0);

  //o fieldCentric significa que a orientação do robô é em base do centro da arena
  //o robotCentric segnifica que a orientação do robô é em base do centro do robô
  boolean fieldCentric, robotCentric;
  //Definição de um giroscópio exemplo
  private final ADXRS450_Gyro gyro = new ADXRS450_Gyro();
  //transformação de coordenadas pelo Chassi Speeds
  ChassisSpeeds velocidade = ChassisSpeeds.fromFieldRelativeSpeeds(velocidadeX, velocidadeY, rotaçao, gyro.getRotation2d());

  

  public RobotContainer() {

    configureBindings();

  }
  public boolean isFieldCentric() {
      return fieldCentric;
  }

  

  private void configureBindings() {
        if (isFieldCentric()) {
    //transformação de coordenadas pelo Chassi Speeds
    ChassisSpeeds velocidade =
       ChassisSpeeds.fromFieldRelativeSpeeds(controlJoystick.getX(),
        controlJoystick.getY(),
        controlJoystick.getAxisCount(), gyro.getRotation2d());
      
    } else {
      //Aqui não precisamos definir que é fieldCentric,
      //o chassispeeds já usa o robotCentric
      ChassisSpeeds velocidade =
        new ChassisSpeeds(controlJoystick.getX(),
         controlJoystick.getY(),
         controlJoystick.getRawAxis(0));
    }

    new Trigger(m_exampleSubsystem::exampleCondition)
        .onTrue(new ExampleCommand(m_exampleSubsystem));


  }


  public Command getAutonomousCommand() {

    return Autos.exampleAuto(m_exampleSubsystem);
  }
}
