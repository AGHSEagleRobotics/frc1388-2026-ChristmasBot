// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import edu.wpi.first.wpilibj.Timer;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.DriveDashboard;
import frc.robot.subsystems.DriveTrainSubsystem;

public class SpinEmoteCommand extends Command {
  private final DriveTrainSubsystem m_driveTrain;
  private final boolean m_clockwise;
  private final Timer m_timer = new Timer();

  private double m_leftPower;
  private double m_rightPower;
  private double m_duration;

  public SpinEmoteCommand(DriveTrainSubsystem driveTrain, boolean clockwise) {
    m_driveTrain = driveTrain;
    m_clockwise = clockwise;
    addRequirements(m_driveTrain);
  }

  @Override
  public void initialize() {
    double leftMag = Math.abs(DriveDashboard.getLeftSpinPower());
    double rightMag = Math.abs(DriveDashboard.getRightSpinPower());

    m_leftPower = m_clockwise ? leftMag : -leftMag;
    m_rightPower = m_clockwise ? -rightMag : rightMag;
    m_duration = DriveDashboard.getSpinDuration();

    m_timer.restart();
  }

  @Override
  public void execute() {
    m_driveTrain.setRawPower(m_leftPower, m_rightPower);
  }

  @Override
  public void end(boolean interrupted) {
    m_driveTrain.setRawPower(0.0, 0.0);
  }

  @Override
  public boolean isFinished() {
    return m_timer.hasElapsed(m_duration);
  }
}
