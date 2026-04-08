package com.example.miproyecto.model;

public class Estudiante {

    private Integer id;
    private String nombre;

    public Estudiante() {
    }

    public Estudiante(Integer id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public Integer getId() { // ✅ ESTE ES EL QUE TE FALTA
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() { // ✅ ESTE TAMBIÉN
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}