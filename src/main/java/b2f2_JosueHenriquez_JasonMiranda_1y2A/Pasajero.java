package b2f2_JosueHenriquez_JasonMiranda_1y2A;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter @Setter
public class Pasajero extends Persona{
    private String metodoPagoPredeterminado;

    public Pasajero(String nombre, String DNI, LocalDate fecNacimiento, String email) {
        super(nombre, DNI, fecNacimiento, email);
    }
}
