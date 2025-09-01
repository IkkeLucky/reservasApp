package com.cabania;

public class Cabania {
    private int habitaciones;
    private int banio;
    private String nombre;
    private int precioPorNoche;
    private boolean disponible;

// constructor vacio porque lo puso el profe

    public Cabania() { }

// constructor completo (this.campo = parametro -> distingue el atributo del parámetro con el mismo nombre.)

    public Cabania(String nombre, int habitaciones, int banio,int precioPorNoche, boolean disponible) {
        this.nombre = nombre;
        this.habitaciones = habitaciones;
        this.banio = banio;
        this.precioPorNoche = precioPorNoche;
        this.disponible = disponible;
    }

// Getters y setters


    public int getHabitaciones() { return habitaciones; }
    public void setHabitaciones(int habitaciones) { this.habitaciones = habitaciones; }

    public int getBanio() { return banio; }
    public void setBanio(int banio) { this.banio = banio; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getPrecioPorNoche() { return precioPorNoche; }
    public void setPrecioPorNoche(int precioPorNoche) { this.precioPorNoche = precioPorNoche; }

    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }

}