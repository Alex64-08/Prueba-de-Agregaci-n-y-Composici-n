package b2f2_JosueHenriquez_JasonMiranda_1y2A;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public abstract class Vehiculo {

    private String marca;
    private String modelo;
    private int anio;
    private String numChasis;
    private Transmision transmision;
    private Motor motor;


    public Vehiculo(String marca, String modelo, int anio, String numChasis, Transmision transmision, Motor motor) {
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.numChasis = numChasis;
        this.transmision = transmision;
        this.motor = motor;
    }

    public abstract void arrancar();

    public abstract void apagar();


}
