package com.example.edificacionesapp.models;

public class Edificacion {
    private int id;
    private String nombre;
    private String descripcion;
    private String direccion;
    private int anoConstruccion;
    private double latitud;
    private double longitud;
    private String imagenUrl;
    private boolean esFavorito;

    public Edificacion(int id, String nombre, String descripcion, String direccion,
                       int anoConstruccion, double latitud, double longitud, String imagenUrl) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.direccion = direccion;
        this.anoConstruccion = anoConstruccion;
        this.latitud = latitud;
        this.longitud = longitud;
        this.imagenUrl = imagenUrl;
        this.esFavorito = false;
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public int getAnoConstruccion() { return anoConstruccion; }
    public void setAnoConstruccion(int anoConstruccion) { this.anoConstruccion = anoConstruccion; }

    public double getLatitud() { return latitud; }
    public void setLatitud(double latitud) { this.latitud = latitud; }

    public double getLongitud() { return longitud; }
    public void setLongitud(double longitud) { this.longitud = longitud; }

    public String getImagenUrl() { return imagenUrl; }
    public void setImagenUrl(String imagenUrl) { this.imagenUrl = imagenUrl; }

    public boolean isEsFavorito() { return esFavorito; }
    public void setEsFavorito(boolean esFavorito) { this.esFavorito = esFavorito; }
}