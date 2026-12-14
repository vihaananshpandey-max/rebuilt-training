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
     * @param speed (frac) Sets the max speed to inserted value
     */
    public void moveMotorSpeed(double speed) {
        motor.set(speed);
    }

    /** Starts the motor at the configured speed. */
    public void start() {
        moveMotorSpeed(SpindexerConfig.MOTOR_SPEED);
    }

    /** Stops the motor. */
    public void stop() {
        moveMotorSpeed(0);
    }

    /** displays motor speed */
    public double getMotorSpeed() {

        return motor.get();
    }

    /** Initializes the sendable properties for the motor. */
    public void initSendable(SendableBuilder builder) {
        builder.addDoubleProperty("motor speed (frac)", this::getMotorSpeed, this::moveMotorSpeed);
    }
}
