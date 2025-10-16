package edu.cibertec.entity;

public class HolaMundo {

    private String nombre;

    public HolaMundo() {
    }

    public HolaMundo(String nombre) {
        this.nombre = nombre;
    }

    public String saludar(){
        return "Hola Mundo";
    }

    public String saludarConNombre(){
        this.nombre = nombre;
        return "Hola " + nombre;
    }
}
