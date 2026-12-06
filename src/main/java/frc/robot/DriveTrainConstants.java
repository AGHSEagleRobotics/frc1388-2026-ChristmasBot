// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

/**
 * The Constants class provides a convenient place for teams to hold robot-wide numerical or boolean
 * constants. This class should not be used for any other purpose. All constants should be declared
 * globally (i.e. public static). Do not put anything functional in this class.
 *
 * <p>It is advised to statically import this class (or one of its inner classes) wherever the
 * constants are needed, to reduce verbosity.
 */
public final class DriveTrainConstants {
  public static class OperatorConstants {
    public static final int kDriverControllerPort = 0;

    public static final int LEFT_FRONT_MOTOR_CONTROLLER = 3;
    public static final int RIGHT_FRONT_MOTOR_CONTROLLER = 2;
    public static final int RIGHT_BACK_MOTOR_CONTROLLER = 1;
    public static final int LEFT_BACK_MOTOR_CONTROLLER = 4;
  }
  public static class PowerConstants {

    public static final double kLeftMultiplier = 0.5;
    public static final double kRightMultiplier = 0.5;

    
  }

  public static class EmoteConstants {
  public static final double kLeftSpinPower = 0.75;      // Spin power for left side (0.0 to 1.0)
  public static final double kRightSpinPower = 0.75;     // Spin power for right side (adjust if stiffer)
  public static final double kSpinDurationSeconds = 1.2; // Seconds needed for a full 360 spin
  // public static final double kWigglePower = 0.55;       // Power for each quick twist
  // public static final double kWiggleStepSeconds = 0.18; // Duration of each twist beat
   // Level 1: Full charge (12.5V+) - low effort, snappy response
  public static final double kWigglePowerLevel1 = 0.45;
  public static final double kWiggleStepLevel1 = 0.16;

  // Level 2: Mid battery (~12.0V) - moderate boost as voltage dips
  public static final double kWigglePowerLevel2 = 0.60;
  public static final double kWiggleStepLevel2 = 0.19;

  // Level 3: Low battery / running on fumes (<11.6V) - heavy boost
  public static final double kWigglePowerLevel3 = 0.80;
  public static final double kWiggleStepLevel3 = 0.23;
}

}
