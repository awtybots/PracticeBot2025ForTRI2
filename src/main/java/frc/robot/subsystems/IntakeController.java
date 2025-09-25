package frc.robot.subsystems;

import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkFlex;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import java.time.Period;

import com.revrobotics.spark.SparkFlex;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.RunCommand;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Configs;

import frc.robot.Robot;

import frc.robot.Configs;
import frc.robot.Constants.DriveConstants;
import frc.robot.Constants.IntakeSetpoints;

public class IntakeController extends SubsystemBase {
    private SparkFlex intakeMotor = new SparkFlex(DriveConstants.kIntake, MotorType.kBrushless);
    
    public IntakeController() {
        intakeMotor.configure(
                Configs.IntakeController.intakeMotorConfig,
                ResetMode.kResetSafeParameters,
                PersistMode.kPersistParameters);
    }

    public void setIntakeSpeed(double speed) {
        intakeMotor.set(speed);
    }

    public Command runIntake() {
        return new RunCommand(() -> setIntakeSpeed(IntakeSetpoints.kIn), this).finallyDo((interrupted) -> setIntakeSpeed(0));
    }

    public Command runReverseIntake() {
        return new RunCommand(() -> setIntakeSpeed(IntakeSetpoints.kOut), this).finallyDo((interrupted) -> setIntakeSpeed(0));
    }

}
