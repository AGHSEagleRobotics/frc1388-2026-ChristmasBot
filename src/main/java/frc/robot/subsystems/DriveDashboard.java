package frc.robot.subsystems;

import edu.wpi.first.wpilibj.RobotController;
import edu.wpi.first.wpilibj.smartdashboard.SendableChooser;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import frc.robot.DriveTrainConstants.EmoteConstants;
import frc.robot.DriveTrainConstants.PowerConstants;

public class DriveDashboard {
  private static final String kLeftKey = "Left Side Multiplier";
  private static final String kRightKey = "Right Side Multiplier";
  private static final String kSyncKey = "Sync Multipliers";
  private static final String kBatteryKey = "Battery Voltage";

  private static final String kLeftSpinKey = "Left Spin Power";
  private static final String kRightSpinKey = "Right Spin Power";
  private static final String kSpinDurationKey = "Spin Duration (s)";
  private static final String kWiggleLevelKey = "Wiggle Level";
  private static final SendableChooser<Integer> wiggleChooser = new SendableChooser<>();

  private static double lastLeft = PowerConstants.kLeftMultiplier;
  private static double lastRight = PowerConstants.kRightMultiplier;
  
  public static void init() {
    lastLeft = PowerConstants.kLeftMultiplier;
    lastRight = PowerConstants.kRightMultiplier;

    SmartDashboard.putNumber(kLeftKey, lastLeft);
    SmartDashboard.putNumber(kRightKey, lastRight);
    SmartDashboard.putBoolean(kSyncKey, false);
    SmartDashboard.putNumber(kBatteryKey, RobotController.getBatteryVoltage());

    SmartDashboard.putNumber(kLeftSpinKey, EmoteConstants.kLeftSpinPower);
    SmartDashboard.putNumber(kRightSpinKey, EmoteConstants.kRightSpinPower);
    SmartDashboard.putNumber(kSpinDurationKey, EmoteConstants.kSpinDurationSeconds);

     wiggleChooser.setDefaultOption("Level 1 (Full Charge)", 1);
    wiggleChooser.addOption("Level 2 (Mid Battery)", 2);
    wiggleChooser.addOption("Level 3 (Low Battery)", 3);
    SmartDashboard.putData(kWiggleLevelKey, wiggleChooser);
  }

  public static void update() {
    boolean sync = SmartDashboard.getBoolean(kSyncKey, false);
    double currentLeft = SmartDashboard.getNumber(kLeftKey, lastLeft);
    double currentRight = SmartDashboard.getNumber(kRightKey, lastRight);

    if (sync) {
      boolean leftChanged = Math.abs(currentLeft - lastLeft) > 1e-6;
      boolean rightChanged = Math.abs(currentRight - lastRight) > 1e-6;

      if (leftChanged) {
        currentRight = currentLeft;
        SmartDashboard.putNumber(kRightKey, currentRight);
      } else if (rightChanged) {
        currentLeft = currentRight;
        SmartDashboard.putNumber(kLeftKey, currentLeft);
      } else if (Math.abs(currentLeft - currentRight) > 1e-6) {
        currentRight = currentLeft;
        SmartDashboard.putNumber(kRightKey, currentRight);
      }
    }

    lastLeft = currentLeft;
    lastRight = currentRight;

    SmartDashboard.putNumber(kBatteryKey, RobotController.getBatteryVoltage());
  }

  public static double getLeftMultiplier() {
    update();
    return lastLeft;
  }

  public static double getRightMultiplier() {
    update();
    return lastRight;
  }

  public static double getLeftSpinPower() {
    return SmartDashboard.getNumber(kLeftSpinKey, EmoteConstants.kLeftSpinPower);
  }

  public static double getRightSpinPower() {
    return SmartDashboard.getNumber(kRightSpinKey, EmoteConstants.kRightSpinPower);
  }

  public static double getSpinDuration() {
    return SmartDashboard.getNumber(kSpinDurationKey, EmoteConstants.kSpinDurationSeconds);
  }

  private static int getSelectedWiggleLevel() {
    Integer selected = wiggleChooser.getSelected();
    return selected != null ? selected : 1;
  }

  public static double getWigglePower() {
    switch (getSelectedWiggleLevel()) {
      case 2:
        return EmoteConstants.kWigglePowerLevel2;
      case 3:
        return EmoteConstants.kWigglePowerLevel3;
      default:
        return EmoteConstants.kWigglePowerLevel1;
    }
  }
    public static double getWiggleStepSeconds() {
    switch (getSelectedWiggleLevel()) {
      case 2:
        return EmoteConstants.kWiggleStepLevel2;
      case 3:
        return EmoteConstants.kWiggleStepLevel3;
      default:
        return EmoteConstants.kWiggleStepLevel1;
    }
  }

}
