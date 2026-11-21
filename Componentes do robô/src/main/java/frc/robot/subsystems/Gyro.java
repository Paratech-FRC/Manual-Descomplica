package frc.robot.subsystems;
import edu.wpi.first.wpilibj.ADXRS450_Gyro;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Gyro extends SubsystemBase {
    private final ADXRS450_Gyro Gyro = new ADXRS450_Gyro();

    public void readGyro() {
        //Vericar o ângulo do giroscópio
        double angle = Gyro.getAngle();
        //Verificar a velocidade angular do giroscópio
        double rate = Gyro.getRate();
    }

    @Override 
    public void periodic() {
        //Colocar os valores no SmartDashboard
        SmartDashboard.putNumber("Ângulo", Gyro.getAngle());
        SmartDashboard.putNumber("Velocidade angular", Gyro.getRate());
    }
 }
