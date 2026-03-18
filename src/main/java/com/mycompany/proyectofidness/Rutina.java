/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectofidness;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Rutina implements Serializable {
    private int idRutina;
    private String nombreRutina;
    private LocalDate fechaCreacion;
    private List<DetalleRutina> listaDetalles; 

    public Rutina(int idRutina, String nombreRutina) {
        this.idRutina = idRutina;
        this.nombreRutina = nombreRutina;
        this.fechaCreacion = LocalDate.now();
        this.listaDetalles = new ArrayList<>(); 
    }

    public void agregarDetalle(DetalleRutina detalle) {
        listaDetalles.add(detalle);
    }

    public boolean eliminarDetalle(int idEjercicio) {
        for (int i = 0; i < listaDetalles.size(); i++) {
            if (listaDetalles.get(i).getEjercicio().getIdEjercicio() == idEjercicio) {
                listaDetalles.remove(i);
                return true; 
            }
        }
        return false; 
    }

    public String getNombreRutina() { return nombreRutina; }
    public List<DetalleRutina> getListaDetalles() { return listaDetalles; }
}
