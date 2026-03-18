/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectofidness;

/**
 *
 * @author yoder
 */
import java.util.ArrayList;
import java.util.List;

public class Cliente extends Usuario {
  
    private List<Rutina> misRutinas;

    public Cliente(int idUsuario, String username, String password, String nombreCompleto) {
        super(idUsuario, username, password, nombreCompleto);
        this.misRutinas = new ArrayList<>(); 
    }


    @Override
    public String obtenerRol() {
        return "CLIENTE";
    }

  
    public void agregarRutina(Rutina rutina) {
        misRutinas.add(rutina);
    }

    public List<Rutina> getMisRutinas() {
        return misRutinas;
    }
}