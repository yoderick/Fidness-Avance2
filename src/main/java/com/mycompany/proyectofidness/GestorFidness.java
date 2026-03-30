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

public class GestorFidness {
    private List<Usuario> listaUsuarios;
    private List<Ejercicio> catalogoEjercicios;

    public GestorFidness() {
        listaUsuarios = new ArrayList<>();
        catalogoEjercicios = new ArrayList<>();
        cargarDatosPrueba();
    }

private void cargarDatosPrueba() {
  
        listaUsuarios.add(new Administrador(1, "admin", "1234", "Admin Principal", 1));
        listaUsuarios.add(new Cliente(2, "yoderick", "hola123", "Yoderick Román"));

      
        catalogoEjercicios.add(new Ejercicio(1, "Sentadilla", "Pierna", "Baja cadera con pecho arriba", "1. Pies separados. 2. Baja."));
        catalogoEjercicios.add(new Ejercicio(2, "Curl de bíceps", "Brazo", "Flexiona codos sin balanceo", "1. Agarre supino. 2. Sube y baja."));
        

        catalogoEjercicios.add(new Ejercicio(3, "Press de Banca", "Pecho", "Empuje horizontal con barra", "1. Acuéstate en la banca. 2. Baja la barra al pecho. 3. Sube."));
        catalogoEjercicios.add(new Ejercicio(4, "Dominadas", "Espalda", "Tracción vertical con peso corporal", "1. Cuélgate de la barra. 2. Sube hasta pasar la barbilla."));
        catalogoEjercicios.add(new Ejercicio(5, "Elevaciones laterales", "Hombro", "Aislamiento de deltoides", "1. Mancuernas a los lados. 2. Sube los brazos en cruz."));
    }

    public Usuario autenticar(String username, String password) throws CredencialesInvalidasException {
        for (Usuario u : listaUsuarios) {
            if (u.getUsername().equals(username) && u.getPassword().equals(password)) {
                return u;
            }
        }
        throw new CredencialesInvalidasException("El usuario o la contraseña son incorrectos.");
    }
    public List<Ejercicio> getCatalogoEjercicios() {
        return catalogoEjercicios;
    }
    public void registrarCliente(String username, String password, String nombreCompleto) {
        int nuevoId = listaUsuarios.size() + 1; 
        Cliente nuevoCliente = new Cliente(nuevoId, username, password, nombreCompleto);
        listaUsuarios.add(nuevoCliente);
    }
}
