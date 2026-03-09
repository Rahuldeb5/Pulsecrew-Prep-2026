package frc.robot;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.signals.NeutralModeValue;
import com.revrobotics.spark.config.SparkMaxConfig;

import frc.robot.Constants.Shooter;

import frc.robot.Constants.Swerve.Drive;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;

public final class Configs {
    public static final class PhoenixShooter {
        public static final TalonFXConfiguration shooterConfig = new TalonFXConfiguration();

        static {
            shooterConfig.MotorOutput.NeutralMode = NeutralModeValue.Brake;
            shooterConfig.Slot0.withKP(Shooter.kP).withKI(Shooter.kI).withKD(Shooter.kD);
                // .withKS(Shooter.kS).withKV(Shooter.kV).withKA(Shooter.kA);
            shooterConfig.Feedback.SensorToMechanismRatio = Drive.GEAR_RATIO;
            shooterConfig.TorqueCurrent.PeakForwardTorqueCurrent = Drive.driveCurrentLimit;
            shooterConfig.TorqueCurrent.PeakReverseTorqueCurrent = -Drive.driveCurrentLimit;
            shooterConfig.CurrentLimits.StatorCurrentLimit = Drive.driveCurrentLimit;
            shooterConfig.CurrentLimits.StatorCurrentLimitEnable = true;
            shooterConfig.ClosedLoopRamps.TorqueClosedLoopRampPeriod = 0.02;
        }
    }

    // public static final class MAXSwerveModule {
    //     public static final SparkMaxConfig turnConfig = new SparkMaxConfig();

    //     static {
    //         turnConfig
    //             .idleMode(IdleMode.kBrake)
    //             .smartCurrentLimit(20)
    //             // .smartCurrentLimit(200)
    //             .inverted(true);
    //             // .openLoopRampRate(0.25)
    //     }
    // }

    public static final class PhoenixSwerveModule {
        public static final TalonFXConfiguration driveConfig = new TalonFXConfiguration();

        public static final TalonFXConfiguration turnConfig = new TalonFXConfiguration();
        
        static {
            driveConfig.MotorOutput.NeutralMode = NeutralModeValue.Brake;
            driveConfig.Slot0.withKP(Drive.kP).withKI(Drive.kI).withKD(Drive.kD)
                .withKS(Drive.kS).withKV(Drive.kV).withKA(Drive.kA);
            driveConfig.Feedback.SensorToMechanismRatio = Drive.GEAR_RATIO;
            driveConfig.TorqueCurrent.PeakForwardTorqueCurrent = Drive.driveCurrentLimit;
            driveConfig.TorqueCurrent.PeakReverseTorqueCurrent = -Drive.driveCurrentLimit;
            driveConfig.CurrentLimits.StatorCurrentLimit = Drive.driveCurrentLimit;
            driveConfig.CurrentLimits.StatorCurrentLimitEnable = true;
            driveConfig.ClosedLoopRamps.TorqueClosedLoopRampPeriod = 0.02;


            turnConfig.MotorOutput.NeutralMode = NeutralModeValue.Brake;
            turnConfig.Slot0.withKP(Drive.kP).withKI(Drive.kI).withKD(Drive.kD)
                .withKS(Drive.kS).withKV(Drive.kV).withKA(Drive.kA);
            turnConfig.Feedback.SensorToMechanismRatio = Drive.GEAR_RATIO;
            turnConfig.TorqueCurrent.PeakForwardTorqueCurrent = Drive.driveCurrentLimit;
            turnConfig.TorqueCurrent.PeakReverseTorqueCurrent = -Drive.driveCurrentLimit;
            turnConfig.CurrentLimits.StatorCurrentLimit = Drive.driveCurrentLimit;
            turnConfig.CurrentLimits.StatorCurrentLimitEnable = true;
            turnConfig.ClosedLoopRamps.TorqueClosedLoopRampPeriod = 0.02;
        }
    }
}