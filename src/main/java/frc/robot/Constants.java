// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.units.measure.Distance;

/**
 * The Constants class provides a convenient place for teams to hold robot-wide numerical or boolean
 * constants. This class should not be used for any other purpose. All constants should be declared
 * globally (i.e. public static). Do not put anything functional in this class.
 *
 * <p>It is advised to statically import this class (or one of its inner classes) wherever the
 * constants are needed, to reduce verbosity
 */
public final class Constants {
  public static class OperatorConstants {
    public static final int kDriverControllerPort = 0;
  }

  public static class Ports {
    public static final String CANBUS = "Default Name";

    public static final int shooterLeaderPort = 17;
    public static final int shooterFollowerPort = 14;

  }

  public interface Shooter {
            double kP = 2.0;
            double kI = 0.0;
            double kD = 0.20;

            double RPM = 1000;
  }

  public interface Swerve {
            double FL_OFFSET = -0.908203;
            double BL_OFFSET = -0.246338;
            double BR_OFFSET = 0.178955;
            double FR_OFFSET = -0.876465;

        public interface Drive {
            int FRONT_LEFT = 32;
            int BACK_LEFT = 22;
            int BACK_RIGHT = 21;
            int FRONT_RIGHT = 50;
            double kS = 0.17608;
            double kV = 0.11448;
            double kA = 0.0059131;
            double kP = 1.6506;
            double kI = 0.0;
            double kD = 0.0;
            double GEAR_RATIO = 6.12;
            double driveCurrentLimit = 40;
        }
        public interface Turn {
            int FRONT_LEFT = 42;
            int BACK_LEFT = 11;
            int BACK_RIGHT = 5;
            int FRONT_RIGHT = 13;
            double kS = 0.1;
            double kV = 2.66;
            double kA = 0.0;
            double kP = 1.0;
            double kI = 0.0;
            double kD = 0.5;
        }

        public interface CANCoderIds {
            int FRONT_LEFT = 4;
            int BACK_LEFT = 3;
            int BACK_RIGHT = 1;
            int FRONT_RIGHT = 2;
        }

    double MAX_SPEED = 5;
    double MAX_ROTATION = 4;
    double LENGTH = 30.6;
    double WIDTH = 18.7;
  }
}
