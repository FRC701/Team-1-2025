// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.ctre.phoenix6.controls.Follower;
import com.ctre.phoenix6.hardware.TalonFX;
import edu.wpi.first.wpilibj.Timer;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class ShooterSubsystem extends SubsystemBase {
  /**creates new variables */
  private TalonFX ShooterMotor;
  private TalonFX secondMotor;
  /** creates states */  
  public enum ShooterStates {
      S_NotLaunching, S_Launching, S_Accelerate
    }
  
    /**defines states */
  public static ShooterStates S_Shooter;

  private Timer mTimer;

/** ShooterSubsystem */
  public ShooterSubsystem() {
    ShooterMotor = new TalonFX(0);
    secondMotor = new TalonFX(1);
    ShooterMotor.setControl(new Follower(secondMotor.getDeviceID(), false));
    S_Shooter = ShooterStates.S_NotLaunching;
    mTimer = new Timer();
  }
/** Methods :3 */
  public void Notlaunching(){
    ShooterMotor.setVoltage(2);
    /** this is when you are NOT launching, still spins a bit */
  }
  public void Launching(){
    ShooterMotor.setVoltage(12);
    
    if(!mTimer.isRunning()){
      mTimer.start();
    }
    if(mTimer.hasElapsed(2)){
      mTimer.stop();
      mTimer.reset();
      S_Shooter = ShooterStates.S_NotLaunching;
    }
  }
    /** This is on launching, supposed to hold here */
    public void Accelerate(){
      ShooterMotor.setVoltage(12);
      /** this is for the timer lol */
    
  }

  /** switchcase */
public void CheckShooterState(){
  switch (S_Shooter) {
    case S_NotLaunching:
      Notlaunching();
    break;
    case S_Launching:
      Launching();
    break;
    case S_Accelerate:
      Accelerate();
    break;
  }

}

  
  @Override
  public void periodic() {
    CheckShooterState();
    // This method will be called once per scheduler run
  }
}
