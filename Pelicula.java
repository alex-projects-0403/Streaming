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
 * <h2>Clase Pelicula</h2>
 * <p>Representa una pelicula con su duracion</p>
 */
public class Pelicula extends Titulo implements Identificador {

    private int id;
    private int duracion;
    private String imagen;

    public Pelicula(int id, String nombre, int duracion) {
        super(nombre);
        this.id = id;
        this.duracion = duracion;
    }

    /**
     * Muestra todos los atributos de la película.
     */
    public void mostrarDatos() {
        System.out.println("---- PELÍCULA ----");
        mostrarID(id);
        System.out.println("Nombre: " + nombre);
        System.out.println("Duración: " + duracion + " min");
        this.imagen = "";
    }
    
    public int getDuracion() {
        return duracion; 
    }
    
    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }
    
    public String getImagen() {
        return imagen;
    }
    
    public void setImagen(String imagen) {
        this.imagen = imagen;
    }
}
