// Essa é a classe Robot.
// Aqui controlamos os principais períodos de funcionamento do robô,
// como Autônomo, Teleoperado e Disabled.

package frc.robot;

import edu.wpi.first.wpilibj.TimedRobot;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.CommandScheduler;

public class Robot extends TimedRobot {

  private Command m_autonomousCommand;

  // Cria a instância do RobotContainer.
  private final RobotContainer m_robotContainer;

  // Inicializa o robô e seus subsistemas.
  public Robot() {
    m_robotContainer = new RobotContainer();
  }

  // Executa periodicamente durante todos os modos do robô.
  @Override
  public void robotPeriodic() {
    CommandScheduler.getInstance().run();
  }

  // Executado quando o robô entra no modo autônomo.
  @Override
  public void autonomousInit() {
    m_autonomousCommand = m_robotContainer.getAutonomousCommand();

    if (m_autonomousCommand != null) {
      m_autonomousCommand.schedule();
    }
  }

  // Executado quando o robô entra no modo teleoperado.
  @Override
  public void teleopInit() {
    if (m_autonomousCommand != null) {
      m_autonomousCommand.cancel();
    }
  }

  // Executado quando o robô entra no modo Disabled.
  @Override
  public void disabledInit() {
  }

  // Executado quando o robô entra no modo de teste.
  @Override
  public void testInit() {
    CommandScheduler.getInstance().cancelAll();
  }
}