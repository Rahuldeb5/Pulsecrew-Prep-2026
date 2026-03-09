package frc.robot.subsystems;


import com.ctre.phoenix6.controls.Follower;
import com.ctre.phoenix6.controls.VelocityDutyCycle;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.MotorAlignmentValue;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Configs;
import frc.robot.Constants;

public class Shooter extends SubsystemBase {

    private static Shooter instance;

    public static Shooter getInstance() {
        return instance;
    }

    static {
        instance = new Shooter();
    }
    
    private TalonFX leaderMotor;
    private TalonFX followerMotor;
    // private double targetRPM;

    public Shooter() {
        leaderMotor = new TalonFX(Constants.Ports.shooterLeaderPort, "*");
        followerMotor = new TalonFX(Constants.Ports.shooterFollowerPort, "*");

        leaderMotor.getConfigurator().apply(Configs.PhoenixShooter.shooterConfig);
        followerMotor.getConfigurator().apply(Configs.PhoenixShooter.shooterConfig);
        followerMotor.setControl(new Follower(Constants.Ports.shooterLeaderPort, MotorAlignmentValue.Aligned));
    }

    public void setRPM(double targetRPM) {
        leaderMotor.setControl(new VelocityDutyCycle(targetRPM).withEnableFOC(true));
    }

    @Override
    public void periodic() {
        // leaderMotor.setControl(new VelocityDutyCycle(targetRPM).withEnableFOC(true));
    }
}
