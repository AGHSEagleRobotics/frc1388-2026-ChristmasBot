package frc.robot.subsystems;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import frc.robot.DriveTrainConstants.PowerConstants;

public class DriveDashboard {
  private static final String kLeftKey = "Left Side Multiplier";
  private static final String kRightKey = "Right Side Multiplier";

  // Call this once at startup to put the initial values on the dashboard
  public static void init() {
    SmartDashboard.putNumber(kLeftKey, PowerConstants.kLeftMultiplier);
    SmartDashboard.putNumber(kRightKey, PowerConstants.kRightMultiplier);
  }

  // Reads the live Left Multiplier (falls back to constant if disconnected)
  public static double getLeftMultiplier() {
    return SmartDashboard.getNumber(kLeftKey, PowerConstants.kLeftMultiplier);
  }

  // Reads the live Right Multiplier (falls back to constant if disconnected)
  public static double getRightMultiplier() {
    return SmartDashboard.getNumber(kRightKey, PowerConstants.kRightMultiplier);
  }
}