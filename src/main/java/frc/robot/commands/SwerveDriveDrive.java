package frc.robot.commands;

import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.geometry.Translation2d;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.subsystems.SwerveDrive;
import edu.wpi.first.math.MathUtil;

public class SwerveDriveDrive extends Command {
    private SwerveDrive swerve;

    private Translation2d speeds;
    private double rot;

    public SwerveDriveDrive(CommandXboxController controller) {
        swerve = SwerveDrive.getInstance();

        double x = MathUtil.applyDeadband(controller.getLeftX(), 0.05);
        double y = MathUtil.applyDeadband(controller.getLeftY(), 0.05);

        speeds = new Translation2d(x, y);

        rot = MathUtil.applyDeadband(controller.getRightX(), 0.05);

        addRequirements(swerve);
    }

    @Override
    public void execute() {
        swerve.drive(speeds, Rotation2d.fromRotations(rot));
    }


}
