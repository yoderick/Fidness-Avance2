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

public abstract class Usuario implements Serializable {
    protected int idUsuario;
    protected String username;
    protected String password;
    protected String nombreCompleto;

   
    public Usuario(int idUsuario, String username, String password, String nombreCompleto) {
        this.idUsuario = idUsuario;
        this.username = username;
        this.password = password;
        this.nombreCompleto = nombreCompleto;
    }

 
    public abstract String obtenerRol();

   
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getNombreCompleto() { return nombreCompleto; }
    public int getIdUsuario() { return idUsuario; }
}
