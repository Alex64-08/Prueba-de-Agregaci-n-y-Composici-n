package b2f2_JosueHenriquez_JasonMiranda_1y2A;


import java.time.LocalDate;


public class Main {
    public static void main(String[] args) {

        //Pasajeros
        Pasajero pasajero1 = new Pasajero("Josué","f32f3yghe", LocalDate.of(2008,9,07),"jahenriquez0908@gmail.com");
        Pasajero pasajero2 = new Pasajero("Barak Obama","56687", LocalDate.of(1956,05,3),"7546737@gmail.com");
        Pasajero pasajero3 = new Pasajero("Freddy Fazbear","xgbftt654", LocalDate.of(1987,1,4),"fazbear69@yahoo.com");

        //Transmision
        Transmision transmision1 = new Transmision("Una que transmite, creo",34);

        //Motor
        Motor motor1 = new Motor("Gasolina","VIN85478568");

        //Vehiculo
        Auto auto1 = new Auto("Toyota", "4x4",2001,"1",transmision1,motor1);

        //Conductor
        Conductor conductor = new Conductor("Heinselwolf","767342lhk",LocalDate.of(1823,12,31),"saymyname5424@edge.com");

        Viaje viaje1 = new Viaje(01,"Angel Island","Soyapango",34.96,conductor,auto1);

        System.out.println(viaje1);


    }
}