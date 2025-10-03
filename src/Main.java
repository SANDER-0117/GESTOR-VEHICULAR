/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Usuario
 */
public class Main {
    public static void main(String[] args) {
        Vehiculo[] vehiculos = new Vehiculo[3];
        vehiculos[0] = new Coche("Toyota", "Corolla", 2020, 4);
        vehiculos[1] = new Moto("Honda", "CBR", 2022, "Deportiva");
        vehiculos[2] = new Camion("Volvo", "FM", 2021, 10.5);

        for (Vehiculo vehiculo : vehiculos) {
            vehiculo.arrancar();
            vehiculo.detener();
            System.out.println(vehiculo.getInfo());
        }

        System.out.println("Capacidad de transporte:");
        for (Vehiculo vehiculo : vehiculos) {
            System.out.println(vehiculo.getClass().getSimpleName() + ": " + ((Transportable) vehiculo).capacidadTransporte());
        }

        // Acceso a métodos específicos usando casting
        Coche coche = (Coche) vehiculos[0];
        System.out.println(coche.getInfo(true));
    }
}    

