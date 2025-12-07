/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package com.mycompany.streaming;

/**
 *
 * @author Alejandro
 */

/**
 * <h2>Clase Actor</h2>
 * <p>Representa un actor que actua en titulos de la plataforma</p>
 */
public class Actor extends Persona implements Identificador {

    private int id;
    private String imagen;

    public Actor(int id, String nombre, int edad) {
        super(nombre, edad);
        this.id = id;
    }

    public void mostrarDatos() {
        System.out.println("---- ACTOR ----");
        mostrarID(id);
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        this.imagen = "";
    }
    
    public String getImagen() {
        return imagen;
    }
    
    public void setImagen(String imagen) {
        this.imagen = imagen;
    }
}
