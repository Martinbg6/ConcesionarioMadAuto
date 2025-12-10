package com.example.concesionariomadauto.model;

public class Coche {
    private int id;
    private String marca;
    private String modelo;
    private double precio;
    private int año;

    // Constructor
    public Coche(int id, String marca, String modelo, double precio, int año) {
        this.id = id;
        this.marca = marca;
        this.modelo = modelo;
        this.precio = precio;
        this.año = año;
    }

    // Getters
    public int getId() { return id; }
    public String getMarca() { return marca; }
    public String getModelo() { return modelo; }
    public double getPrecio() { return precio; }
    public int getAño() { return año; }
}