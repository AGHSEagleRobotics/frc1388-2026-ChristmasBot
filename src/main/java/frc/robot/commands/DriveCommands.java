package frc.robot.commands;

import frc.robot.subsystems.DriveTrainSubsystem;

import java.util.function.Supplier;
import edu.wpi.first.math.MathUtil;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.wpilibj2.command.Command;


public class DriveCommands extends Command {
    private DriveTrainSubsystem m_driveTrainSubsystem;
    private Supplier<Double> m_leftSpeed;
    private Supplier<Double> m_rightSpeed;
    private double DEADBAND = 0.07;
    
    // Constructor
    public DriveCommands(DriveTrainSubsystem driveTrainSubsystem, Supplier<Double> leftSpeed, Supplier<Double> rightSpeed) {
        m_driveTrainSubsystem = driveTrainSubsystem;
        m_leftSpeed = leftSpeed;
        m_rightSpeed = rightSpeed;

        // Pulls subsystem into Constructor
        addRequirements(m_driveTrainSubsystem);
    }

    // Applies the speed supplier value from the controller to the power in the drive train subsystem with a deadband
    // @Override
    // public void execute() {
    //     Double power = m_speed.get();
    //     power = MathUtil.applyDeadband(power, DEADBAND);
    //     m_driveTrainSubsystem.setPower(power);
    // }
     @Override
    public void execute() {
        double leftPower = MathUtil.applyDeadband(m_leftSpeed.get(), DEADBAND);
        double rightPower = MathUtil.applyDeadband(m_rightSpeed.get(), DEADBAND);
        m_driveTrainSubsystem.setPower(leftPower, rightPower);
    }
}
