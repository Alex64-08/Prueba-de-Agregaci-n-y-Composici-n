package b2f2_JosueHenriquez_JasonMiranda_1y2A;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class Motor {

    private String tipoMotor;
    private String VIN;

    public Motor(String tipoMotor, String VIN) {
        this.tipoMotor = tipoMotor;
        this.VIN = VIN;
    }
}
