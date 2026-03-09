package frc.robot.subsystems;

import com.ctre.phoenix6.controls.VelocityVoltage;
import com.ctre.phoenix6.controls.PositionVoltage;
import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.kinematics.SwerveModulePosition;
import edu.wpi.first.math.kinematics.SwerveModuleState;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Configs;
import frc.robot.Constants.Ports;

public class SwerveModule extends SubsystemBase {
    private TalonFX driveMotor;
    private TalonFX turnMotor;

    private Rotation2d angleOffset;
    
    public SwerveModule(int driveId, int turnId, Rotation2d angleOffset) {
        turnMotor = new TalonFX(turnId, "*");
        driveMotor = new TalonFX(driveId, "*");

        driveMotor.getConfigurator().apply(Configs.PhoenixSwerveModule.driveConfig);
        turnMotor.getConfigurator().apply(Configs.PhoenixSwerveModule.turnConfig);

        this.angleOffset = angleOffset;
    }

    public double getPosition() {
        return driveMotor.getPosition().getValueAsDouble();
    }

    public double getVelocity() {
        return driveMotor.getVelocity().getValueAsDouble();
    };

    public double getAngle() {
        return turnMotor.getPosition().getValueAsDouble() - angleOffset.getRotations();
    }

    public SwerveModulePosition getModulePosition() {
        return new SwerveModulePosition(getPosition(), Rotation2d.fromRotations(getAngle()));
    }

    public SwerveModuleState getModuleState() {
        return new SwerveModuleState(getVelocity(), Rotation2d.fromRotations(getAngle()));
    }

    public void setDesiredState(SwerveModuleState desiredState) {
        desiredState.optimize(Rotation2d.fromRotations(getAngle()));
        desiredState.cosineScale(Rotation2d.fromRotations(getAngle()));

        driveMotor.setControl(new VelocityVoltage(desiredState.speedMetersPerSecond).withEnableFOC(true));
        turnMotor.setControl(new PositionVoltage(desiredState.angle.getRotations()).withEnableFOC(true));
        SmartDashboard.putNumber("Swerve/desired state vel", desiredState.speedMetersPerSecond);
    }


}