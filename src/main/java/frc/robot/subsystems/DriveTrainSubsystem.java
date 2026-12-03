// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
// import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.math.MathUtil;
// import frc.robot.DriveTrainConstants.PowerConstants;
import frc.robot.DriveTrainConstants.OperatorConstants;

import com.ctre.phoenix.motorcontrol.can.WPI_VictorSPX;
import com.ctre.phoenix.motorcontrol.can.WPI_TalonSRX;
import com.ctre.phoenix.motorcontrol.ControlMode;

public class DriveTrainSubsystem extends SubsystemBase {
  private final WPI_TalonSRX m_LFMotorController = new WPI_TalonSRX(OperatorConstants.LEFT_FRONT_MOTOR_CONTROLLER);
  private final WPI_TalonSRX m_RFMotorController = new WPI_TalonSRX(OperatorConstants.RIGHT_FRONT_MOTOR_CONTROLLER);
  private final WPI_VictorSPX m_RBMotorController = new WPI_VictorSPX(OperatorConstants.RIGHT_BACK_MOTOR_CONTROLLER);
  private final WPI_VictorSPX m_LBMotorController = new WPI_VictorSPX(OperatorConstants.LEFT_BACK_MOTOR_CONTROLLER);
 


  /** Creates a new DriveTrainSubsystem. */
  public DriveTrainSubsystem() {

    m_LBMotorController.setInverted(true);
   
    m_LFMotorController.setInverted(true);

    m_LFMotorController.follow(m_LBMotorController);

    m_RFMotorController.follow(m_RBMotorController);

  }

  public void setPower(double leftPower, double rightPower) {
    double scaledLeft = MathUtil.clamp(leftPower * DriveDashboard.getLeftMultiplier(), -1.0, 1.0);
    double scaledRight = MathUtil.clamp(rightPower * DriveDashboard.getRightMultiplier(), -1.0, 1.0);
    // double power = 0.5;
    m_LBMotorController.set(ControlMode.PercentOutput, scaledLeft);
    m_RBMotorController.set(ControlMode.PercentOutput, scaledRight);
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }
}
