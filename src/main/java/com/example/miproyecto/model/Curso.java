package com.example.miproyecto.model;

import jakarta.persistence.*;

@Entity
public class Curso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // ✅ necesario para JPA

    private String nombre;
    private int duracionMeses;
    private String profesor;

    public Curso() {
    }

    public Curso(String nombre, int duracionMeses, String profesor) {
        this.nombre = nombre;
        this.duracionMeses = duracionMeses;
        this.profesor = profesor;
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public int getDuracionMeses() {
        return duracionMeses;
    }

    public String getProfesor() {
        return profesor;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDuracionMeses(int duracionMeses) {
        this.duracionMeses = duracionMeses;
    }

    public void setProfesor(String profesor) {
        this.profesor = profesor;
    }
}