package com;
import com.cabania.*;


public class AppReserva {

    public static void main(String[] args) {
        
        // creacion de la cabaña 1
        Cabania c1 = new Cabania();
        
        c1.setNombre("Jardin");
        c1.setHabitaciones(2);
        c1.setBanio(1);
        c1.setPrecioPorNoche(10000);
        c1.setDisponible(true);

        // muestreo de datos
        System.out.println("Nombre: " + c1.getNombre());
        System.out.println("Habitaciones: " + c1.getHabitaciones());
        System.out.println("Baños: " + c1.getBanio());
        System.out.println("Precio por noche: " + c1.getPrecioPorNoche());
        System.out.println("Disponible: " + c1.isDisponible());

}
}
