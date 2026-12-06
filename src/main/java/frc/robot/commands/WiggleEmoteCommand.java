// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import edu.wpi.first.wpilibj.Timer;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.DriveDashboard;
import frc.robot.subsystems.DriveTrainSubsystem;

public class WiggleEmoteCommand extends Command {
  private final DriveTrainSubsystem m_driveTrain;
  private final Timer m_timer = new Timer();

  private double m_power;
  private double m_step;

  public WiggleEmoteCommand(DriveTrainSubsystem driveTrain) {
    m_driveTrain = driveTrain;
    addRequirements(m_driveTrain);
  }

  @Override
  public void initialize() {
    m_power = DriveDashboard.getWigglePower();
    m_step = DriveDashboard.getWiggleStepSeconds();
    m_timer.restart();
  }

  @Override
  public void execute() {
    double elapsed = m_timer.get();

    // Alternate twist direction every step for 4 quick beats
    int beat = (int) (elapsed / m_step);
    if (beat % 2 == 0) {
      m_driveTrain.setRawPower(m_power, -m_power);
    } else {
      m_driveTrain.setRawPower(-m_power, m_power);
    }
  }

  @Override
  public void end(boolean interrupted) {
    m_driveTrain.setRawPower(0.0, 0.0);
  }

  @Override
  public boolean isFinished() {
    return m_timer.hasElapsed(m_step * 4);
  }
}
