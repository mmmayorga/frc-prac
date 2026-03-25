package frc.robot.subsystems;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import edu.wpi.first.wpilibj.drive.DifferentialDrive;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import java.util.function.DoubleConsumer;

public class Drivetrain extends SubsystemBase 
{

    // idk the can id :(
    private final SparkMax leftFront = new SparkMax(1, MotorType.kBrushless);
    private final SparkMax leftBack = new SparkMax(2, MotorType.kBrushless);
    private final SparkMax rightFront = new SparkMax(3, MotorType.kBrushless);
    private final SparkMax rightBack = new SparkMax(4, MotorType.kBrushless);

    private final DoubleConsumer leftGroup = new DoubleConsumer() 
    {
        @Override
        public void accept(double leftSpeed) 
        {
            leftFront.set(leftSpeed);
            leftBack.set(leftSpeed);
        }
    };

    private final DoubleConsumer rightGroup = new DoubleConsumer() 
    {
        @Override
        public void accept(double rightSpeed) 
        {
            rightFront.set(rightSpeed);
            rightBack.set(rightSpeed);
        }
    };

    private final DifferentialDrive drive = new DifferentialDrive(leftGroup, rightGroup);

    public Drivetrain() 
    {
        rightFront.setInverted(true);
        rightBack.setInverted(true);
    }

    public void arcadeDrive(double speed, double rotation) 
    {
        drive.arcadeDrive(speed, rotation);
    }

}
