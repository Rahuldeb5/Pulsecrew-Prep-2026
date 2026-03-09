package frc.robot.subsystems;


import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.geometry.Translation2d;
import edu.wpi.first.math.kinematics.ChassisSpeeds;
import edu.wpi.first.math.kinematics.SwerveDriveKinematics;
import edu.wpi.first.math.kinematics.SwerveModuleState;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;
import frc.robot.Constants.Swerve;

public class SwerveDrive extends SubsystemBase {
    public static SwerveDrive instance;

    public static SwerveDrive getInstance() {
        return instance;
    }

    static {
        instance = new SwerveDrive(
            new SwerveModule(Constants.Swerve.Drive.FRONT_LEFT, Constants.Swerve.Turn.FRONT_LEFT, Rotation2d.fromRotations(Constants.Swerve.FL_OFFSET)), // FL
            new SwerveModule(Constants.Swerve.Drive.FRONT_RIGHT, Constants.Swerve.Drive.FRONT_RIGHT, Rotation2d.fromRotations(Constants.Swerve.FR_OFFSET)), // FR
            new SwerveModule(Constants.Swerve.Drive.BACK_LEFT, Constants.Swerve.Turn.BACK_LEFT, Rotation2d.fromRotations(Constants.Swerve.BL_OFFSET)), // BL
            new SwerveModule(Constants.Swerve.Drive.BACK_RIGHT, Constants.Swerve.Turn.BACK_RIGHT, Rotation2d.fromRotations(Constants.Swerve.BR_OFFSET)) // BR
        );
    }
    
    private SwerveModule[] modules;

    private SwerveDriveKinematics kinematics;

    public SwerveDrive(SwerveModule... modules) {
        this.modules = modules;

        kinematics = new SwerveDriveKinematics(
            new Translation2d[] {
                new Translation2d(-Swerve.WIDTH / 2, Swerve.LENGTH / 2),
                new Translation2d(Swerve.WIDTH / 2, Swerve.LENGTH / 2),
                new Translation2d(-Swerve.WIDTH / 2, -Swerve.LENGTH / 2),
                new Translation2d(Swerve.WIDTH / 2, -Swerve.LENGTH / 2)
            }
        );
    }

    public void drive(Translation2d velocity, Rotation2d rot) {
        ChassisSpeeds speeds = new ChassisSpeeds(velocity.getX(), velocity.getY(), rot.getRotations());

        SwerveModuleState[] states = kinematics.toSwerveModuleStates(speeds);

        SwerveDriveKinematics.desaturateWheelSpeeds(states, Swerve.MAX_SPEED);

        setDesiredState(states);
    }

    public void setDesiredState(SwerveModuleState[] states) {
        modules[0].setDesiredState(states[0]);
        modules[1].setDesiredState(states[1]);
        modules[2].setDesiredState(states[2]);
        modules[3].setDesiredState(states[3]);
    }

    @Override
    public void periodic() {
        // ...
    }
}
