package frc.robot.commands;

import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.geometry.Translation2d;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.subsystems.SwerveDrive;

import java.util.function.DoubleSupplier;
import java.util.function.Supplier;

import edu.wpi.first.hal.ConstantsJNI;
import edu.wpi.first.math.MathUtil;
import frc.robot.Constants;

public class SwerveDriveDrive extends Command {
    private SwerveDrive swerve;

    private final Supplier<Translation2d> speed;
    private final DoubleSupplier rotation;

    // private Translation2d speeds;
    // private double rot;
    private CommandXboxController controller;

    public SwerveDriveDrive(CommandXboxController controller) {
        this.controller = controller;
        swerve = SwerveDrive.getInstance();

        // double x = MathUtil.applyDeadband(controller.getLeftX(), 0.05);
        // double y = MathUtil.applyDeadband(controller.getLeftY(), 0.05);

        speed = () -> {
            double x = MathUtil.applyDeadband(controller.getLeftX(), 0.05);
            double y = -MathUtil.applyDeadband(controller.getLeftY(), 0.05);

            x *= Constants.Swerve.MAX_SPEED;
            y *= Constants.Swerve.MAX_SPEED;

            return new Translation2d(x, y);
        };

        rotation = () -> {
            double rot = MathUtil.applyDeadband(controller.getRightX(), 0.05);
            return rot * Constants.Swerve.MAX_ROTATION;
        };

        // speeds = new Translation2d(x*Constants.Swerve.MAX_SPEED, y*Constants.Swerve.MAX_SPEED);

        // rot = MathUtil.applyDeadband(controller.getRightX(), 0.05);

        addRequirements(swerve);
    }

    @Override
    public void execute() {
        swerve.drive(speed.get(), Rotation2d.fromRotations(rotation.getAsDouble()));
        SmartDashboard.putNumber("Swerve/x speeds", speed.get().getX());
        SmartDashboard.putNumber("Swerve/y speeds", speed.get().getY());
    }


}
