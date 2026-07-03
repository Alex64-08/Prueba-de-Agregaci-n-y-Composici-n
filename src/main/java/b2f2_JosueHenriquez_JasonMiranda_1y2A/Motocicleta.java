package b2f2_JosueHenriquez_JasonMiranda_1y2A;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class Motocicleta extends Vehiculo{

    private boolean sidecar;
    private String tipoManubrio;

    public Motocicleta(String marca, String modelo, int anio, String numChasis, Transmision transmision, Motor motor) {
        super(marca, modelo, anio, numChasis, transmision, motor);
    }


    @Override
    public void arrancar() {

    }

    @Override
    public void apagar() {

    }
}
