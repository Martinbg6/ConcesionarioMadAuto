package com.example.concesionariomadauto.model;

public class Usuario {
    private int id;
    private String nombre;
    private String password;

    // Constructor para crear un nuevo usuario (sin ID, ya que la BD lo asigna)
    public Usuario(String nombre, String password) {
        this.nombre = nombre;
        this.password = password;
    }

    // Getters y Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}