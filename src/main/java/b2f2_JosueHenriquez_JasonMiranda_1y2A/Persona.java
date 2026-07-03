package b2f2_JosueHenriquez_JasonMiranda_1y2A;

import java.time.LocalDate;

public abstract class Persona {
    private String nombre;
    private String DNI;
    private LocalDate fecNacimiento;
    private String email;

    public Persona(String nombre, String DNI, LocalDate fecNacimiento, String email) {
        this.nombre = nombre;
        this.DNI = DNI;
        this.fecNacimiento = fecNacimiento;
        this.email = email;
    }
}
