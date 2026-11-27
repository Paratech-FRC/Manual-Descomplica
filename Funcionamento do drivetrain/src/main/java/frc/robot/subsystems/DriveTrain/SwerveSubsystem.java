package frc.robot.subsystems.DriveTrain;

import java.io.File;
import java.io.IOException;
import java.nio.file.FileSystem;
import java.util.function.DoubleSupplier;

import edu.wpi.first.math.geometry.Translation2d;
import edu.wpi.first.math.util.Units;
import edu.wpi.first.wpilibj.Filesystem;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import swervelib.SwerveDrive;
import swervelib.parser.SwerveParser;
import swervelib.telemetry.SwerveDriveTelemetry;
import swervelib.telemetry.SwerveDriveTelemetry.TelemetryVerbosity;
import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.kinematics.SwerveModuleState;
import edu.wpi.first.networktables.NetworkTableInstance;
import edu.wpi.first.networktables.StructArrayPublisher;
import edu.wpi.first.networktables.NetworkTableInstance;
import edu.wpi.first.networktables.StructPublisher;
public class SwerveSubsystem extends SubsystemBase{
      private final NetworkTableInstance inst = NetworkTableInstance.getDefault();
      private final SwerveDrive swerveDrive;
      private final StructPublisher<Pose2d> posePublisher = inst.getStructTopic("RobotPose", Pose2d.struct).publish();
      private final StructArrayPublisher<SwerveModuleState> swerveStatePub = inst.getStructArrayTopic("ModuleStates", SwerveModuleState.struct).publish(); 

      private static final double MAX_SPEED = Units.feetToMeters(12.5); 
      public SwerveSubsystem() {
        try {
            File dir = new File(Filesystem.getDeployDirectory(), "swerve");
            swerveDrive = new SwerveParser(dir).createSwerveDrive(MAX_SPEED);
        } catch (IOException e){
            throw new RuntimeException("Error to find the swerve", e);

        
        }
      


      }

      @Override 
      public void periodic() {
        posePublisher.set(swerveDrive.getPose());
        swerveStatePub.set(swerveDrive.getStates());
      }

      private void drive(Translation2d translation, double rotation, boolean fieldOriented) {
        swerveDrive.drive(translation, rotation, fieldOriented, false);

      }
      // Commands para o joystick
      public Command driveCommand(DoubleSupplier xAxis, DoubleSupplier yAxis, DoubleSupplier rotationAxis) {
        return run(() -> drive(new Translation2d(xAxis.getAsDouble() * MAX_SPEED, yAxis.getAsDouble() * MAX_SPEED),rotationAxis.getAsDouble() * swerveDrive.getMaximumChassisAngularVelocity() , true));

      } 

}
