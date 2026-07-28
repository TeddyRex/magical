// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.ctre.phoenix6.configs.Slot0Configs;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.configs.TalonFXConfigurator;
import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.wpilibj.motorcontrol.Talon;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

import static frc.robot.Constants.Constants.Ballvator.*;

//* Elevator system inspired by the famous Paternoster lift from Germany */
public class Ballvator extends SubsystemBase {
  TalonFX m_platformMotor = new TalonFX(PLATFORM_MOTOR_ID);
  TalonFXConfigurator m_ballvatorConfigs = m_platformMotor.getConfigurator();
  /** Creates a new Ballvator. */
  public Ballvator() {
    configurator();

  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }

  //* Run in constructor to configure ballvator specific motors */
  public void configurator() {
    TalonFXConfiguration configuraton = new TalonFXConfiguration();
    m_ballvatorConfigs.apply(configuraton);

    m_ballvatorConfigs.apply(configuraton.CurrentLimits
      .withStatorCurrentLimitEnable(true)
        .withStatorCurrentLimit(null)
      .withStatorCurrentLimitEnable(true)
        .withSupplyCurrentLimit(null));
  }

  private void motorSpin(double speed) {
    m_platformMotor.set(speed);
  }

  private void motorEnd() {
    m_platformMotor.stopMotor();
  }

  public Command CWCycleCommand(Ballvator ballvator) {
     // return Commands.run(ballvator::motorSpin);
     return Commands.run(() -> motorSpin(-1));
  }

  public Command CCWCycleCommand(Ballvator ballvator) {
    return Commands.run(() -> ballvator.motorSpin(1)).asProxy();
  }
}
