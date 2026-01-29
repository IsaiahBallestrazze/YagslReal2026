// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import edu.wpi.first.math.VecBuilder;
import edu.wpi.first.wpilibj.Servo;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.LimelightHelpers;

public class VisionSubsystem extends SubsystemBase {
  /** Creates a new Vision. */

  Servo visionServo = new Servo(0);



  public VisionSubsystem() {}

  @Override
  public void periodic() {
    // This method will be called once per scheduler run

    // In your periodic function:
}

double tx = LimelightHelpers.getTX("");  // Horizontal offset from crosshair to target in degrees
double ty = LimelightHelpers.getTY("");  // Vertical offset from crosshair to target in degrees
double ta = LimelightHelpers.getTA("");  // Target area (0% to 100% of image)
boolean hasTarget = LimelightHelpers.getTV(""); // Do you have a valid target?

double txnc = LimelightHelpers.getTXNC("");  // Horizontal offset from principal pixel/point to target in degrees
double tync = LimelightHelpers.getTYNC("");  // Vertical offset from principal pixel/point to target in degrees

  

public double getTx() {
  return LimelightHelpers.getTX("");
}

public double getTy() {
  return LimelightHelpers.getTY("");
}

public double getTa() {
  return LimelightHelpers.getTA("");
}

public boolean getTV() {
  return LimelightHelpers.getTV("");
}

public double getTXNC() {
  return LimelightHelpers.getTXNC("");
}

public double[] getBotPoseBlue() {
    return LimelightHelpers.getBotPose_wpiBlue("");
}

public double[] getBotPoseRed() {
    return LimelightHelpers.getBotPose_wpiRed("");
}

public void setServoAngle(double angle){
  System.out.println("Setting servo angle to: " + angle);
  visionServo.setAngle(angle);
}

public void setServoPositon(double positon){
  visionServo.set(positon);
  System.out.println("Setting servo position to: " + positon);
}


}
