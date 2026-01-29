// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.InstantCommand;
import frc.robot.subsystems.VisionSubsystem;

// NOTE:  Consider using this command inline, rather than writing a subclass.  For more
// information, see:
// https://docs.wpilib.org/en/stable/docs/software/commandbased/convenience-features.html
public class PrintLimelight extends Command {

  private final VisionSubsystem s_vision;

  public PrintLimelight(VisionSubsystem d_vision) {
    // Use addRequirements() here to declare subsystem dependencies.
    s_vision = d_vision;
    addRequirements(s_vision);
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {
    // System.out.print(" Horizontal: " + s_vision.getTXNC());
    // System.out.print(" Vertical: " + s_vision.getTy());
    // System.out.print(" Tilt: " + s_vision.getTa());
    // System.out.println(" hasTarget: " + s_vision.getTV());
  }

  public void execute() {
    // System.out.print(" Yaw: " + s_vision.getTXNC()); //horizontal offset from crosshair to target
    // System.out.print(" New Yaw: " + s_vision.getTx()); //horizontal offset from crosshair to target
    // System.out.print(" Horizontal: " + s_vision.getTy());
    // System.out.print(" Tilt: " + s_vision.getTa());
    // System.out.println(" hasTarget: " + s_vision.getTV());
    //System.out.println("HELLOW ROLD");

    // System.out.println("X: " + s_vision.getBotPoseBlue()[0]);
    // System.out.println("Y: " + s_vision.getBotPoseBlue()[1]);
    // System.out.println("Z: " + s_vision.getBotPoseBlue()[2]);
    // System.out.println("Roll: " + s_vision.getBotPoseBlue()[3]);
    // System.out.println("Pitch: " + s_vision.getBotPoseBlue()[4]);
    // System.out.println("Yaw: " + s_vision.getBotPoseBlue()[5]);

    
    s_vision.setServoAngle(s_vision.getTx() +90);
  }

  public boolean isFinished() {
    return false;
  }
}
