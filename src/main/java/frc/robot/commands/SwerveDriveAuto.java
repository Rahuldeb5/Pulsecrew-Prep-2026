package frc.robot.commands;

import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.geometry.Translation2d;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.SwerveDrive;

public class SwerveDriveAuto extends Command {
    private SwerveDrive swerve;

    public SwerveDriveAuto() {
        swerve = SwerveDrive.getInstance();

        addRequirements(swerve);
    }

    @Override
    public void execute() {
        swerve.drive(new Translation2d(0, 0), Rotation2d.fromRotations(0));
    }


}
