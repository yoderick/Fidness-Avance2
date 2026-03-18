/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectofidness;

/**
 *
 * @author yoder
 */
public class Administrador extends Usuario {
    private int nivelAcceso;

    public Administrador(int idUsuario, String username, String password, String nombreCompleto, int nivelAcceso) {
        super(idUsuario, username, password, nombreCompleto);
        this.nivelAcceso = nivelAcceso;
    }

    @Override
    public String obtenerRol() {
        return "ADMINISTRADOR";
    }
    
    public int getNivelAcceso() { return nivelAcceso; }
}
