package frc.robot.Spindexer;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.NeutralModeValue;

public class SpindexerConfig {
    public static final TalonFXConfiguration motorConfig = new TalonFXConfiguration();

    /** operation spindexer power */
    public static final Double MOTOR_SPEED = 0.5; // TODO test

    static {
        motorConfig.CurrentLimits.StatorCurrentLimit = 80; // TODO test
        motorConfig.MotorOutput.NeutralMode = NeutralModeValue.Coast;
        motorConfig.MotorOutput.Inverted =
                InvertedValue.Clockwise_Positive; // Todo set positive direction
    }
}
