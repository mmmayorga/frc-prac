package frc.robot.subsystems;

import edu.wpi.first.wpilibj.motorcontrol.PWMSparkMax;
import edu.wpi.first.wpilibj.drive.DifferentialDrive;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import java.util.function.DoubleConsumer;

public class Drivetrain extends SubsystemBase {

    private final PWMSparkMax leftFront = new PWMSparkMax(0);
    private final PWMSparkMax leftBack = new PWMSparkMax(2);
    private final PWMSparkMax rightFront = new PWMSparkMax(1);
    private final PWMSparkMax rightBack = new PWMSparkMax(3);

    private final DoubleConsumer leftGroup = new DoubleConsumer() {
        @Override
        public void accept(double leftSpeed) {
            leftFront.set(leftSpeed);
            leftBack.set(leftSpeed);
        }
    };

    private final DoubleConsumer rightGroup = new DoubleConsumer() {
        @Override
        public void accept(double rightSpeed) {
            rightFront.set(rightSpeed);
            rightBack.set(rightSpeed);
        }
    };

    private final DifferentialDrive drive = new DifferentialDrive(leftGroup, rightGroup);

    public Drivetrain() {
        rightFront.setInverted(true);
        rightBack.setInverted(true);
    }

    public void arcadeDrive(double speed, double rotation) {
        drive.arcadeDrive(speed, rotation);
    }
}