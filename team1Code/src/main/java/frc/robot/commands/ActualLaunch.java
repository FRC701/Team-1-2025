// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.InstantCommand;
import frc.robot.subsystems.ShooterSubsystem;
import frc.robot.subsystems.FeederSubsystem.FeederStates;
import frc.robot.subsystems.FeederSubsystem;

// NOTE:  Consider using this command inline, rather than writing a subclass.  For more
// information, see:
// https://docs.wpilib.org/en/stable/docs/software/commandbased/convenience-features.html
public class ActualLaunch extends InstantCommand {

  private FeederSubsystem Feeding;

    /** connects subsystem to name, and sets that name to smth idrk */
    public ActualLaunch(FeederSubsystem feed){
      Feeding = feed;
    }
    
      // Called when the command is initially scheduled.
      @Override
      public void initialize() {
        Feeding.mFeederStates = FeederStates.S_Feeding;
      }
    }
