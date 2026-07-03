package b2f2_JosueHenriquez_JasonMiranda_1y2A;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter @Setter
public class Conductor extends Persona{
    private String numeroLicencia;
    private String tipoLicencia;

    public Conductor(String nombre, String DNI, LocalDate fecNacimiento, String email) {
        super(nombre, DNI, fecNacimiento, email);
    }

    public void conducir(Conductor c){
        System.out.println("El conductor " + c + " está conduciento.");
    }
}
