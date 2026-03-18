/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectofidness;

/**
 *
 * @author yoder
 */
import java.io.Serializable;

public class Ejercicio implements Serializable {
    private int idEjercicio;
    private String nombre;
    private String tipoMuscular;
    private String descripcion;
    private String pasosEjecucion;

    public Ejercicio(int idEjercicio, String nombre, String tipoMuscular, String descripcion, String pasosEjecucion) {
        this.idEjercicio = idEjercicio;
        this.nombre = nombre;
        this.tipoMuscular = tipoMuscular;
        this.descripcion = descripcion;
        this.pasosEjecucion = pasosEjecucion;
    }

    public String obtenerDetalles() {
        return "Ejercicio: " + nombre + " (" + tipoMuscular + ")\n" +
               "Descripción: " + descripcion + "\nPasos: " + pasosEjecucion;
    }

    public int getIdEjercicio() { return idEjercicio; }
    public String getNombre() { return nombre; }
    public String getTipoMuscular() { return tipoMuscular; }
}