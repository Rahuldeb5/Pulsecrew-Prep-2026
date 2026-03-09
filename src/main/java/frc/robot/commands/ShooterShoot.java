package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Constants;
import frc.robot.subsystems.Shooter;

public class ShooterShoot extends Command {
    private Shooter shooter;

    public ShooterShoot() {
        shooter = Shooter.getInstance();

        addRequirements(shooter);
    }

    @Override
    public void execute() {
        shooter.setRPM(Constants.Shooter.RPM);
    }
}