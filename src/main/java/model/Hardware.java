package com.espe.inventario.model;

public class Hardware {

    private Long id;
    private String nombre;
    private String categoria;
    private Double precio;

    public Hardware(Long id, String nombre, String categoria, Double precio) {
        this.id = id;
        this.nombre = nombre;
        this.categoria = categoria;
        this.precio = precio;
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCategoria() {
        return categoria;
    }

    public Double getPrecio() {
        return precio;
    }
}