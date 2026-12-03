// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

// import frc.robot.DriveTrainConstants.OperatorConstants;
import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj2.command.Command;
// import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
// import edu.wpi.first.wpilibj2.command.button.Trigger;
import frc.robot.subsystems.DriveTrainSubsystem;
import frc.robot.commands.DriveCommands;
import frc.robot.subsystems.DriveDashboard;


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
