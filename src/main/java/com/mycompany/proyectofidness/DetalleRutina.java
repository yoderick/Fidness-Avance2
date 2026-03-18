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

public class DetalleRutina implements Serializable {
    private Ejercicio ejercicio;
    private int cantidadSets;
    private int repeticiones;
    private int descansoSegundos;

    public DetalleRutina(Ejercicio ejercicio, int cantidadSets, int repeticiones, int descansoSegundos) {
        this.ejercicio = ejercicio;
        this.cantidadSets = cantidadSets;
        this.repeticiones = repeticiones;
        this.descansoSegundos = descansoSegundos;
    }

    public void modificarMetricas(int sets, int reps) {
        this.cantidadSets = sets;
        this.repeticiones = reps;
    }

    public Ejercicio getEjercicio() { return ejercicio; }
    public int getCantidadSets() { return cantidadSets; }
    public int getRepeticiones() { return repeticiones; }
}