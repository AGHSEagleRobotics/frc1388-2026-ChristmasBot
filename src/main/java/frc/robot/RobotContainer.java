// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

// import frc.robot.DriveTrainConstants.OperatorConstants;
import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.button.Trigger;
// import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
// import edu.wpi.first.wpilibj2.command.button.Trigger;
import frc.robot.subsystems.DriveTrainSubsystem;
// Add this import at the top of RobotContainer.java:
import frc.robot.commands.WiggleEmoteCommand;

import frc.robot.commands.DriveCommands;
import frc.robot.subsystems.DriveDashboard;
// import frc.robot.DriveTrainConstants.EmoteConstants;
import frc.robot.commands.SpinEmoteCommand;

public class RobotContainer {

  private final DriveTrainSubsystem m_driveTrainSubsystem = new DriveTrainSubsystem();

  // private final DriveCommands m_DriveCommands = new DriveCommands(m_driveTrainSubsystem, null);

  private final XboxController driverController = new XboxController(0);

  public RobotContainer() {
 DriveDashboard.init();
    m_driveTrainSubsystem.setDefaultCommand(
      new DriveCommands(
    m_driveTrainSubsystem, 
    () -> -driverController.getLeftY(), 
    () -> -driverController.getRightY()
  )
    );

    // m_driveTrainSubsystem.setDefaultCommand(
    //   new driveCommands(m_driveTrainSubsystem, () -> -m_driverController.getLeftY()));

    // Configure the trigger bindings
    configureBindings();
  }

  private void configureBindings() {
  // Press X for Counterclockwise 360
  new Trigger(driverController::getXButton).onTrue(
    new SpinEmoteCommand(m_driveTrainSubsystem, false)
  );

  // Press B for Clockwise 360
  new Trigger(driverController::getBButton).onTrue(
    new SpinEmoteCommand(m_driveTrainSubsystem, true)
  );

  // Press A to immediately cancel a spin and return to normal stick driving
  new Trigger(driverController::getAButton).onTrue(
    Commands.runOnce(() -> {}, m_driveTrainSubsystem)
  );

  new Trigger(driverController::getYButton).onTrue(
  new WiggleEmoteCommand(m_driveTrainSubsystem)
);
}



  public Command getAutonomousCommand() {
    return null;
  }

  /**
   * Use this to pass the autonomous command to the main {@link Robot} class.
   *
   * @return the command to run in autonomous
   */
  
}
