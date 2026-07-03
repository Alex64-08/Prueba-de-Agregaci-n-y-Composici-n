package b2f2_JosueHenriquez_JasonMiranda_1y2A;

import lombok.Getter;
import lombok.Setter;

@Setter @Getter
public class Auto extends Vehiculo{

    private int numPuertas;
    private boolean techoSolar;

    public Auto(String marca, String modelo, int anio, String numChasis, Transmision transmision, Motor motor) {
        super(marca, modelo, anio, numChasis, transmision, motor);
    }


    @Override
    public void arrancar() {

    }

    @Override
    public void apagar() {

    }
}
