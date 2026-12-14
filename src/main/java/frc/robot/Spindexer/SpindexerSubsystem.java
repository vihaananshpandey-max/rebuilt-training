package frc.robot.Spindexer;

import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.util.sendable.SendableBuilder;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class SpindexerSubsystem extends SubsystemBase {
    public final TalonFX motor = new TalonFX(SpindexerConts.MOTOR_ID); // TODO: get motor ID

    public SpindexerSubsystem() {
        motor.getConfigurator().apply(SpindexerConfig.motorConfig);
    }

    /**
     * Sets motor speed
     *
     * @param speed (frac) Sets the max speed to
     */
    public void moveMotorSpeed(double speed) {
        motor.set(speed);
    }

    public void start() {
        moveMotorSpeed(SpindexerConfig.MOTOR_SPEED);
    }

    public void stop() {
        moveMotorSpeed(0);
    }

    public double getMotorSpeed() {

        return motor.get();
    }

    /** */
    public void initSendable(SendableBuilder builder) {
        builder.addDoubleProperty("motor speed (frac)", this::getMotorSpeed, this::moveMotorSpeed);
    }
}
