package b2f2_JosueHenriquez_JasonMiranda_1y2A;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter @Setter
public class Viaje {
    private int idViaje;
    private String origen;
    private String destino;
    private double costo;
    private Conductor conductor;
    private Vehiculo vehiculo;
    private List<Pasajero> listaPasajeros;

    public Viaje(int idViaje, String origen, String destino, double costo, Conductor conductor, Vehiculo vehiculo) {
        this.idViaje = idViaje;
        this.origen = origen;
        this.destino = destino;
        this.costo = costo;
        this.conductor = conductor;
        this.vehiculo = vehiculo;
        this.listaPasajeros = new ArrayList<>();
    }

    public void agregarPasajero(Pasajero p){
        listaPasajeros.add(p);
    }

    public void asignarConductor(Conductor c){
        conductor.conducir(c);
    }
}
