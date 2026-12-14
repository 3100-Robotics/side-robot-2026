package frc.robot.subsystems;

import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.constants.ShooterConstants;
import yams.motorcontrollers.SmartMotorController;
import yams.motorcontrollers.local.SparkWrapper;

public class Flywheel extends SubsystemBase {

  // What the motor controller should do: its control mode, gains and gearing.
  // The vendor motor controller object: a SPARK MAX with CAN ID 4.
  private final SparkMax rawMotor = new SparkMax(4, MotorType.kBrushless);

  // The SmartMotorController applies the config to the SPARK MAX, which drives one NEO. It takes in
  // the constants from ShooterConstants MotorConfig, which is a SmartMotorControllerConfig object
  // that contains the control mode, gains, gearing, and other settings for the motor controller.
 private final SmartMotorController Motor =
    new SparkWrapper(rawMotor, ShooterConstants.flywheelMotor, ShooterConstants.flywheelMotorConfig);

  public void stopFlywheel() {
    Motor.setDutyCycle(0.0);
  }

  public void runFlywheel(AngularVelocity speed) {
    Motor.setVelocity(speed);
  }
}
