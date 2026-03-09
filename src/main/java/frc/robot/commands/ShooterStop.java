package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Shooter;

public class ShooterStop extends Command {
    private Shooter shooter;
    
    public ShooterStop() {
        shooter = Shooter.getInstance();


        addRequirements(shooter);
    }

    @Override
    public void execute() {
        shooter.setRPM(0);
    }
}