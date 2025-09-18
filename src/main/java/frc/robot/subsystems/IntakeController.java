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
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Configs;

import frc.robot.Robot;

import frc.robot.Configs;
import frc.robot.Constants.DriveConstants;

public class IntakeController {
    private SparkFlex intakeMotor = new SparkFlex(DriveConstants.kIntake, MotorType.kBrushless);
    
    public IntakeController() {
        intakeMotor.configure(
                Configs.IntakeController.intakeMotorConfig,
                ResetMode.kResetSafeParameters,
                PersistMode.kPersistParameters);
    }


}
